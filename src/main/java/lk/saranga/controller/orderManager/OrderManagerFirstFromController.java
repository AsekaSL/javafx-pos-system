package lk.saranga.controller.orderManager;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import lk.saranga.anchorPane.VerticalPanes;
import lk.saranga.anchorPane.custom.OrderItemAnchorPane;
import lk.saranga.dto.custom.OrderDto;
import lk.saranga.entity.custom.Order;
import lk.saranga.repo.custom.OrderReposertory;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.OrderService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderManagerFirstFromController {
    public AnchorPane anchoPaneAllOrder;
    public AnchorPane orderDetailAchPane;

    private final OrderService orderService = ServiceFactory.getInstance().getService(ServiceTypes.ORDER_SERVICE);

    public void initialize() {

        addOrders();

    }

    private void addOrders() {

        try {
            List<OrderDto> all = orderService.getAll();
            ArrayList<AnchorPane> anchorPanes = new ArrayList<>();

            for(OrderDto order : all) {
                AnchorPane instance = new OrderItemAnchorPane(order.getId(), 20, 4, order.isPlaceOrder(), order.getTotal()).getInstance();
                navigateOrderDashboard(instance,order.getId());
                anchorPanes.add(instance);
            }

            ScrollPane scrollPane = new VerticalPanes().addItems(anchorPanes);

            scrollPane.setPannable(true);

            scrollPane.setLayoutX(5);
            scrollPane.setLayoutY(5);

            anchoPaneAllOrder.setStyle("-fx-background-color: white;");

            AnchorPane.setTopAnchor(scrollPane,10.0);
            AnchorPane.setBottomAnchor(scrollPane,0.0);
            AnchorPane.setLeftAnchor(scrollPane,10.0);
            AnchorPane.setRightAnchor(scrollPane,10.0);

            Platform.runLater(() -> {
                Node lookup = scrollPane.lookup(".viewport");
                if(lookup != null) {
                    lookup.setStyle("-fx-background-color: white;");
                }
            });


            anchoPaneAllOrder.getChildren().add(scrollPane);

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void navigateOrderDashboard(AnchorPane anchorPane,int orderId) {
            anchorPane.setOnMouseClicked(e -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/orderManager/OrderManagerSecondForm.fxml"));
                    Node load = loader.load();

                    ObservableList<Node> children = orderDetailAchPane.getChildren();

                    children.clear();

                    OrderManagerSecondFormController controller = loader.getController();
                    controller.addOrderCart(orderId);

                    children.add(load);
                } catch (IOException ex) {
                    new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                }
            });
    }

    private void navigateOrderDashboard(ArrayList<AnchorPane> array) {
        for(AnchorPane anchorPane : array) {
            anchorPane.setOnMouseClicked(e -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/orderManager/OrderManagerSecondForm.fxml"));
                    Node load = loader.load();

                    ObservableList<Node> children = orderDetailAchPane.getChildren();

                    children.clear();

                    OrderManagerSecondFormController controller = loader.getController();
                    //controller.addOrderCart();

                    children.add(load);
                } catch (IOException ex) {
                    new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                }
            });
        }
    }

}
