package lk.saranga.controller.dashboard.sub;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import lk.saranga.controller.dashboard.DashboardController;

import java.io.IOException;

public class OrderPlaceThirdConroller {
    public AnchorPane mainAnchorPane;
    private DashboardController dashboardController;

    public void btnBackOption(ActionEvent actionEvent) {
        ObservableList<Node> children = mainAnchorPane.getChildren();
        children.clear();

        dashboardController.imgDashboardOnMouseClicked(null);

    }

    public DashboardController getDashboardController() {
        return dashboardController;
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }
}
