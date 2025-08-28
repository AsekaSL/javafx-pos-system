package lk.saranga.dto.custom;

import lk.saranga.dto.SuperDto;

public class CartDto implements SuperDto {
    private int id;
    private int orderId;
    private int customerId;
    private int productId;
    private int quantity;

    public CartDto() {
    }

    public CartDto(int id, int orderId, int customerId, int productId, int quantity) {
        this.id = id;
        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
