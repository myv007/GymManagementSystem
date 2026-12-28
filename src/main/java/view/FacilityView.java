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
import model.facility.FacilityBooking;

/** @author Astley Jorge (22408194) */
public class FacilityView extends Tab {

    private TextField nameField = new TextField();
    private ComboBox<String> typeBox = new ComboBox<>();
    private TextField startField = new TextField();
    private TextField hoursField = new TextField();
    private Label extraLabel = new Label();
    private TextField extraField = new TextField();
    private Button addButton = new Button("Add");
    private Button deleteButton = new Button("Delete");
    private TableView<FacilityBooking> table = new TableView<>();
    private Label totalLabel = new Label();

    public FacilityView() {
        super("Facilities");

        typeBox.getItems().addAll("Court", "Pool lane", "Sauna");
        typeBox.setValue("Court");
        showFieldsFor("Court");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.addRow(0, new Label("Member name"), nameField);
        form.addRow(1, new Label("Booking type"), typeBox);
        form.addRow(2, new Label("Start hour"), startField);
        form.addRow(3, new Label("Hours"), hoursField);
        form.addRow(4, extraLabel, extraField);

        addColumn("Member", 200);
        addColumn("Type", 140);
        addColumn("Start", 100);
        addColumn("Hours", 80);
        addColumn("Cost", 100);

        VBox layout = new VBox(12, form, new HBox(10, addButton, deleteButton),
                table, totalLabel);
        layout.setPadding(new Insets(15));
        setContent(layout);
    }

    private void addColumn(String title, double width) {
        TableColumn<FacilityBooking, String> column = new TableColumn<>(title);
        column.setPrefWidth(width);
        column.setCellValueFactory(c -> new SimpleStringProperty(textFor(title, c.getValue())));
        table.getColumns().add(column);
    }

    private String textFor(String title, FacilityBooking b) {
        switch (title) {
            case "Member": return b.getMemberName();
            case "Type":   return b.getType();
            case "Start":  return b.getStartHour() + ":00";
            case "Hours":  return String.valueOf(b.getHours());
            default:       return String.format("%.2f", b.calculateCost());
        }
    }

    // Court needs a court number, Pool lane needs lanes, Sauna needs nothing extra
    public void showFieldsFor(String type) {
        if (type.equals("Court")) {
            extraLabel.setText("Court number");
        } else if (type.equals("Pool lane")) {
            extraLabel.setText("Lanes");
        }
        boolean needsExtra = !type.equals("Sauna");
        extraLabel.setVisible(needsExtra);
        extraField.setVisible(needsExtra);
        extraField.clear();
    }

    public TextField getNameField() { return nameField; }
    public ComboBox<String> getTypeBox() { return typeBox; }
    public TextField getStartField() { return startField; }
    public TextField getHoursField() { return hoursField; }
    public TextField getExtraField() { return extraField; }
    public Button getAddButton() { return addButton; }
    public Button getDeleteButton() { return deleteButton; }
    public TableView<FacilityBooking> getTable() { return table; }
    public Label getTotalLabel() { return totalLabel; }
}
