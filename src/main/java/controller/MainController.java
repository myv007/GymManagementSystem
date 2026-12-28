package controller;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import view.AssessmentView;
import view.MainView;


//Creates each module's view and controller and puts the views in the window.
 
//@author Mievee Uyu 22401288
 
public class MainController {

    private MainView view;

    public MainController(MainView view) {
        this.view = view;

        // Each member replaces their placeholder line with their real view + controller.
        view.addTab(placeholder("Memberships"));

        // Assessments
        AssessmentView assessmentView = new AssessmentView();
        new AssessmentController(assessmentView);
        view.addTab(assessmentView);

        view.addTab(placeholder("Training"));
        view.addTab(placeholder("Shop"));
        view.addTab(placeholder("Facilities"));
    }

    private Tab placeholder(String title) {
        return new Tab(title, new Label(title + " tab: coming soon"));
    }
}