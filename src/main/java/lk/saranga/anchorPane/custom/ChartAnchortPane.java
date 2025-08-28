package lk.saranga.anchorPane.custom;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import lk.saranga.dto.custom.LineChartDto;

import java.util.ArrayList;

public class ChartAnchortPane {
    public static ObservableList<PieChart.Data> pieChart(PieChart.Data...array) {
        ArrayList<PieChart.Data> list = new ArrayList<>();
        for(PieChart.Data item: array) {
            list.add(item);
        }
        return FXCollections.observableArrayList(list);
    }

    public static ObservableList<PieChart.Data> pieChart(ArrayList<PieChart.Data> array) {
        ArrayList<PieChart.Data> list = new ArrayList<>();
        for(PieChart.Data item: array) {
            list.add(item);
        }
        return FXCollections.observableArrayList(list);
    }

    public static LineChart<Number,Number> lineChart(LineChartDto...array) {
        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Number of Products");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Total income");
        LineChart<Number,Number> lineChartManagerDashboard = new LineChart<>(xAxis, yAxis);
        lineChartManagerDashboard.setPrefWidth(366);
        lineChartManagerDashboard.setPrefHeight(215);
        lineChartManagerDashboard.setLayoutX(5);
        lineChartManagerDashboard.setLayoutY(60);
        lineChartManagerDashboard.setCreateSymbols(false);

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName("Example Series");
        for(LineChartDto dto : array) {
            series.getData().add(new XYChart.Data<>(dto.getNumProducts(), dto.getTotalIncome()));
        }



        lineChartManagerDashboard.getStyleClass().add("linechart");
        lineChartManagerDashboard.setLegendVisible(false);

        lineChartManagerDashboard.getData().add(series);

        return  lineChartManagerDashboard;
    }
    public static LineChart<Number,Number> lineChart(ArrayList<LineChartDto> array) {
        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Number of Products");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Total income");
        LineChart<Number,Number> lineChartManagerDashboard = new LineChart<>(xAxis, yAxis);
        lineChartManagerDashboard.setPrefWidth(366);
        lineChartManagerDashboard.setPrefHeight(215);
        lineChartManagerDashboard.setLayoutX(5);
        lineChartManagerDashboard.setLayoutY(60);
        lineChartManagerDashboard.setCreateSymbols(false);

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName("Example Series");
        for(LineChartDto dto : array) {
            series.getData().add(new XYChart.Data<>(dto.getNumProducts(), dto.getTotalIncome()));
        }



        lineChartManagerDashboard.getStyleClass().add("linechart");
        lineChartManagerDashboard.setLegendVisible(false);

        lineChartManagerDashboard.getData().add(series);

        return  lineChartManagerDashboard;
    }
}
