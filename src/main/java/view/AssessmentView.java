package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import model.assessment.Assessment;


  //The Assessments tab: form, table, buttons and labels. No logic here.

/** @author Mievee Uyu (22401288) */
public class AssessmentView extends Tab {

    private TextField nameField = new TextField();
    private TextField ageField = new TextField();
    private ComboBox<String> typeBox = new ComboBox<>();
    private Label firstLabel = new Label();
    private TextField firstField = new TextField();
    private Label secondLabel = new Label();
    private TextField secondField = new TextField();
    private Button addButton = new Button("Add");
    private Button deleteButton = new Button("Delete");
    private TableView<Assessment> table = new TableView<>();
    private Label totalLabel = new Label();
    private Label statusLabel = new Label();

    public AssessmentView() {
        super("Assessments");

        typeBox.getItems().addAll("BMI", "Endurance", "Flexibility");
        typeBox.setValue("BMI");
        showFieldsFor("BMI");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.addRow(0, new Label("Member name"), nameField, new Label("Age"), ageField);
        form.addRow(1, new Label("Test type"), typeBox);
        form.addRow(2, firstLabel, firstField, secondLabel, secondField);

        addColumn("Name", 200);
        addColumn("Age", 80);
        addColumn("Type", 140);
        addColumn("Score", 100);
        addColumn("Level", 140);

        VBox layout = new VBox(12, form, new HBox(10, addButton, deleteButton),
                statusLabel, table, totalLabel);
        layout.setPadding(new Insets(15));
        setContent(layout);
    }

    private void addColumn(String title, double width) {
        TableColumn<Assessment, String> column = new TableColumn<>(title);
        column.setPrefWidth(width);
        column.setCellValueFactory(c -> new SimpleStringProperty(textFor(title, c.getValue())));
        table.getColumns().add(column);
    }

    private String textFor(String title, Assessment a) {
        switch (title) {
            case "Name":  return a.getMemberName();
            case "Age":   return String.valueOf(a.getAge());
            case "Type":  return a.getType();
            case "Score": return String.valueOf(a.calculateScore());
            default:      return a.getLevel();
        }
    }

    // Changes the two measurement boxes to fit the chosen test.
    public void showFieldsFor(String type) {
        boolean needsSecond = true;
        if (type.equals("BMI")) {
            firstLabel.setText("Weight (kg)");
            secondLabel.setText("Height (m)");
        } else if (type.equals("Endurance")) {
            firstLabel.setText("Distance (km)");
            secondLabel.setText("Time (minutes)");
        } else {
            firstLabel.setText("Reach (cm)");
            needsSecond = false;
        }
        secondLabel.setVisible(needsSecond);
        secondField.setVisible(needsSecond);
        firstField.clear();
        secondField.clear();
    }

    public TextField getNameField() { return nameField; }
    public TextField getAgeField() { return ageField; }
    public ComboBox<String> getTypeBox() { return typeBox; }
    public TextField getFirstField() { return firstField; }
    public TextField getSecondField() { return secondField; }
    public Button getAddButton() { return addButton; }
    public Button getDeleteButton() { return deleteButton; }
    public TableView<Assessment> getTable() { return table; }
    public Label getTotalLabel() { return totalLabel; }
    public Label getStatusLabel() { return statusLabel; }
}