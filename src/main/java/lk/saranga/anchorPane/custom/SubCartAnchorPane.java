package lk.saranga.anchorPane.custom;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class SubCartAnchorPane {
    private AnchorPane anchorPane;
    private ImageView itemImage;
    private Rectangle clip;
    private Button negetiveButton;
    private Button positiveButton;
    private Label quantity;

    public SubCartAnchorPane(String imageLink,String name,double price,int quantity) {
        addItemAnchorPane();
        setItemImage(imageLink);
        setItemName(name);
        setItemPrice(price);
        setItemQuantity(quantity);
    }

    public AnchorPane getInstance() {
        return anchorPane;
    }

    private void addItemAnchorPane() {
        anchorPane = new AnchorPane();
        anchorPane.setPrefWidth(252);
        anchorPane.setPrefHeight(55);
    }

    private void setItemImage(String imageLink) {
        itemImage = new ImageView(imageLink);
        itemImage.setFitWidth(50);
        itemImage.setFitHeight(50);
        itemImage.setLayoutX(10);
        itemImage.setLayoutY(5);
        itemImage.setPreserveRatio(false);
        itemImage.setSmooth(true);

        clip = new Rectangle(50, 50);
        clip.setArcWidth(10);
        clip.setArcHeight(10);

        itemImage.setClip(clip);

        anchorPane.getChildren().add(itemImage);
    }

    private void setItemName(String name) {
        Label itemName = new Label(name);
        itemName.setStyle(
                "-fx-font-family: 'Poppins';" +
                        "-fx-font-size: 11.5px;" +
                        "-fx-font-weight: bold;");
        itemName.setLayoutX(70);
        itemName.setLayoutY(5);

        anchorPane.getChildren().add(itemName);
    }
    private void setItemPrice(double priceItem) {
        String price = String.format("Rs. %,.2f", priceItem);

        Label itemPrice = new Label(price);
        itemPrice.setStyle(
                "-fx-font-family: 'Poppins';" +
                        "-fx-font-size: 11.5px;" +
                        "-fx-font-weight: bold;"+
                        "-fx-text-fill: #f68022;");
        itemPrice.setLayoutX(70);
        itemPrice.setLayoutY(35);

        anchorPane.getChildren().add(itemPrice);
    }

    private  void setItemQuantity(int itemQuantity) {
        setNegetiveButton(new Button("-"));
        getNegetiveButton().setStyle(
                "-fx-background-color: #c9c9c9;" +
                        "-fx-text-fill: white;" +
                        "-fx-border-color: transparent;" +
                        "-fx-border-width: 0px;" +
                        "-fx-background-radius: 5px;" +
                        "-fx-border-radius: 5px;" +
                        "-fx-cursor: hand;"+
                        "-fx-font-size: 11px;"+
                        "-fx-font-family: 'Poppins';"
        );
        getNegetiveButton().setLayoutX(150);
        getNegetiveButton().setLayoutY(30);

        anchorPane.getChildren().add(getNegetiveButton());
        setQuantity(new Label(String.valueOf(itemQuantity)));
        getQuantity().setStyle("-fx-font-family: 'Poppins';" +
                "-fx-font-size: 11.5px;" +
                "-fx-font-weight: bold;");

        getQuantity().setLayoutY(35);
        getQuantity().setLayoutX(180);

        anchorPane.getChildren().add(getQuantity());

        setPositiveButton(new Button("+"));
        getPositiveButton().setStyle("-fx-background-color: #f67f21;" +
                "-fx-text-fill: white;" +
                "-fx-border-color: transparent;" +
                "-fx-border-width: 0px;" +
                "-fx-background-radius: 5px;" +
                "-fx-border-radius: 5px;" +
                "-fx-cursor: hand;"+
                "-fx-font-size: 11px;"+
                "-fx-font-family: 'Poppins';");
        getPositiveButton().setLayoutX(200);
        getPositiveButton().setLayoutY(30);

        anchorPane.getChildren().add(getPositiveButton());
    }

    public Button getNegetiveButton() {
        return negetiveButton;
    }

    public void setNegetiveButton(Button negetiveButton) {
        this.negetiveButton = negetiveButton;
    }

    public Button getPositiveButton() {
        return positiveButton;
    }

    public void setPositiveButton(Button positiveButton) {
        this.positiveButton = positiveButton;
    }

    public Label getQuantity() {
        return quantity;
    }

    public void setQuantity(Label quantity) {
        this.quantity = quantity;
    }
}
