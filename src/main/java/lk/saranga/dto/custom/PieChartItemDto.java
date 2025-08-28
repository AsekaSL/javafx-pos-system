package lk.saranga.dto.custom;

import lk.saranga.dto.SuperDto;

public class PieChartItemDto implements SuperDto {
    private String category;
    private int quantity;

    public PieChartItemDto() {
    }

    public PieChartItemDto(String category, int quantity) {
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
