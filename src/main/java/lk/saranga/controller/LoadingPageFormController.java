package lk.saranga.controller;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.io.IOException;


public class LoadingPageFormController {
    public Circle circleFirst;
    public Circle circleSecond;
    public Circle circleThird;
    public Circle circleForth;
    public Label logoName;
    public AnchorPane mainAnchorPane;

    public void initialize() {
        Circle[] circles = {circleFirst,circleSecond,circleThird,circleForth};

        for (int i = 0; i < circles.length; i++) {
            FadeTransition fade = new FadeTransition(Duration.seconds(2), circles[i]);
            fade.setFromValue(1.0);        // fully visible
            fade.setToValue(0.0);          // partially transparent
            fade.setCycleCount(FadeTransition.INDEFINITE); // repeat forever
            fade.setAutoReverse(true);     // fade back in after fading out
            fade.play();
        }


        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(event -> {
            // Your delayed code here

            navigateToLogin();
        });
        pause.play();

    }
    private void navigateToLogin() {
        ObservableList<Node> children = mainAnchorPane.getChildren();

        children.clear();


        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/Login/LoginPageForm.fxml"));

            mainAnchorPane.getChildren().add(load);

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

}
