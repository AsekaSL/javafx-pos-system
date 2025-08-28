package lk.saranga.dto.custom;

import lk.saranga.dto.SuperDto;

public class LineChartDto implements SuperDto {
    private int numProducts;
    private double totalIncome;

    public LineChartDto() {
    }

    public LineChartDto(int numProducts, double totalIncome) {
        this.numProducts = numProducts;
        this.totalIncome = totalIncome;
    }

    public int getNumProducts() {
        return numProducts;
    }

    public void setNumProducts(int numProducts) {
        this.numProducts = numProducts;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(double totalIncome) {
        this.totalIncome = totalIncome;
    }
}
