package lk.saranga.anchorPane.custom;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class OrderItemAnchorPane {
    private AnchorPane anchorPane;
    private Label orderNumber;

    public OrderItemAnchorPane(int orderNum,int tableNum, int guestNum,boolean status,double price) {
        setAnchorPane();
        setOrderNumber(orderNum);
        setTableGuest(tableNum, guestNum);
        setPaidStatus(status);
        setPrice(price);
    }

    public AnchorPane getInstance() {
        return anchorPane;
    }

    private void setAnchorPane() {
        anchorPane = new AnchorPane();
        anchorPane.setPrefWidth(294);
        anchorPane.setPrefHeight(81);
        anchorPane.setStyle("-fx-background-color: #eeeeee;"+
                "-fx-border-radius: 10px;"+
                "-fx-background-radius: 10px;");
        anchorPane.setLayoutX(10);
        anchorPane.setLayoutY(10);
    }

    private void setOrderNumber(int orderNum) {
        setOrderNumber(new Label("Order #" + orderNum));
        getOrderNumber().setLayoutX(15);
        getOrderNumber().setLayoutY(15);
        getOrderNumber().setStyle("-fx-font-size: 14px; -fx-font-family: 'Poppins';-fx-font-weight: 500;");
        anchorPane.getChildren().add(getOrderNumber());
    }


    private void setTableGuest(int tableNum, int guestNum) {
        String format = String.format("Table: %d   Guest : %d", tableNum, guestNum);
        Label tableGuestLbl = new Label(format);
        tableGuestLbl.setStyle("-fx-font-size: 12px; -fx-font-family: 'Poppins';-fx-font-weight: 500; -fx-text-fill: #717171;");
        tableGuestLbl.setLayoutX(15);
        tableGuestLbl.setLayoutY(42);

        anchorPane.getChildren().add(tableGuestLbl);
    }

    private void setPaidStatus(boolean status) {
        Label paidStatus = new Label( status ? "Paid" : "UnPaid");
        paidStatus.setStyle("-fx-font-size: 13px; -fx-font-family: 'Poppins';-fx-font-weight: 500;"+ ((status) ? " -fx-text-fill: #0fa200;" : "-fx-text-fill: #f57f20;") );
        paidStatus.setLayoutY(15);
        paidStatus.setLayoutX(180);
        paidStatus.setAlignment(Pos.CENTER_RIGHT);
        paidStatus.setPrefWidth(100);


        anchorPane.getChildren().add(paidStatus);
    }

    private void setPrice(double price) {
        String format = String.format("Rs. %,.2f", price);
        Label priceItem = new Label(format);
        priceItem.setStyle("-fx-font-size: 13px; -fx-font-family: 'Poppins';-fx-font-weight: 500;");
        priceItem.setLayoutY(42);
        priceItem.setLayoutX(180);
        priceItem.setAlignment(Pos.CENTER_RIGHT);
        priceItem.setPrefWidth(100);

        anchorPane.getChildren().add(priceItem);
    }

    public Label getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(Label orderNumber) {
        this.orderNumber = orderNumber;
    }
}
