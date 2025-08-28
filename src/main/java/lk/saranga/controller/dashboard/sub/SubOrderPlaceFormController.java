package lk.saranga.controller.dashboard.sub;


import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import lk.saranga.anchorPane.VerticalPanes;
import lk.saranga.anchorPane.custom.SubCartAnchorPane;
import lk.saranga.controller.dashboard.DashboardController;
import lk.saranga.dto.custom.CartDto;
import lk.saranga.dto.custom.OrderDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.CartService;
import lk.saranga.services.custom.OrderService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class SubOrderPlaceFormController {
    public AnchorPane anchorCartItems;
    public AnchorPane maInAnorPane;
    public Label txtTotal;
    public Label lblOrderId;
    public Label lblTax;
    public Label lblDiscount;
    public Label lblAllTotal;
    private DashboardController dashboardController;
    private double tot;
    private double tax;
    private double dis;


    private final CartService cartService = ServiceFactory.getInstance().getService(ServiceTypes.CART_SERVICE);
    private OrderService orderService = ServiceFactory.getInstance().getService(ServiceTypes.ORDER_SERVICE);

    public void initialize() {
    }

    public void setProductCart() {
        int count = 0;
        try {
            List<ProductDto> allCart = cartService.getAllCart();
            ArrayList<AnchorPane> anchorPanes = new ArrayList<>();
            for (ProductDto productDto : allCart) {

                SubCartAnchorPane subCartAnchorPane = new SubCartAnchorPane(productDto.getImagePath(), productDto.getName(), productDto.getPrice(), productDto.getQuantity());
                //Quantity add button
                subCartAnchorPane.getPositiveButton().setOnAction(e -> {
                    try {
                        boolean b = cartService.updateQuantity(productDto.getId(), Integer.parseInt(subCartAnchorPane.getQuantity().getText()) + 1);
                        setProductCart();
                    } catch (SQLException | ClassNotFoundException ex) {
                        new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                    }
                });
                //Quantity negative button
                subCartAnchorPane.getNegetiveButton().setOnAction(e-> {
                    int quantity = Integer.parseInt(subCartAnchorPane.getQuantity().getText());
                    try {
                        if (quantity == 1) {
                            cartService.delete(productDto.getId());
                            setProductCart();
                        } else {
                            cartService.updateQuantity(productDto.getId(), (quantity - 1));
                            setProductCart();
                        }
                    } catch (SQLException | ClassNotFoundException ex) {
                        new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                    }
                });
                AnchorPane instance = subCartAnchorPane.getInstance();
                anchorPanes.add(instance);
            }
            ScrollPane scrollPane = new VerticalPanes().addItems(anchorPanes);
            count++;
            anchorCartItems.setStyle("-fx-background-color: white;");
            scrollPane.setStyle("-fx-background-color: white;");
            anchorCartItems.getChildren().add(scrollPane);
            if (count < 2) {
                Platform.runLater(() -> {
                    Node viewport = scrollPane.lookup(".viewport");
                    if (viewport != null) {
                        viewport.setStyle("-fx-background-color: white;"); // or transparent, etc.
                    } else {
                        System.out.println("Viewport is still null.");
                    }
                });
            }
            //Add order id to Label
            Optional<Integer> last = orderService.getLast();
            if (last.isPresent()) {
                lblOrderId.setText(String.valueOf(last.get()));
            }

            setPrices(last.get());

        } catch (SQLException | ClassNotFoundException e) {
           new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }
    private void setPrices(int orderId) {
        try {
            Optional<Integer> allprice = cartService.getAllprice(orderId);
            tot = allprice.isPresent() ? allprice.get() : 0;
            txtTotal.setText(String.format("Rs.%,.2f",tot));

            tax = 30 + (((int )tot) / 5000) * 30;
            lblTax.setText(String.format("Rs. %,.2f",tax));

            dis = 16 +  (((int) tot) / 5000 ) * 30;
            lblDiscount.setText(String.format("Rs. %,.2f", dis));

            lblAllTotal.setText(String.format("Rs. %,.2f",tot + tax - dis));

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }


    public void lblCloseButton(MouseEvent mouseEvent) {
        try {
            boolean b = cartService.deleteAll();
            boolean b1 = orderService.deleteAll();
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
        navigate("/view/Dashboard/sub/DashboardSecondForm.fxml");
    }

    public void btnPlaceOrder(ActionEvent actionEvent) {
        ObservableList<Node> children = dashboardController.anchorManager.getChildren();

        children.clear();

        try {

            OrderDto orderDto = collectOrder();
            orderService.upadte(orderDto);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Dashboard/sub/OrderPlaceSecondForm.fxml"));
            Node load = loader.load();
            OrderPlaceSecondFormController controller = loader.getController();

            controller.setDashboardController(this.getDashboardController());

            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void navigate(String link) {
        ObservableList<Node> children = maInAnorPane.getChildren();
        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource(link));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public DashboardController getDashboardController() {
        return dashboardController;
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }

    private OrderDto collectOrder() {
        OrderDto orderDto = new OrderDto();
        orderDto.setId(Integer.parseInt(lblOrderId.getText()));
        orderDto.setTotal(tot);
        orderDto.setPlaceOrder(false);
        orderDto.setTax(tax);
        orderDto.setDiscount(dis);
        return orderDto;
    }

}
