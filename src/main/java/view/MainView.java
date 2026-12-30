package view;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

/**
 * The main window: one TabPane that holds the five module tabs.
 * @author Mievee Uyu (22401288)
 *
 */
public class MainView {

    private TabPane tabPane;

    public MainView() {
        tabPane = new TabPane();

        // Users shouldn't be able to close the module tabs.
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
    }

    public TabPane getTabPane() {
        return tabPane;
    }
     // Each module can add its own tab here through the MainController.
    public void addTab(Tab tab) {
        tabPane.getTabs().add(tab);
    }
}
