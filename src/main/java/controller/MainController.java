
package controller;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;

import view.AssessmentView;
import view.FacilityView;
import view.TrainingView;
import view.MainView;
import view.MembershipView;

// Creates each module's view and controller and puts the views in the window.

/**
 * @author Mievee Uyu (22401288)
 * @author Wisdom Chijioke (22410154)
 * @author Astley Jorge (22408194)
 * @author Mohamed Abdelrahman (22412815)
 */
public class MainController {

    private MainView view;

    public MainController(MainView view) {

        this.view = view;

        // Memberships
        MembershipView membershipView = new MembershipView();
        new MembershipController(membershipView);
        view.addTab(membershipView);

        // Assessments
        AssessmentView assessmentView = new AssessmentView();
        new AssessmentController(assessmentView);
        view.addTab(assessmentView);

        // Training
        TrainingView trainingView = new TrainingView();
        new TrainingController(trainingView);
        view.addTab(trainingView);

        // Shop
        view.addTab(placeholder("Shop"));

        // Facilities
        FacilityView facilityView = new FacilityView();
        new FacilityController(facilityView);
        view.addTab(facilityView);
    }

    private Tab placeholder(String title) {
        return new Tab(title, new Label(title + " tab: coming soon"));
    }
}
