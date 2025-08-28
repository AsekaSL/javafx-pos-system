package lk.saranga.controller.setting;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class SettingFirstFormController {
    public AnchorPane subAnchorPane;
    public AnchorPane anchorPane;
    public Button btnPersonal;
    public Button btnEmployManagement;
    public Button btnLoginPass;

    public void initialize() {

        setImage();

        navigate("/view/setting/sub/settingDefaultForm.fxml");

    }

    private void setImage() {
        ImageView profileImage = new ImageView("/images/setting/profile.jpg");
        profileImage.setLayoutX(100);
        profileImage.setLayoutY(50);
        profileImage.setFitWidth(150);
        profileImage.setFitHeight(150);
        profileImage.setPreserveRatio(false);
        profileImage.setSmooth(true);

        Rectangle clip = new Rectangle(150, 150);
        clip.setArcWidth(150);  // 2x your desired corner radius
        clip.setArcHeight(150);
        profileImage.setClip(clip);

        subAnchorPane.getChildren().add(profileImage);

        ImageView editImage = new ImageView("/images/setting/edit-setting-icon.png");
        editImage.setFitHeight(30);
        editImage.setFitWidth(30);
        editImage.setLayoutY(50);
        editImage.setLayoutX(200);
        editImage.setOnMouseClicked(e -> {
            ObservableList<Node> children = anchorPane.getChildren();
            children.clear();

            try {
                Node load = FXMLLoader.load(getClass().getResource("/view/setting/sub/settingThirdForm.fxml"));
                children.add(load);
            } catch (IOException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        subAnchorPane.getChildren().add(editImage);

    }

    public void btnPersonalnfoOnAction(ActionEvent actionEvent) {
        btnPersonal.setStyle("-fx-text-fill: white;" + "-fx-background-color: #f67f21;");
        btnEmployManagement.setStyle("-fx-text-fill: black;" + "-fx-background-color: #e9e9e9;");
        btnLoginPass.setStyle("-fx-text-fill: black;" + "-fx-background-color: #e9e9e9;");

        navigate("/view/setting/sub/settingDefaultForm.fxml");
    }

    public void btnEmploManagementOnAction(ActionEvent actionEvent) {
        btnPersonal.setStyle("-fx-text-fill: black;" + "-fx-background-color: #e9e9e9;");
        btnEmployManagement.setStyle("-fx-text-fill: white;" + "-fx-background-color: #f67f21;");
        btnLoginPass.setStyle("-fx-text-fill: black;" + "-fx-background-color: #e9e9e9;");

        navigate("/view/setting/sub/settingSecondForm.fxml");
    }

    public void btnLoginPassOnAction(ActionEvent actionEvent) {
        btnPersonal.setStyle("-fx-text-fill: black;" + "-fx-background-color: #e9e9e9;");
        btnEmployManagement.setStyle("-fx-text-fill: black;" + "-fx-background-color: #e9e9e9;");
        btnLoginPass.setStyle("-fx-text-fill: white;" + "-fx-background-color: #f67f21;");

        navigate("/view/setting/sub/settingForthForm.fxml");
    }

    public void lblLogOut(MouseEvent mouseEvent) {
        Stage window = (Stage) subAnchorPane.getScene().getWindow();

        window.close();

        try {
            Parent load = FXMLLoader.load(getClass().getResource("/view/LoadingPageFrom.fxml"));
            Scene scene = new Scene(load);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    private void navigate(String link) {
        ObservableList<Node> children = anchorPane.getChildren();
        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource(link));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }
}
