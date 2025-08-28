package lk.saranga.anchorPane.custom;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class BestSellingItemAnchorPane {
    private AnchorPane itemPane;

    public BestSellingItemAnchorPane(String imageLink,String itemName,double price,int orders) {
        setAnchorPane();
        setItemImage(imageLink);
        setItemName(itemName);
        setItemPrice(price);
        setItemOrders(orders);
    }

    public AnchorPane getInstance() {
        return itemPane;
    }


    private void setAnchorPane() {
        itemPane = new AnchorPane();
        itemPane.setPrefWidth(362);
        itemPane.setPrefHeight(60);
    }

    private void setItemImage(String imageLink) {
        ImageView itemImage = new ImageView(imageLink);
        itemImage.setFitHeight(50);
        itemImage.setFitWidth(60);
        itemImage.setLayoutY(5);

        itemImage.setPreserveRatio(false);
        itemImage.setSmooth(true);

        Rectangle clip = new Rectangle(60, 50);
        clip.setArcWidth(10);
        clip.setArcHeight(10);
        itemImage.setClip(clip);

        itemPane.getChildren().add(itemImage);
    }

    private void setItemName(String name) {
        Label itemName = new Label(name);
        itemName.setStyle("-fx-font-size: 12px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        itemName.setLayoutX(70);
        itemName.setLayoutY(10);

        itemPane.getChildren().add(itemName);
    }

    private void setItemPrice(double priceItem) {
        String price = String.format("Rs. %,.2f", priceItem);
        Label itemPrice = new Label(price);
        itemPrice.setStyle("-fx-font-size: 12px; -fx-font-family: 'Poppins';-fx-font-weight: bold; -fx-text-fill: #f57f20");
        itemPrice.setLayoutY(30);
        itemPrice.setLayoutX(70);

        itemPane.getChildren().add(itemPrice);
    }

    private void setItemOrders(int orders) {
        Label itemOrders = new Label(String.valueOf(orders));
        itemOrders.setStyle("-fx-font-size: 12px; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        itemOrders.setAlignment(Pos.CENTER_RIGHT);
        itemOrders.setPrefWidth(100);
        itemOrders.setLayoutX(255);
        itemOrders.setLayoutY(20);

        itemPane.getChildren().add(itemOrders);
    }
}
