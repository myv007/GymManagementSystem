package main;

import controller.MainController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.MainView;

/**
 * Main class where the application starts.
 *
 * @author Mievee Uyu (22401288)
 * @contributors 
 * guys add ur name, surename and ur student ID here if u edited anythig in the file
 * make sure to add the @contributors first
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // We can load the CSV files here once the DataManager is ready.
        // DataManager dm = new DataManager();
        // dm.loadAll();

        // The DataStore observer can also be connected here later.
        // DataStore.getInstance().addObserver(dm);

        // Setting up the main window and adding the different module tabs.
        MainView mainView = new MainView();
        new MainController(mainView);

        // Showing the application window.
        Scene scene = new Scene(mainView.getTabPane(), 900, 600);
        stage.setTitle("Gym Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
