
package controller;

import datastore.DataStore;
import interfaces.DataObserver;

import java.util.List;

import javafx.scene.control.Alert;

import model.training.TrainingPackage;
import model.training.TrainingException;
import model.training.OneOnOnePackage;
import model.training.PartnerPackage;
import model.training.OnlinePackage;

import view.TrainingView;

// Handles actions on the Training tab.

/** @author Wisdom Chijioke (22410154) */
public class TrainingController implements DataObserver {

    private TrainingView view;

    public TrainingController(TrainingView view) {

        this.view = view;

        view.getAddButton().setOnAction(e -> onAdd());

        view.getDeleteButton().setOnAction(e -> onDelete());

        view.getTypeBox().setOnAction(e ->
                view.showFieldsFor(view.getTypeBox().getValue())
        );

        DataStore.getInstance().addObserver(this);

        dataChanged();
    }

    @Override
    public void dataChanged() {

        view.getTable().getItems().setAll(
                DataStore.getInstance().getTrainingPackages()
        );

        updateTotal();
    }

    private void onAdd() {

        try {

            TrainingPackage p = readForm();

            DataStore.getInstance().addTrainingPackage(p);

            view.getClientNameField().clear();
            view.getTrainerNameField().clear();
            view.getSessionsField().clear();
            view.getPriceField().clear();
            view.getExtraField().clear();

        } catch (NumberFormatException ex) {

            showError("Sessions, price and check-ins must be valid numbers.");

        } catch (TrainingException ex) {

            showError(ex.getMessage());
        }
    }

    private TrainingPackage readForm() throws TrainingException {

        String client = view.getClientNameField().getText();
        String trainer = view.getTrainerNameField().getText();

        int sessions = Integer.parseInt(
                view.getSessionsField().getText().trim()
        );

        double price = Double.parseDouble(
                view.getPriceField().getText().trim()
        );

        String type = view.getTypeBox().getValue();

        if (type.equals("One-on-one")) {

            return new OneOnOnePackage(
                    client, trainer, sessions, price
            );

        } else if (type.equals("Partner")) {

            String partner = view.getExtraField().getText();

            return new PartnerPackage(
                    client, trainer, sessions, price, partner
            );

        } else {

            int checkIns = Integer.parseInt(
                    view.getExtraField().getText().trim()
            );

            return new OnlinePackage(
                    client, trainer, sessions, price, checkIns
            );
        }
    }

    private void onDelete() {

        TrainingPackage selected =
                view.getTable().getSelectionModel().getSelectedItem();

        if (selected == null) {

            showError("Select a training package from the table first.");

            return;
        }

        DataStore.getInstance().removeTrainingPackage(selected);
    }

    private void updateTotal() {

        List<TrainingPackage> packages =
                DataStore.getInstance().getTrainingPackages();

        double total = 0;

        for (TrainingPackage p : packages) {

            total += p.calculatePrice();
        }

        view.getTotalLabel().setText(
                String.format("Total training income: %.2f", total)
        );
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setHeaderText("Training package not saved");

        alert.setContentText(message);

        alert.showAndWait();
    }
}
