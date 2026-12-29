
package datastore;

import interfaces.DataObserver;
import model.training.TrainingException;
import model.training.TrainingPackage;
import model.assessment.Assessment;
import model.assessment.AssessmentException;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

// Loads and saves application data.
// @author Wisdom Chijioke 22410154
// @author Mievee Uyu 22401288

public class DataManager implements DataObserver {

    private static final String TRAINING_FILE = "data/training.csv";
    private static final String ASSESSMENT_FILE = "data/assessments.csv";
    // Load training packages from CSV
    public void loadAll() {

        loadAssessments();

        File file = new File(TRAINING_FILE);

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                try {

                    TrainingPackage packageItem =
                            TrainingPackage.fromCsvLine(line);

                    DataStore.getInstance()
                            .addTrainingPackage(packageItem);

                } catch (TrainingException |
                         NumberFormatException |
                         ArrayIndexOutOfBoundsException ex) {

                    System.out.println(
                            "Skipping invalid training record: " + line
                    );
                }
            }

        } catch (FileNotFoundException ex) {

            System.out.println(
                    "Training file not found. Starting with empty training data."
            );
        }
    }

    // Save training packages to CSV
    public void saveAll() {
        saveAssessments();

        File file = new File(TRAINING_FILE);

        try (PrintWriter writer = new PrintWriter(file)) {

            for (TrainingPackage packageItem :
                    DataStore.getInstance().getTrainingPackages()) {

                writer.println(packageItem.toCsvLine());
            }

        } catch (FileNotFoundException ex) {

            System.out.println(
                    "Could not save training data: " + ex.getMessage()
            );
        }
    }

    // Called whenever DataStore changes
    @Override
    public void dataChanged() {
        saveAll();
    }
    //Load assessment package in cvs
    private void loadAssessments() {
    try (Scanner scanner = new Scanner(new File(ASSESSMENT_FILE))) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                DataStore.getInstance().addAssessment(Assessment.fromCsvLine(line));
            } catch (AssessmentException | NumberFormatException
                     | ArrayIndexOutOfBoundsException ex) {
                System.out.println("Skipping invalid assessment record: " + line);
            }
        }
    } catch (FileNotFoundException ex) {
        System.out.println("Assessment file not found. Starting empty.");
    }
}
// saves assessment in the cvs
private void saveAssessments() {
    try (PrintWriter writer = new PrintWriter(new File(ASSESSMENT_FILE))) {
        for (Assessment a : DataStore.getInstance().getAssessments()) {
            writer.println(a.toCsvLine());
        }
    } catch (FileNotFoundException ex) {
        System.out.println("Could not save assessments: " + ex.getMessage());
    }
}
}
