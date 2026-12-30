
package datastore;

import java.util.ArrayList;
import java.util.List;

import interfaces.DataObserver;
import model.training.TrainingPackage;
import model.assessment.Assessment;
import model.facility.FacilityBooking;
import model.membership.Membership;
import model.shop.ShopItem;

// Central storage for application data.
// Singleton and Observer pattern.

/**
 * @author Wisdom Chijioke (22410154)
 * @author Astley Jorge (22408194)
 * @author Mohamed Abdelrahman (22412815)
 * @author Ali Ibrahim (22408428)
 */
public class DataStore {

    // Singleton instance
    private static final DataStore instance = new DataStore();

    // Training package storage
    private final List<TrainingPackage> trainingPackages =
            new ArrayList<>();
    //
    private final List<Assessment> assessments = new ArrayList<>();

    // Facility booking storage
    private final List<FacilityBooking> bookings = new ArrayList<>();

    // Membership storage
    private final List<Membership> memberships = new ArrayList<>();

    // Shop item storage
    private final List<ShopItem> shopItems = new ArrayList<>();

    // Observers registered with DataStore
    private final List<DataObserver> observers =
            new ArrayList<>();

    // Private constructor prevents creating another DataStore
    private DataStore() {
    }

    // Returns the single DataStore instance
    public static DataStore getInstance() {
        return instance;
    }

    // Register an observer
    public void addObserver(DataObserver observer) {

        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    // Notify all registered observers
    private void notifyObservers() {

        for (DataObserver observer : new ArrayList<>(observers)) {
            observer.dataChanged();
        }
    }

    // Return a copy of the training packages
    public List<TrainingPackage> getTrainingPackages() {
        return new ArrayList<>(trainingPackages);
    }

    // Add a training package
    public void addTrainingPackage(TrainingPackage packageItem) {

        if (packageItem != null) {
            trainingPackages.add(packageItem);
            notifyObservers();
        }
    }



    // Remove a training package
    public void removeTrainingPackage(TrainingPackage packageItem) {

        if (trainingPackages.remove(packageItem)) {
            notifyObservers();
        }
    }

    // Return a copy of all assessments
    public List<Assessment> getAssessments() {
        return new ArrayList<>(assessments);
    }

    // Add an assessment
    public void addAssessment(Assessment assessment) {
        if (assessment != null) {
            assessments.add(assessment);
            notifyObservers();
        }
    }

    // Remove an assessment
    public void removeAssessment(Assessment assessment) {
        if (assessments.remove(assessment)) {
            notifyObservers();
        }
    }

    // Return a copy of all facility bookings
    public List<FacilityBooking> getBookings() {
        return new ArrayList<>(bookings);
    }

    // Add a facility booking
    public void addBooking(FacilityBooking booking) {
        if (booking != null) {
            bookings.add(booking);
            notifyObservers();
        }
    }

    // Remove a facility booking
    public void removeBooking(FacilityBooking booking) {
        if (bookings.remove(booking)) {
            notifyObservers();
        }
    }

    // Return a copy of all memberships
    public List<Membership> getMemberships() {
        return new ArrayList<>(memberships);
    }

    // Add a membership
    public void addMembership(Membership membership) {
        if (membership != null) {
            memberships.add(membership);
            notifyObservers();
        }
    }

    // Remove a membership
    public void removeMembership(Membership membership) {
        if (memberships.remove(membership)) {
            notifyObservers();
        }
    }

    // Return a copy of all shop items
    public List<ShopItem> getShopItems() {
        return new ArrayList<>(shopItems);
    }

    // Add a shop item
    public void addShopItem(ShopItem item) {
        if (item != null) {
            shopItems.add(item);
            notifyObservers();
        }
    }

    // Remove a shop item
    public void removeShopItem(ShopItem item) {
        if (shopItems.remove(item)) {
            notifyObservers();
        }
    }
}
