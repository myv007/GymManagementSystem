
package datastore;

import interfaces.DataObserver;
import model.training.TrainingException;
import model.training.TrainingPackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

// Loads and saves application data.
// @author Wisdom Chijioke

public class DataManager implements DataObserver {

    private static final String TRAINING_FILE = "data/training.csv";

    // Load training packages from CSV
    public void loadAll() {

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
}
