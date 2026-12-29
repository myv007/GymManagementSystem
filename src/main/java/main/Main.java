
package main;

import controller.MainController;
import datastore.DataManager;
import datastore.DataStore;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import view.MainView;

/**
 * Main class where the application starts.
 *
 * @author Mievee Uyu (22401288)
 * @contributors Wisdom Chijioke (22410154)
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Create DataManager
        DataManager dm = new DataManager();

        // Load saved data before registering the observer
        dm.loadAll();

        // Register DataManager to save future changes
        DataStore.getInstance().addObserver(dm);

        // Set up the main window and module tabs
        MainView mainView = new MainView();
        new MainController(mainView);

        // Display application window
        Scene scene = new Scene(mainView.getTabPane(), 900, 600);

        stage.setTitle("Gym Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
