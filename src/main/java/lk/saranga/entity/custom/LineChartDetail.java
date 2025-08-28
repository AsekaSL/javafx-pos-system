package lk.saranga.entity.custom;

import lk.saranga.entity.SuperEntity;

public class LineChartDetail implements SuperEntity {
    private int numProduct;
    private double totPrice;

    public LineChartDetail() {
    }

    public LineChartDetail(int numProduct, double totPrice) {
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
