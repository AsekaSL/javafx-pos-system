package lk.saranga.controller.dashboard.sub;


import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import lk.saranga.anchorPane.VerticalPanes;
import lk.saranga.anchorPane.custom.SecondFormItemCart;
import lk.saranga.controller.dashboard.DashboardController;
import lk.saranga.dto.custom.CustomerDto;
import lk.saranga.dto.custom.OrderDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.CartService;
import lk.saranga.services.custom.CustomerService;
import lk.saranga.services.custom.OrderService;
import lk.saranga.services.custom.ProductService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderPlaceSecondFormController {

    public AnchorPane secondAnchorPaneItems;
    public AnchorPane mainAnchorPane;
    public TextField txtCustomerId;
    public TextField txtCustomerName;
    public TextField txtCustomerGender;
    public TextField txtCustomerCity;
    public TextField txtCustomerEmail;
    public TextField txtCustomerPNumber;
    public TextArea txtCustomerAddress;
    public Label lblOrderId;
    public Label lblSubTotal;
    public Label lblTax;
    public Label lblDiscount;
    public Label lblTotal;
    private DashboardController dashboardController;

    private final OrderService orderService = ServiceFactory.getInstance().getService(ServiceTypes.ORDER_SERVICE);
    private final CartService cartService = ServiceFactory.getInstance().getService(ServiceTypes.CART_SERVICE);
    private final CustomerService customerService = ServiceFactory.getInstance().getService(ServiceTypes.CUSTOMER_SERVICE);
    private final ProductService productService = ServiceFactory.getInstance().getService(ServiceTypes.PRODUCT_SERVICE);

    public void initialize() {
        addCartItem();
        setPrices();

        lblOrderId.setText(String.valueOf(getOrderId()));

    }

    private void addCartItem() {

        try {
            List<ProductDto> allCart = cartService.getAllCart();
            ArrayList<AnchorPane> list = new ArrayList<>();
            for(ProductDto productDto : allCart) {
                SecondFormItemCart secondFormItemCart = new SecondFormItemCart(productDto.getImagePath(), productDto.getName(), productDto.getPrice(), productDto.getQuantity());
                secondFormItemCart.getDeleteButton().setOnAction(e -> {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Do you want delete?", ButtonType.YES, ButtonType.NO);
                    Optional<ButtonType> buttonType = alert.showAndWait();
                    if (buttonType.isPresent()) {
                        if(buttonType.get().equals(ButtonType.YES)) {
                            try {
                                boolean delete = cartService.delete(productDto.getId());
                                if (!delete) {
                                    new Alert(Alert.AlertType.ERROR, "Cancel delete deletion").show();
                                }else {
                                    addCartItem();
                                }
                            } catch (SQLException | ClassNotFoundException ex) {
                                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                            }
                        }else {
                            new Alert(Alert.AlertType.ERROR, "Cancel the deletion").show();
                        }
                    }else {
                        new Alert(Alert.AlertType.ERROR, "Cancel the deletion").show();
                    }
                });

                AnchorPane instance = secondFormItemCart.getInstance();
                list.add(instance);
            }
            secondAnchorPaneItems.setStyle("-fx-background-color: white;");
            secondAnchorPaneItems.getChildren().add(new VerticalPanes().addItems(list));
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    public void btnPlaceOrder(ActionEvent actionEvent) {
        try {
            List<ProductDto> list = cartService.getAllCart();
            ArrayList<ProductDto> productDtos = new ArrayList<>();

            for (ProductDto productDto : list) {
                Optional<ProductDto> search = productService.search(productDto.getId());
                ProductDto productDto1 = search.get();
                productDto1.setQuantity(productDto1.getQuantity() - productDto.getQuantity());
                productDtos.add(productDto1);
            }
            productService.upateQuantity(productDtos);

            cartService.updateCustomer(getOrderId(),Integer.parseInt(txtCustomerId.getText()));
            orderService.updateStatus(true,getOrderId());




            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Dashboard/sub/OrderPlaceThirdForm.fxml"));
            Node load = loader.load();
            OrderPlaceThirdConroller controller = loader.getController();
            controller.setDashboardController(this.getDashboardController());

            ObservableList<Node> children = mainAnchorPane.getChildren();
            children.clear();

            children.add(load);

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public DashboardController getDashboardController() {
        return dashboardController;
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }

    public void txtCustomerIdOnAction(ActionEvent actionEvent) {
        try {
            Optional<CustomerDto> search = customerService.search(Integer.parseInt(txtCustomerId.getText()));
            if (search.isPresent()) {
                CustomerDto customerDto = search.get();
                txtCustomerName.setText(customerDto.getName());
                txtCustomerGender.setText(customerDto.getGender().toLowerCase().equals("m") ? "Male" : "Female");
                txtCustomerCity.setText(customerDto.getAddress());
                txtCustomerEmail.setText(customerDto.getEmail());
                txtCustomerPNumber.setText(customerDto.getPhoneNumber());
                txtCustomerAddress.setText(customerDto.getAddress());
            }else {
                new Alert(Alert.AlertType.ERROR, "Invalid ID").showAndWait();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void setPrices() {
        try {
            Optional<OrderDto> search = orderService.search(getOrderId());
            if (search.isPresent()) {
                OrderDto orderDto = search.get();
                lblSubTotal.setText(String.format("Rs. %,.2f",orderDto.getTotal()));
                lblTax.setText(String.format("Rs. %,.2f", orderDto.getTax()));
                lblDiscount.setText(String.format("Rs. %,.2f", orderDto.getDiscount()));
                lblTotal.setText(String.format("Rs. %,.2f", orderDto.getTotal() - orderDto.getTax() + orderDto.getDiscount()));
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private int getOrderId() {
        try {
            int orderId = orderService.serachLast();
            return orderId;
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
        return -1;
    }
}
