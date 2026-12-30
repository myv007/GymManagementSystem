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
import model.shop.ShopItem;

/** @author Ali Ibrahim (22408428) */
public class ShopView extends Tab {

    private TextField codeField = new TextField();
    private TextField nameField = new TextField();
    private ComboBox<String> typeBox = new ComboBox<>();
    private TextField basePriceField = new TextField();
    private TextField stockField = new TextField();
    private Label extraLabel = new Label();
    private TextField extraField = new TextField();
    private Button addButton = new Button("Add");
    private Button deleteButton = new Button("Delete");
    private TableView<ShopItem> table = new TableView<>();
    private Label totalLabel = new Label();

    public ShopView() {
        super("Shop");

        typeBox.getItems().addAll("Supplement", "Apparel", "Drink");
        typeBox.setValue("Supplement");
        showFieldsFor("Supplement");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.addRow(0, new Label("Code"), codeField);
        form.addRow(1, new Label("Name"), nameField);
        form.addRow(2, new Label("Item type"), typeBox);
        form.addRow(3, new Label("Base price"), basePriceField);
        form.addRow(4, new Label("Stock"), stockField);
        form.addRow(5, extraLabel, extraField);

        addColumn("Code", 100);
        addColumn("Name", 220);
        addColumn("Type", 140);
        addColumn("Stock", 80);
        addColumn("Selling price", 120);

        VBox layout = new VBox(12, form, new HBox(10, addButton, deleteButton),
                table, totalLabel);
        layout.setPadding(new Insets(15));
        setContent(layout);
    }

    private void addColumn(String title, double width) {
        TableColumn<ShopItem, String> column = new TableColumn<>(title);
        column.setPrefWidth(width);
        column.setCellValueFactory(c -> new SimpleStringProperty(textFor(title, c.getValue())));
        table.getColumns().add(column);
    }

    private String textFor(String title, ShopItem item) {
        switch (title) {
            case "Code":  return item.getCode();
            case "Name":  return item.getName();
            case "Type":  return item.getType();
            case "Stock": return String.valueOf(item.getStock());
            default:      return String.format("%.2f", item.calculateSellingPrice());
        }
    }

    public void showFieldsFor(String type) {
        if (type.equals("Supplement")) {
            extraLabel.setText("Months to expiry");
        } else if (type.equals("Apparel")) {
            extraLabel.setText("Size");
        } else {
            extraLabel.setText("Volume (ml)");
        }
        extraField.clear();
    }

    public TextField getCodeField() { return codeField; }
    public TextField getNameField() { return nameField; }
    public ComboBox<String> getTypeBox() { return typeBox; }
    public TextField getBasePriceField() { return basePriceField; }
    public TextField getStockField() { return stockField; }
    public TextField getExtraField() { return extraField; }
    public Button getAddButton() { return addButton; }
    public Button getDeleteButton() { return deleteButton; }
    public TableView<ShopItem> getTable() { return table; }
    public Label getTotalLabel() { return totalLabel; }
}
