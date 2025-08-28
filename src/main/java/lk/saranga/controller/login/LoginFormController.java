package lk.saranga.controller.login;

import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import lk.saranga.controller.login.sub.SignUpFormController;


import java.io.IOException;

public class LoginFormController {
    public AnchorPane anchorPaneSignUp;
    private SignUpFormController signUpFormController;

    public void initialize() {

        ObservableList<Node> children = anchorPaneSignUp.getChildren();

        children.clear();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login/sub/SignUpForm.fxml"));

            Parent load = loader.load();


            signUpFormController = loader.getController();
            signUpFormController.setAnchorPane(anchorPaneSignUp);


            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }
}
