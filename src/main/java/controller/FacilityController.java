package controller;

import datastore.DataStore;
import interfaces.DataObserver;
import javafx.scene.control.Alert;
import model.facility.CourtBooking;
import model.facility.FacilityBooking;
import model.facility.FacilityException;
import model.facility.PoolLaneBooking;
import model.facility.SaunaBooking;
import view.FacilityView;

/** @author Astley Jorge (22408194) */
public class FacilityController implements DataObserver {

    private FacilityView view;

    public FacilityController(FacilityView view) {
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
        view.getTable().getItems().setAll(DataStore.getInstance().getBookings());
        updateTotal();
    }

    private void onAdd() {
        try {
            DataStore.getInstance().addBooking(readForm());
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers.");
        } catch (FacilityException ex) {
            showError(ex.getMessage());
        }
    }

    // Builds the right kind of booking from what the user typed
    private FacilityBooking readForm() throws FacilityException {
        String name = view.getNameField().getText();
        int start = Integer.parseInt(view.getStartField().getText().trim());
        int hours = Integer.parseInt(view.getHoursField().getText().trim());
        String type = view.getTypeBox().getValue();

        if (type.equals("Sauna")) {
            return new SaunaBooking(name, start, hours);
        }

        int extra = Integer.parseInt(view.getExtraField().getText().trim());
        if (type.equals("Court")) {
            return new CourtBooking(name, start, hours, extra);
        }
        return new PoolLaneBooking(name, start, hours, extra);
    }

    private void onDelete() {
        FacilityBooking selected = view.getTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a row in the table first.");
            return;
        }
        DataStore.getInstance().removeBooking(selected);
    }

    // Polymorphism: one loop, each booking uses its own calculateCost()
    private void updateTotal() {
        double total = 0;
        for (FacilityBooking b : DataStore.getInstance().getBookings()) {
            total += b.calculateCost();
        }
        view.getTotalLabel().setText(String.format("Booking income: %.2f", total));
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }
}
