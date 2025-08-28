package lk.saranga.TM;

import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class ProductTM {
    private AnchorPane product;
    private Label status;
    private int id;
    private int quantity;
    private String price;
    private AnchorPane anchorPane;

    public ProductTM() {
    }

    public ProductTM(AnchorPane productImage, Label status, int id, int quantity, String price, AnchorPane anchorPane) {
        this.product = productImage;
        this.status = status;
        this.id = id;
        this.quantity = quantity;
        this.price = price;
        this.anchorPane = anchorPane;
    }

    public AnchorPane getProduct() {
        return product;
    }

    public void setProduct(AnchorPane product) {
        this.product = product;
    }

    public Label getStatus() {
        return status;
    }

    public void setStatus(Label status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public AnchorPane getAnchorPane() {
        return anchorPane;
    }

    public void setAnchorPane(AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
    }
}
