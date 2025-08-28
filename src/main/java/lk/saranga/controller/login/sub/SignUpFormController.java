package lk.saranga.controller.login.sub;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class SignUpFormController {
    private AnchorPane anchorPane;
    private ForgetPasswordForm forgetPasswordForm;

    public void btnLoginOnAction(ActionEvent actionEvent) {
        Stage window = (Stage) anchorPane.getScene().getWindow();
        window.close();

        try {
            Parent load = FXMLLoader.load(getClass().getResource("/view/Dashboard/DashboardForm.fxml"));

            Scene scene = new Scene(load);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    public void forgetPasswordOnAction(MouseEvent mouseEvent) {

        navigateAnchorPane("/view/Login/sub/forgetPasswordForm.fxml");
    }

    public void lblSignUpOnMouseClick(MouseEvent mouseEvent) {
        navigateAnchorPane("/view/Login/sub/RegistrationForm.fxml");
    }

    private void navigateAnchorPane(String link) {


        ObservableList<Node> children = getAnchorPane().getChildren();

        children.clear();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(link));

            Node load = loader.load();

            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public AnchorPane getAnchorPane() {
        return anchorPane;
    }

    public void setAnchorPane(AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
    }
}
