package controller;

import datastore.DataStore;
import interfaces.DataObserver;
import javafx.scene.control.Alert;
import model.membership.AnnualPlan;
import model.membership.Membership;
import model.membership.MembershipException;
import model.membership.MonthlyPlan;
import model.membership.PayPerVisitPlan;
import view.MembershipView;

/** @author Mohamed Abdelrahman (22412815) */
public class MembershipController implements DataObserver {

    private MembershipView view;

    public MembershipController(MembershipView view) {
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
        view.getTable().getItems().setAll(DataStore.getInstance().getMemberships());
        updateTotal();
    }

    private void onAdd() {
        try {
            DataStore.getInstance().addMembership(readForm());
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers.");
        } catch (MembershipException ex) {
            showError(ex.getMessage());
        }
    }

    // Creates the plan the user chose
    private Membership readForm() throws MembershipException {
        String name = view.getNameField().getText();
        double price = Double.parseDouble(view.getPriceField().getText().trim());
        String type = view.getTypeBox().getValue();

        if (type.equals("Annual")) {
            return new AnnualPlan(name, price);
        }

        int quantity = Integer.parseInt(view.getQuantityField().getText().trim());
        if (type.equals("Monthly")) {
            return new MonthlyPlan(name, price, quantity);
        }
        return new PayPerVisitPlan(name, price, quantity);
    }

    private void onDelete() {
        Membership selected = view.getTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a row in the table first.");
            return;
        }
        DataStore.getInstance().removeMembership(selected);
    }

    // Each plan uses its own calculateFee()
    private void updateTotal() {
        double total = 0;
        for (Membership m : DataStore.getInstance().getMemberships()) {
            total += m.calculateFee();
        }
        view.getTotalLabel().setText(String.format("Total membership revenue: %.2f", total));
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }
}
