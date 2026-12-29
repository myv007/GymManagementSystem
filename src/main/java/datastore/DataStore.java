
package datastore;

import java.util.ArrayList;
import java.util.List;

import interfaces.DataObserver;
import model.training.TrainingPackage;
import model.assessment.Assessment;

// Central storage for application data.
// Singleton and Observer pattern.
// @author Wisdom_Chijioke

public class DataStore {

    // Singleton instance
    private static final DataStore instance = new DataStore();

    // Training package storage
    private final List<TrainingPackage> trainingPackages =
            new ArrayList<>();
    //
    private final List<Assessment> assessments = new ArrayList<>();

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
}
