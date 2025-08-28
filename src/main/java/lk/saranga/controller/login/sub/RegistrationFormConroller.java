package lk.saranga.controller.login.sub;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class RegistrationFormConroller {
    public Button btnSignUp;

    public void btnSignUpOnAction(ActionEvent actionEvent) {
        navigate("/view/Dashboard/DashboardForm.fxml");
    }

    public void lblLoginOnMouseClicked(MouseEvent mouseEvent) {
        navigate("/view/Login/LoginPageForm.fxml");
    }

    private void navigate(String link) {
        Stage window = (Stage) btnSignUp.getScene().getWindow();

        window.close();

        try {
            Parent load = FXMLLoader.load(getClass().getResource(link));
            Scene scene = new Scene(load);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }
}
