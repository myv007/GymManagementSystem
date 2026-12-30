
package datastore;

import interfaces.DataObserver;
import model.training.TrainingException;
import model.training.TrainingPackage;
import model.assessment.Assessment;
import model.assessment.AssessmentException;
import model.facility.FacilityBooking;
import model.facility.FacilityException;
import model.membership.Membership;
import model.membership.MembershipException;
import model.shop.ShopException;
import model.shop.ShopItem;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

// Loads and saves application data.

/**
 * @author Wisdom Chijioke (22410154)
 * @author Mievee Uyu (22401288)
 * @author Astley Jorge (22408194)
 * @author Mohamed Abdelrahman (22412815)
 * @author Ali Ibrahim (22408428)
 */
public class DataManager implements DataObserver {

    private static final String TRAINING_FILE = "data/training.csv";
    private static final String ASSESSMENT_FILE = "data/assessments.csv";
    private static final String FACILITY_FILE = "data/facilities.csv";

    private static final String MEMBERSHIP_FILE = "data/membership.csv";
    private static final String SHOP_FILE = "data/shop.csv";

    // Load training packages from CSV
    public void loadAll() {

        loadAssessments();
        loadFacilities();
        loadMemberships();
        loadShopItems();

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
        saveFacilities();
        saveMemberships();
        saveShopItems();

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

    // Load memberships from CSV
    private void loadMemberships() {
        try (Scanner scanner = new Scanner(new File(MEMBERSHIP_FILE))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    DataStore.getInstance().addMembership(Membership.fromCsvLine(line));
                } catch (MembershipException | NumberFormatException
                         | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Skipping invalid membership record: " + line);
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Membership file not found. Starting empty.");
        }
    }

    // Save memberships to CSV
    private void saveMemberships() {
        try (PrintWriter writer = new PrintWriter(new File(MEMBERSHIP_FILE))) {
            for (Membership membership : DataStore.getInstance().getMemberships()) {
                writer.println(membership.toCsvLine());
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Could not save memberships: " + ex.getMessage());
        }
    }

    // Load shop items from CSV
    private void loadShopItems() {
        try (Scanner scanner = new Scanner(new File(SHOP_FILE))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    DataStore.getInstance().addShopItem(ShopItem.fromCsvLine(line));
                } catch (ShopException | NumberFormatException
                         | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Skipping invalid shop record: " + line);
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Shop file not found. Starting empty.");
        }
    }

    // Save shop items to CSV
    private void saveShopItems() {
        try (PrintWriter writer = new PrintWriter(new File(SHOP_FILE))) {
            for (ShopItem item : DataStore.getInstance().getShopItems()) {
                writer.println(item.toCsvLine());
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Could not save shop items: " + ex.getMessage());
        }
    }

    // Load facility bookings from CSV
    private void loadFacilities() {
        try (Scanner scanner = new Scanner(new File(FACILITY_FILE))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    DataStore.getInstance().addBooking(FacilityBooking.fromCsvLine(line));
                } catch (FacilityException | NumberFormatException ex) {
                    System.out.println("Skipping invalid facility record: " + line);
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Facility file not found. Starting empty.");
        }
    }

    // Save facility bookings to CSV
    private void saveFacilities() {
        try (PrintWriter writer = new PrintWriter(new File(FACILITY_FILE))) {
            for (FacilityBooking booking : DataStore.getInstance().getBookings()) {
                writer.println(booking.toCsvLine());
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Could not save facility bookings: " + ex.getMessage());
        }
    }
}
