package controller;

import datastore.DataStore;
import interfaces.DataObserver;
import java.util.List;
import javafx.scene.control.Alert;
import model.assessment.Assessment;
import model.assessment.AssessmentException;
import model.assessment.BmiAssessment;
import model.assessment.EnduranceTest;
import model.assessment.FlexibilityTest;
import view.AssessmentView;


//Reacts to the buttons on the Assessments tab and talks to DataStore.

/** @author Mievee Uyu (22401288) */
public class AssessmentController implements DataObserver {

    private AssessmentView view;

    public AssessmentController(AssessmentView view) {
        this.view = view;

        // Lambdas: what happens when the user clicks or picks something
        view.getAddButton().setOnAction(e -> onAdd());
        view.getDeleteButton().setOnAction(e -> onDelete());
        view.getTypeBox().setOnAction(e -> view.showFieldsFor(view.getTypeBox().getValue()));

        DataStore.getInstance().addObserver(this);
        dataChanged();   // fill the table the first time
    }

    // DataStore calls this every time something is added or removed
    @Override
    public void dataChanged() {
        view.getTable().getItems().setAll(DataStore.getInstance().getAssessments());
        updateTotal();
    }

    private void onAdd() {
        try {
            Assessment a = readForm();
            DataStore.getInstance().addAssessment(a);
            showProgress(a.getMemberName());
            view.getFirstField().clear();
            view.getSecondField().clear();
        } catch (NumberFormatException ex) {
            showError("Age must be a whole number and the measurements must be numbers.");
        } catch (AssessmentException ex) {
            showError(ex.getMessage());
        }
    }

    // Builds the right kind of object from what the user typed
    private Assessment readForm() throws AssessmentException {
        String name = view.getNameField().getText();
        int age = Integer.parseInt(view.getAgeField().getText().trim());
        double first = Double.parseDouble(view.getFirstField().getText().trim());
        String type = view.getTypeBox().getValue();

        if (type.equals("Flexibility")) {
            return new FlexibilityTest(name, age, first);
        }

        double second = Double.parseDouble(view.getSecondField().getText().trim());
        if (type.equals("BMI")) {
            return new BmiAssessment(name, age, first, second);
        } else {
            return new EnduranceTest(name, age, first, second);
        }
    }

    private void onDelete() {
        Assessment selected = view.getTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a row in the table first.");
            return;
        }
        DataStore.getInstance().removeAssessment(selected);
        view.getStatusLabel().setText("");
    }

    // R3: one loop, and each object uses its own calculateScore()
    private void updateTotal() {
        List<Assessment> list = DataStore.getInstance().getAssessments();
        if (list.isEmpty()) {
            view.getTotalLabel().setText("Average fitness score: -");
            return;
        }
        int total = 0;
        for (Assessment a : list) {
            total += a.calculateScore();
        }
        double average = (double) total / list.size();
        view.getTotalLabel().setText(String.format("Average fitness score: %.1f", average));
    }

    // Tells the user which of the three tests this member still has to do
    private void showProgress(String memberName) {
        String missing = "";
        for (String type : view.getTypeBox().getItems()) {
            if (!hasDone(memberName, type)) {
                missing += " " + type;
            }
        }
        if (missing.isEmpty()) {
            view.getStatusLabel().setText(memberName + ": evaluation complete");
        } else {
            view.getStatusLabel().setText(memberName + " still needs:" + missing);
        }
    }

    private boolean hasDone(String memberName, String type) {
        for (Assessment a : DataStore.getInstance().getAssessments()) {
            if (a.getMemberName().equalsIgnoreCase(memberName) && a.getType().equals(type)) {
                return true;
            }
        }
        return false;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText("Assessment not saved");
        alert.showAndWait();
    }
}