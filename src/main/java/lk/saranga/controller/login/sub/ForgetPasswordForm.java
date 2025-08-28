package lk.saranga.controller.login.sub;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ForgetPasswordForm {


    public AnchorPane anchorPane;

    public void btnContinueOnAction(ActionEvent actionEvent) {
        ObservableList<Node> children = anchorPane.getChildren();

        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/Login/sub/PasswordChangedForm.fxml"));

            anchorPane.getChildren().add(load);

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
