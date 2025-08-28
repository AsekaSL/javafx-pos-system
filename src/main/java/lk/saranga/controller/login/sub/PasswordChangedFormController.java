package lk.saranga.controller.login.sub;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class PasswordChangedFormController {
    public AnchorPane anchorPane;

    public void btnLoginOnAction(ActionEvent actionEvent) {
        navigate();
    }

    public void lblLoginOnMouseAction(MouseEvent mouseEvent) {
        navigate();
    }

    private void navigate() {
        Stage window = (Stage) anchorPane.getScene().getWindow();

        window.close();

        try {
            Parent load = FXMLLoader.load(getClass().getResource("/view/Login/LoginPageForm.fxml"));

            Scene scene = new Scene(load);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }
}
