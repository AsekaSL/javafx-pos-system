package lk.saranga.controller.orderManager;

import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import lk.saranga.anchorPane.VerticalPanes;
import lk.saranga.anchorPane.custom.OrderManagerSecondAnchorPane;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.CartService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderManagerSecondFormController {
    public AnchorPane achPaneOrders;

    private final CartService cartService = ServiceFactory.getInstance().getService(ServiceTypes.CART_SERVICE);
    public Label lblCusName;
    public Label txtOrderId;

    public void initialize() {
//        AnchorPane order1 = new OrderManagerSecondAnchorPane("/images/dashboard/item/Grill_Sandwich.png","Grill Cheese", 2,3100.2).getInstance();
//        AnchorPane order2 = new OrderManagerSecondAnchorPane("/images/dashboard/item/pizza.png", "Pizza", 1, 1600.5).getInstance();
//        AnchorPane order3 = new OrderManagerSecondAnchorPane("/images/dashboard/item/shawarma.png", "Shawarama", 1, 1600).getInstance();
//        AnchorPane order4 = new OrderManagerSecondAnchorPane("/images/dashboard/item/bison_burger.png", "Bison burger", 5, 1800.5).getInstance();
//
//        ScrollPane scrollPane = new VerticalPanes().addItems(order1, order2, order3, order4);
//
//        achPaneOrders.getChildren().add(scrollPane);
    }

    public void addOrderCart(int orderId) {
        lblCusName.setText(String.valueOf(orderId));
        try {
            List<ProductDto> list = cartService.getAllProducts(orderId);
            ArrayList<AnchorPane> anchorPanes = new ArrayList<>();
            for(ProductDto productDto : list) {
                AnchorPane instance = new OrderManagerSecondAnchorPane(productDto.getImagePath(), productDto.getName(), productDto.getQuantity(), productDto.getPrice()).getInstance();
                anchorPanes.add(instance);
            }
            ScrollPane scrollPane = new VerticalPanes().addItems(anchorPanes);

            achPaneOrders.getChildren().add(scrollPane);
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

}
