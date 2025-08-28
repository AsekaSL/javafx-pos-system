package lk.saranga.dto.custom;

import lk.saranga.dto.SuperDto;

public class LineChartDetailDto implements SuperDto {
    private int numProduct;
    private double totPrice;

    public LineChartDetailDto() {
    }

    public LineChartDetailDto(int numProduct, double totPrice) {
        this.numProduct = numProduct;
        this.totPrice = totPrice;
    }

    public int getNumProduct() {
        return numProduct;
    }

    public void setNumProduct(int numProduct) {
        this.numProduct = numProduct;
    }

    public double getTotPrice() {
        return totPrice;
    }

    public void setTotPrice(double totPrice) {
        this.totPrice = totPrice;
    }
}
