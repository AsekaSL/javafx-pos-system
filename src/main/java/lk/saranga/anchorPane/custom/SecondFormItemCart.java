package lk.saranga.anchorPane.custom;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class SecondFormItemCart {
    private AnchorPane itemCartAnchorPane;
    private ImageView imageView;
    private Rectangle clip;
    private Button deleteButton;

    public SecondFormItemCart(String imageLink,String itemName,double price,int quantity) {
        setItemCartAnchorPane();
        setItemImage(imageLink);
        setItemName(itemName);
        setItemPrice(price);
        setItemQuantity(quantity);
        setDeleteButton();
    }

    public AnchorPane getInstance() {
        return itemCartAnchorPane;
    }

    private void setItemCartAnchorPane() {
        itemCartAnchorPane = new AnchorPane();
        itemCartAnchorPane.setStyle( "-fx-border-width: 1px;"+
                "-fx-border-radius: 10px;"+
                "-fx-background-radius: 10px;"+
                "-fx-border-color: #cfcfcf;"+
                "-fx-background-color: white;");
        itemCartAnchorPane.setPrefWidth(570);
        itemCartAnchorPane.setPrefHeight(100);


    }

    private void setItemImage(String imageLink) {
        imageView = new ImageView(imageLink);
        imageView.setFitWidth(95);
        imageView.setFitHeight(80);
        imageView.setLayoutY(10);
        imageView.setLayoutX(10);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        clip = new Rectangle(95, 80);
        clip.setArcWidth(20);  // 2x your desired corner radius
        clip.setArcHeight(20);
        imageView.setClip(clip);

        itemCartAnchorPane.getChildren().add(imageView);
    }

    private void setItemName(String name) {
        Label itemName = new Label(name);
        itemName.setStyle("-fx-font-size: 13.3px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        itemName.setLayoutX(120);
        itemName.setLayoutY(40);

        itemCartAnchorPane.getChildren().add(itemName);
    }

    private void setItemPrice(double priceItem) {
        String price = String.format("Rs. %,.2f", priceItem);

        Label itemPrice = new Label(price);
        itemPrice.setStyle("-fx-font-size: 13.3px; -fx-font-family: 'Poppins';-fx-font-weight: bold; -fx-text-fill: #f57f20");
        itemPrice.setLayoutX(250);
        itemPrice.setLayoutY(40);

        itemCartAnchorPane.getChildren().add(itemPrice);
    }

    private void setItemQuantity(int quantityItem) {
        String quantity = String.format("Quantity: %d", quantityItem);

        Label itemQuantity = new Label(quantity);
        itemQuantity.setStyle("-fx-font-size: 13.3px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        itemQuantity.setLayoutX(360);
        itemQuantity.setLayoutY(40);

        itemCartAnchorPane.getChildren().add(itemQuantity);
    }

    private void setDeleteButton() {
        setDeleteButton(new Button("X"));
        getDeleteButton().setStyle("-fx-font-size: 13.3px;" + "" +
                " -fx-font-family: 'Poppins';" +
                "-fx-font-weight: bold; " +
                "-fx-background-color: white;" +
                "-fx-border-width: transparent");
        getDeleteButton().setLayoutX(500);
        getDeleteButton().setLayoutY(35);


        itemCartAnchorPane.getChildren().add(getDeleteButton());
    }

    public Button getDeleteButton() {
        return deleteButton;
    }

    public void setDeleteButton(Button deleteButton) {
        this.deleteButton = deleteButton;
    }
}
