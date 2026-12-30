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
import model.membership.Membership;

/** @author Mohamed Abdelrahman (22412815) */
public class MembershipView extends Tab {

    private TextField nameField = new TextField();
    private ComboBox<String> typeBox = new ComboBox<>();
    private TextField priceField = new TextField();
    private Label quantityLabel = new Label();
    private TextField quantityField = new TextField();
    private Button addButton = new Button("Add");
    private Button deleteButton = new Button("Delete");
    private TableView<Membership> table = new TableView<>();
    private Label totalLabel = new Label();

    public MembershipView() {
        super("Memberships");

        typeBox.getItems().addAll("Monthly", "Annual", "Pay-per-visit");
        typeBox.setValue("Monthly");
        showFieldsFor("Monthly");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(new Label("Member name"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Plan type"), 0, 1);
        form.add(typeBox, 1, 1);
        form.add(new Label("Price (per month or per visit)"), 0, 2);
        form.add(priceField, 1, 2);
        form.add(quantityLabel, 0, 3);
        form.add(quantityField, 1, 3);

        TableColumn<Membership, String> nameColumn = new TableColumn<>("Member");
        nameColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getMemberName()));

        TableColumn<Membership, String> typeColumn = new TableColumn<>("Plan");
        typeColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getType()));

        TableColumn<Membership, String> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(c ->
                new SimpleStringProperty("" + c.getValue().getPrice()));

        TableColumn<Membership, String> quantityColumn = new TableColumn<>("Months/Visits");
        quantityColumn.setCellValueFactory(c ->
                new SimpleStringProperty("" + c.getValue().getQuantity()));

        TableColumn<Membership, String> feeColumn = new TableColumn<>("Fee");
        feeColumn.setCellValueFactory(c ->
                new SimpleStringProperty(String.format("%.2f", c.getValue().calculateFee())));

        table.getColumns().add(nameColumn);
        table.getColumns().add(typeColumn);
        table.getColumns().add(priceColumn);
        table.getColumns().add(quantityColumn);
        table.getColumns().add(feeColumn);

        HBox buttons = new HBox(10, addButton, deleteButton);
        VBox layout = new VBox(10, form, buttons, table, totalLabel);
        layout.setPadding(new Insets(10));
        setContent(layout);
    }

    // Monthly needs months, Pay-per-visit needs visits, Annual needs nothing extra
    public void showFieldsFor(String type) {
        if (type.equals("Pay-per-visit")) {
            quantityLabel.setText("Visits");
        } else {
            quantityLabel.setText("Months");
        }
        boolean needsQuantity = !type.equals("Annual");
        quantityLabel.setVisible(needsQuantity);
        quantityField.setVisible(needsQuantity);
        quantityField.clear();
    }

    public TextField getNameField() { return nameField; }
    public ComboBox<String> getTypeBox() { return typeBox; }
    public TextField getPriceField() { return priceField; }
    public TextField getQuantityField() { return quantityField; }
    public Button getAddButton() { return addButton; }
    public Button getDeleteButton() { return deleteButton; }
    public TableView<Membership> getTable() { return table; }
    public Label getTotalLabel() { return totalLabel; }
}
