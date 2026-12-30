
package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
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
import model.training.TrainingPackage;

// Training tab: form, table, buttons and labels.

/** @author Wisdom Chijioke (22410154) */
public class TrainingView extends Tab {

    private TextField clientNameField = new TextField();
    private TextField trainerNameField = new TextField();
    private TextField sessionsField = new TextField();
    private TextField priceField = new TextField();

    private ComboBox<String> typeBox = new ComboBox<>();

    private Label extraLabel = new Label();
    private TextField extraField = new TextField();

    private Button addButton = new Button("Add");
    private Button deleteButton = new Button("Delete");

    private TableView<TrainingPackage> table = new TableView<>();

    private Label totalLabel = new Label();

    public TrainingView() {
        super("Training");

        typeBox.getItems().addAll(
                "One-on-one",
                "Partner",
                "Online"
        );

        typeBox.setValue("One-on-one");
        showFieldsFor("One-on-one");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);

        form.addRow(0,
                new Label("Client name"), clientNameField,
                new Label("Trainer name"), trainerNameField);

        form.addRow(1,
                new Label("Package type"), typeBox);

        form.addRow(2,
                new Label("Sessions"), sessionsField,
                new Label("Price per session"), priceField);

        form.addRow(3, extraLabel, extraField);

        addColumn("Client", 160);
        addColumn("Trainer", 160);
        addColumn("Type", 120);
        addColumn("Sessions", 90);
        addColumn("Price", 120);

        VBox layout = new VBox(
                12,
                form,
                new HBox(10, addButton, deleteButton),
                table,
                totalLabel
        );

        layout.setPadding(new Insets(15));

        setContent(layout);
    }

    private void addColumn(String title, double width) {

        TableColumn<TrainingPackage, String> column =
                new TableColumn<>(title);

        column.setPrefWidth(width);

        column.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        textFor(title, cell.getValue())
                )
        );

        table.getColumns().add(column);
    }

    private String textFor(String title, TrainingPackage p) {

        switch (title) {
            case "Client":
                return p.getClientName();

            case "Trainer":
                return p.getTrainerName();

            case "Type":
                return p.getType();

            case "Sessions":
                return String.valueOf(p.getSessions());

            case "Price":
                return String.format("%.2f", p.calculatePrice());

            default:
                return "";
        }
    }

    // Changes the extra field depending on package type.
    public void showFieldsFor(String type) {

        if (type.equals("Partner")) {

            extraLabel.setText("Partner name");

            extraLabel.setVisible(true);
            extraField.setVisible(true);

        } else if (type.equals("Online")) {

            extraLabel.setText("Check-ins per week");

            extraLabel.setVisible(true);
            extraField.setVisible(true);

        } else {

            extraLabel.setVisible(false);
            extraField.setVisible(false);
        }

        extraField.clear();
    }

    public TextField getClientNameField() {
        return clientNameField;
    }

    public TextField getTrainerNameField() {
        return trainerNameField;
    }

    public TextField getSessionsField() {
        return sessionsField;
    }

    public TextField getPriceField() {
        return priceField;
    }

    public TextField getExtraField() {
        return extraField;
    }

    public ComboBox<String> getTypeBox() {
        return typeBox;
    }

    public Button getAddButton() {
        return addButton;
    }

    public Button getDeleteButton() {
        return deleteButton;
    }

    public TableView<TrainingPackage> getTable() {
        return table;
    }

    public Label getTotalLabel() {
        return totalLabel;
    }
}
