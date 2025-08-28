package lk.saranga.entity.custom;

import lk.saranga.entity.SuperEntity;

public class PieCartItem implements SuperEntity {
    private String category;
    private int quantity;

    public PieCartItem() {
    }

    public PieCartItem(String category, int quantity) {
        this.category = category;
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
