package lk.saranga.controller.dashboard;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import lk.saranga.controller.dashboard.sub.DashboardFirstForm;
import lk.saranga.controller.dashboard.sub.DashboardSecondForm;

import java.io.IOException;

public class DashboardController {

    public AnchorPane subOrderAnchorPane;
    public AnchorPane anchorManager;
    public ImageView imgMangerDashboard;
    public ImageView imgDashboard;
    public ImageView imgOrderManage;
    public ImageView imgProductManage;
    public ImageView imgProfileManage;
    public ImageView imgSettingManage;
    public AnchorPane anchorPaneFirstDashboard;

    public void initialize() {
        imgDashboardOnMouseClicked(null);
    }

    public void imgDashboardOnMouseClicked(MouseEvent mouseEvent) {
        navigateDashboardPane(1);
    }

    public void managerIconOnMouseClick(MouseEvent mouseEvent) {
        navigateDashboardPane(2);
    }

    public void OrderManageOnMouseClicked(MouseEvent mouseEvent) {
        navigateDashboardPane(3);
    }

    public void imgProductManagerOnMouseClicked(MouseEvent mouseEvent) {
        navigateDashboardPane(4);
    }

    public void imgProfileMouseClicked(MouseEvent mouseEvent) {
        navigateDashboardPane(5);
    }

    public void imgSettingOnMouseClicked(MouseEvent mouseEvent) {
        navigateDashboardPane(6);
    }


    private void navigateDashboardPane(int navigatePane) {
        ObservableList<Node> children = anchorManager.getChildren();
        children.clear();

        imgDashboard.setImage(new Image("/images/dashboard/home_Icon_(Grey).png"));
        imgMangerDashboard.setImage(new Image("/images/dashboard/Manager_Dashboard_Icon_(Grey).png"));
        imgOrderManage.setImage(new Image("/images/dashboard/Report_Icon_(Grey).png"));
        imgProductManage.setImage(new Image("/images/dashboard/Hamburger_Icon_(Grey).png"));
        imgProfileManage.setImage(new Image("/images/dashboard/Customer_Icon_(Grey).png"));
        imgSettingManage.setImage(new Image("/images/dashboard/Setting_Icon_(Grey).png"));

        switch (navigatePane) {
            case 1:
                imgDashboard.setImage(new Image("/images/dashboard/home_Icon_(Orange).png"));
                AnchorPane firstDashboard = new AnchorPane();
                firstDashboard.setPrefWidth(726);
                firstDashboard.setPrefHeight(752);
                firstDashboard.setId("firstDashboard");

                AnchorPane secondDashboard = new AnchorPane();
                secondDashboard.setLayoutX(726);
                secondDashboard.setPrefWidth(275);
                secondDashboard.setPrefHeight(752);
                secondDashboard.setId("secondDashboard");


                anchorManager.getChildren().add(firstDashboard);
                anchorManager.getChildren().add(secondDashboard);

                try {


                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Dashboard/sub/DashboardFirstForm.fxml"));
                    Node load = loader.load();
                    DashboardFirstForm dashboardFirstForm = loader.getController();


                    FXMLLoader loader1 = new FXMLLoader(getClass().getResource("/view/Dashboard/sub/DashboardSecondForm.fxml"));
                    Node load1 = loader1.load();
                    DashboardSecondForm dashboardSecondForm = loader1.getController();

                    dashboardFirstForm.setDashboardController(this);
                    dashboardFirstForm.setDashboardSecondForm(dashboardSecondForm);
                    dashboardSecondForm.setDashboardFirstForm(dashboardFirstForm);

                    firstDashboard.getChildren().add(load);
                    secondDashboard.getChildren().add(load1);

                } catch (IOException e) {
                    new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
                }
                break;
            case 2:
                imgMangerDashboard.setImage(new Image("/images/dashboard/Manager_Dashboard_Icon_(Orange).png"));

                try {
                    Node load = FXMLLoader.load(getClass().getResource("/view/manager/managerForm.fxml"));

                    children.add(load);
                } catch (IOException e) {
                    new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
                }
                break;
            case 3:
                imgOrderManage.setImage(new Image("/images/dashboard/Report_Icon_(Orange).png"));
                try {
                    Node load = FXMLLoader.load(getClass().getResource("/view/orderManager/OrderManageFirstForm.fxml"));

                    children.add(load);
                } catch (IOException e) {
                    new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
                }
                break;
            case 4:
                imgProductManage.setImage(new Image("/images/dashboard/Hamburger_Icon_(Orange).png"));

                try {
                    Node load = FXMLLoader.load(getClass().getResource("/view/product/ProductManageFirstForm.fxml"));

                    children.add(load);
                } catch (IOException e) {
                    new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
                }
                break;
            case 5:
                imgProfileManage.setImage(new Image("/images/dashboard/Customer_Icon_(Orange).png"));
                try {
                    Node load = FXMLLoader.load(getClass().getResource("/view/customer/CustomerFirstForm.fxml"));

                    children.add(load);
                } catch (IOException e) {
                    new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
                }
                break;
            case 6:
                imgSettingManage.setImage(new Image("/images/dashboard/Setting_Icon_(Orange).png"));

                try {
                    Node load = FXMLLoader.load(getClass().getResource("/view/setting/settingFirstForm.fxml"));

                    children.add(load);
                } catch (IOException e) {
                    new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
                }
                break;
            default:
        }
    }

}
