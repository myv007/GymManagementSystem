package controller;

import datastore.DataStore;
import interfaces.DataObserver;
import javafx.scene.control.Alert;
import model.shop.Apparel;
import model.shop.Drink;
import model.shop.ShopException;
import model.shop.ShopItem;
import model.shop.Supplement;
import view.ShopView;

/** @author Ali Ibrahim (22408428) */
public class ShopController implements DataObserver {

    private ShopView view;

    public ShopController(ShopView view) {
        this.view = view;

        view.getAddButton().setOnAction(e -> onAdd());
        view.getDeleteButton().setOnAction(e -> onDelete());
        view.getTypeBox().setOnAction(e -> view.showFieldsFor(view.getTypeBox().getValue()));

        DataStore.getInstance().addObserver(this);
        dataChanged();
    }

    // DataStore calls this after every add and remove
    @Override
    public void dataChanged() {
        view.getTable().getItems().setAll(DataStore.getInstance().getShopItems());
        updateTotal();
    }

    private void onAdd() {
        try {
            DataStore.getInstance().addShopItem(readForm());
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers.");
        } catch (ShopException ex) {
            showError(ex.getMessage());
        }
    }

    private ShopItem readForm() throws ShopException {
        String code = view.getCodeField().getText();
        String name = view.getNameField().getText();
        double basePrice = Double.parseDouble(view.getBasePriceField().getText().trim());
        int stock = Integer.parseInt(view.getStockField().getText().trim());
        String extra = view.getExtraField().getText().trim();
        String type = view.getTypeBox().getValue();

        if (type.equals("Supplement")) {
            return new Supplement(code, name, basePrice, stock, Integer.parseInt(extra));
        } else if (type.equals("Apparel")) {
            return new Apparel(code, name, basePrice, stock, extra);
        } else {
            return new Drink(code, name, basePrice, stock, Integer.parseInt(extra));
        }
    }

    private void onDelete() {
        ShopItem selected = view.getTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a row in the table first.");
            return;
        }
        DataStore.getInstance().removeShopItem(selected);
    }

    // Polymorphism: one loop, and each item uses its own calculateSellingPrice()
    private void updateTotal() {
        double total = 0;
        for (ShopItem item : DataStore.getInstance().getShopItems()) {
            total += item.getStockValue();
        }
        view.getTotalLabel().setText(String.format("Total stock value: %.2f", total));
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }
}
