package lk.saranga.entity.custom;

import lk.saranga.entity.SuperEntity;

public class Order implements SuperEntity {
    private int id;
    private double total;
    private boolean placeOrder;
    private double tax;
    private double discount;

    public Order() {
    }

    public Order(int id, double total, boolean placeOrder, double tax, double discount) {
        this.id = id;
        this.total = total;
        this.placeOrder = placeOrder;
        this.tax = tax;
        this.discount = discount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public boolean isPlaceOrder() {
        return placeOrder;
    }

    public void setPlaceOrder(boolean placeOrder) {
        this.placeOrder = placeOrder;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
