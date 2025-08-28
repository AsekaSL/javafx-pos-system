package lk.saranga.controller.manager;


import javafx.event.ActionEvent;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import lk.saranga.anchorPane.VerticalPanes;
import lk.saranga.anchorPane.custom.BestSellingItemAnchorPane;
import lk.saranga.anchorPane.custom.ChartAnchortPane;
import lk.saranga.dto.custom.LineChartDetailDto;
import lk.saranga.dto.custom.LineChartDto;
import lk.saranga.dto.custom.PieChartItemDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.repo.custom.OrderReposertory;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.CartService;
import lk.saranga.services.custom.OrderService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class ManagerFormController {
    public PieChart peiChartTotalIncome;
    public AnchorPane AnchorPaneManageDashboard;
    public AnchorPane lineChartAnchorPane;
    public AnchorPane lineChartAnchorPane1;
    public AnchorPane manager;
    public Button btnToday;
    public Button btnThisWeek;
    public Button btnThisMonth;
    public Button btnThisYear;
    public Label txtTotal;
    public Label lblAllTotal;

    private final OrderService orderService = ServiceFactory.getInstance().getService(ServiceTypes.ORDER_SERVICE);
    private final CartService cartService = ServiceFactory.getInstance().getService(ServiceTypes.CART_SERVICE);
    public Label lblTotalPercentage;


    public void initialize() {
        setPeiChartTotalIncome("Today");
        setLineChart();
        addItems("Today");

        addPrices("Today");
    }

    private void addItems(String date) {

        try {
            List<ProductDto> list = orderService.serchProduct(date);
            ArrayList<AnchorPane> dtos = new ArrayList<>();
            for (ProductDto productDto : list) {
                AnchorPane instance = new BestSellingItemAnchorPane(productDto.getImagePath(), productDto.getName(), productDto.getPrice(), productDto.getQuantity()).getInstance();
                dtos.add(instance);
            }

            ScrollPane scrollPane = new VerticalPanes().addItems(dtos);
            manager.getChildren().add(scrollPane);

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    private void addPrices(String date) {
        try {
            double priceToday = orderService.searchPirce(date);
            txtTotal.setText(String.format("Rs. %,.2f",priceToday));

            double all = orderService.searchPirce("All");
            lblAllTotal.setText(String.format("Rs. %,.2f",all));

            lblTotalPercentage.setText(String.format( "(+ %.2f%s Increase)",+(priceToday / all * 100),"%"));



        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }


    private void setPeiChartTotalIncome(String date) {

        try {
            List<PieChartItemDto> list = cartService.getPieChartDetails(date);

            ArrayList<PieChart.Data> data = new ArrayList<>();

            for(PieChartItemDto pieChartItemDto : list) {
                PieChart.Data item = new PieChart.Data(pieChartItemDto.getCategory(), pieChartItemDto.getQuantity());
                data.add(item);
            }

            peiChartTotalIncome.setData(ChartAnchortPane.pieChart(data));

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void setLineChart() {

        try {
            List<LineChartDetailDto> list = cartService.getLineChartDetails();
            ArrayList<LineChartDto> lineChartDtos = new ArrayList<>();
            for(LineChartDetailDto lineChartDetailDto : list) {
                LineChartDto dto = new LineChartDto(lineChartDetailDto.getNumProduct(), lineChartDetailDto.getTotPrice());
                lineChartDtos.add(dto);
            }

            LineChart<Number, Number> lineChart = ChartAnchortPane.lineChart(lineChartDtos);

            lineChartAnchorPane.getStylesheets().add("/styles/managerFormStyle.css");
            lineChartAnchorPane.getChildren().add(lineChart);

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }


    }


    public void btnTodayOnAction(ActionEvent actionEvent) {
        addPrices("Today");
        addItems("Today");
        setPeiChartTotalIncome("Today");
        btnToday.setStyle("-fx-background-color: #f57f20;" + "-fx-text-fill: white;");
        btnThisWeek.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisMonth.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisYear.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
    }

    public void btnThisWeekOnAction(ActionEvent actionEvent) {
        addPrices("Week");
        addItems("Week");
        setPeiChartTotalIncome("Week");
        btnToday.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisWeek.setStyle("-fx-background-color: #f57f20;" + "-fx-text-fill: white;");
        btnThisMonth.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisYear.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
    }

    public void btnThisMonthOnAction(ActionEvent actionEvent) {
        addPrices("Month");
        addItems("Month");
        setPeiChartTotalIncome("Month");
        btnToday.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisWeek.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisMonth.setStyle("-fx-background-color: #f57f20;" + "-fx-text-fill: white;");
        btnThisYear.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
    }

    public void btnThisYearOnAction(ActionEvent actionEvent) {
        addPrices("Year");
        addItems("Year");
        setPeiChartTotalIncome("Year");
        btnToday.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisWeek.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisMonth.setStyle("-fx-background-color: #f2f2f2;" + "-fx-text-fill: #a7a7a7;");
        btnThisYear.setStyle("-fx-background-color: #f57f20;" + "-fx-text-fill: white;");
    }
}
