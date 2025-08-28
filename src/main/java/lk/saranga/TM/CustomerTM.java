package lk.saranga.TM;

import javafx.scene.layout.AnchorPane;

public class CustomerTM {
    private AnchorPane imageView;
    private int order;
    private double spent;
    private String gender;
    private String phoneNumber;
    private AnchorPane onActionPane;

    public CustomerTM() {
    }

    public CustomerTM(AnchorPane imageView, int order, double spent, String gender, String phoneNumber, AnchorPane onActionPane) {
        this.imageView = imageView;
        this.order = order;
        this.spent = spent;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.onActionPane = onActionPane;
    }

    public AnchorPane getImageView() {
        return imageView;
    }

    public void setImageView(AnchorPane imageView) {
        this.imageView = imageView;
    }

    public int getOrder() {
        return order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public double getSpent() {
        return spent;
    }

    public void setSpent(double spent) {
        this.spent = spent;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public AnchorPane getOnActionPane() {
        return onActionPane;
    }

    public void setOnActionPane(AnchorPane onActionPane) {
        this.onActionPane = onActionPane;
    }
}
