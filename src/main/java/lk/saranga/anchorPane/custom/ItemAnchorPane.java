package lk.saranga.anchorPane.custom;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class ItemAnchorPane {
    private AnchorPane achPaneItem;
    private ImageView imageView;
    private Label itemName;
    private Label itemPrice;
    private Label itemDiscription;
    private Rectangle clip;
    private ImageView starImage;
    private Label starPoint;
    private Button addProductButton;

    public ItemAnchorPane(String imageLink, String name, double price, String description, double points) {

        setAnchorPane();
        addImage(imageLink);
        setItemName(name);
        setItemPrice(price);
        setItemDiscription(description);
        setStarImagePonts(points);
        setAddProductButton();
    }


    private void addImage(String imageLink) {
        imageView = new ImageView(imageLink);
        imageView.setFitWidth(169);
        imageView.setFitHeight(111);
        imageView.setLayoutX(10);
        imageView.setLayoutY(20);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        clip = new Rectangle(169, 111);
        clip.setArcWidth(20);  // 2x your desired corner radius
        clip.setArcHeight(20);
        imageView.setClip(clip);
        achPaneItem.getChildren().add(imageView);

    }


    private void setAnchorPane() {
        achPaneItem = new AnchorPane();
        achPaneItem.setPrefHeight(249);
        achPaneItem.setPrefWidth(191);
        achPaneItem.setStyle(
                "-fx-background-color: white;"+
                        "-fx-border-color: #d1d1d1;"+
                        "-fx-border-width: 1px;"+
                        "-fx-border-radius: 10px;"+
                        "-fx-background-radius: 10px;"
        );
    }

    public AnchorPane getAnchorPane() {
        return achPaneItem;
    }

    private void setItemName(String name) {
        itemName = new Label(name);
        itemName.setStyle("-fx-font-size: 11px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        itemName.setLayoutX(10);
        itemName.setLayoutY(141);


        achPaneItem.getChildren().add(itemName);
    }

    private void setItemPrice(double priceItem) {
        String price = String.format("Rs. %,.2f",priceItem);

        itemPrice = new Label(price);

        itemPrice.setStyle("-fx-font-size: 11px; -fx-font-family: 'Poppins';-fx-font-weight: bold;-fx-text-fill: #f68022");
        itemPrice.setLayoutY(141);
        itemPrice.setLayoutX(110);
        achPaneItem.getChildren().add(itemPrice);
    }


    private void setItemDiscription(String description) {
        itemDiscription = new Label(description);
        itemDiscription.setWrapText(true);
        itemDiscription.setPrefWidth(169);
        itemDiscription.setStyle("-fx-font-size: 11px; -fx-font-family: 'Poppins';-fx-font-weight: bold;-fx-text-fill: #c7c7c7");
        itemDiscription.setLayoutX(10);
        itemDiscription.setLayoutY(161);

        achPaneItem.getChildren().add(itemDiscription);
    }

    private void setStarImagePonts(double pointNum) {

        starImage = new ImageView("/images/dashboard/star.png");
        starImage.setFitWidth(13);
        starImage.setFitHeight(15);
        starImage.setLayoutX(10);
        starImage.setLayoutY(206);
        String points = String.format("%.1f", pointNum);

        starPoint = new Label(points);
        starPoint.setLayoutX(28);
        starPoint.setLayoutY(206);
        starPoint.setStyle("-fx-font-size: 11px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");



        achPaneItem.getChildren().add(starImage);
        achPaneItem.getChildren().add(starPoint);
    }

    private void setAddProductButton() {
        setAddProductButton(new Button("+ Add Product"));
        getAddProductButton().setStyle("-fx-background-color: #f67f21;\n" +
                "-fx-text-fill: white;" +
                "-fx-border-color: transparent;" +
                "-fx-border-width: 0px;" +
                "-fx-background-radius: 11px;" +
                "-fx-border-radius: 11px;" +
                "-fx-cursor: hand;"+
                "-fx-font-size: 11px;"+
                "-fx-font-family: 'Poppins';");

        getAddProductButton().setPrefWidth(111);
        getAddProductButton().setPrefHeight(22);
        getAddProductButton().setLayoutX(70);
        getAddProductButton().setLayoutY(201);
        achPaneItem.getChildren().add(getAddProductButton());
    }

    public Button getAddProductButton() {
        return addProductButton;
    }

    public void setAddProductButton(Button addProductButton) {
        this.addProductButton = addProductButton;
    }
}