package lk.saranga.anchorPane.custom;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class OrderManagerSecondAnchorPane {
    private AnchorPane anchorPane;
    private Rectangle clip;

    public OrderManagerSecondAnchorPane(String imageLink,String name,int quantity,double price) {
        setAnchorPane();
        setImage(imageLink);
        setNameQuantity(name,quantity);
        setPrice(price);
    }

    public AnchorPane getInstance() {
        return anchorPane;
    }

    private void setAnchorPane() {
        anchorPane = new AnchorPane();
        anchorPane.setStyle("-fx-background-color: white;"+
                "-fx-border-color: #b8b8b8;" +
                "-fx-border-width: 1px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;");
        anchorPane.setPrefWidth(470);
        anchorPane.setPrefHeight(90);
        anchorPane.setLayoutX(10);
        anchorPane.setLayoutY(10);
    }

    private void setImage(String imageLink) {
        ImageView imageView = new ImageView(imageLink);
        imageView.setFitWidth(70);
        imageView.setFitHeight(70);
        imageView.setLayoutY(10);
        imageView.setLayoutX(10);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        clip = new Rectangle(70, 70);
        clip.setArcWidth(20);  // 2x your desired corner radius
        clip.setArcHeight(20);
        imageView.setClip(clip);

        anchorPane.getChildren().add(imageView);
    }

    private void setNameQuantity(String name,int quantity) {
        String format = String.format("%s x %d", name, quantity);
        Label nameQuantity = new Label(format);
        nameQuantity.setStyle("-fx-font-size: 15px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        nameQuantity.setLayoutY(30);
        nameQuantity.setLayoutX(95);

        anchorPane.getChildren().add(nameQuantity);
    }

    private void setPrice(double itemPrice) {
        String format = String.format("Rs. %,.2f", itemPrice);
        Label price = new Label(format);
        price.setLayoutY(30);
        price.setLayoutX(300);
        price.setPrefWidth(150);
        price.setAlignment(Pos.CENTER_RIGHT);
        price.setStyle("-fx-font-size: 15px; -fx-font-family: 'Poppins';-fx-font-weight: bold; -fx-text-fill: #f67f21;");


        anchorPane.getChildren().add(price);
    }
}
