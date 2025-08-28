package lk.saranga.controller.dashboard.sub;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import lk.saranga.anchorPane.HorizontalItemsPane;
import lk.saranga.anchorPane.VerticalItemsPane;
import lk.saranga.anchorPane.custom.ItemAnchorPane;
import lk.saranga.controller.dashboard.DashboardController;
import lk.saranga.dto.custom.CartDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.CartService;
import lk.saranga.services.custom.OrderService;
import lk.saranga.services.custom.ProductService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class DashboardFirstForm {
    public AnchorPane itemSubPane;
    public TextField txtSearchBar;
    private DashboardSecondForm dashboardSecondForm;
    private DashboardController dashboardController;

    private final ProductService productService = ServiceFactory.getInstance().getService(ServiceTypes.PRODUCT_SERVICE);
    private final CartService cartService = ServiceFactory.getInstance().getService(ServiceTypes.CART_SERVICE);
    private final OrderService orderService = ServiceFactory.getInstance().getService(ServiceTypes.ORDER_SERVICE);

    public void initialize() {
        itemSubPane.setStyle("-fx-background-color: white;");
        createAll();

    }

    public void createAll() {
        try {
            List<ProductDto> all = productService.getAll();
            if (!all.isEmpty()) {
                ArrayList<AnchorPane> itemAnchorPanes = new ArrayList<>();
                for (ProductDto product : all) {
                    ItemAnchorPane itemAnchorPane = new ItemAnchorPane(product.getImagePath(), product.getName(), product.getPrice(), "Beetroot,Potato,Bell Paper, Sandwich Masala", product.getPoints());
                    addActionSubPane(itemAnchorPane,product.getId());
                    itemAnchorPanes.add(itemAnchorPane.getAnchorPane());
                }
                createFullItemPane(itemAnchorPanes);
            }else {
                new Alert(Alert.AlertType.ERROR, "There don't have any product please add").show();
            }

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void createFullItemPane(ArrayList<AnchorPane> list) {
        ArrayList<HBox> hBoxes = new ArrayList<>();
        ArrayList<AnchorPane> anchorPanes = new ArrayList<>();
        int count = 0;
        for (AnchorPane anchorPane : list) {
            if(count < 3) {
                anchorPanes.add(anchorPane);
                count++;
            }else {
                HBox hBox = new HorizontalItemsPane().addItems(anchorPanes);
                hBoxes.add(hBox);
                anchorPanes.removeAll(anchorPanes);
                anchorPanes.add(anchorPane);
                count = 1;
            }
        }
        if(!anchorPanes.isEmpty()){
            HBox hBox = new HorizontalItemsPane().addItems(anchorPanes);
            hBoxes.add(hBox);
            anchorPanes.removeAll(anchorPanes);
        }

        ScrollPane scrollPane = new VerticalItemsPane().addItems(hBoxes);
        itemSubPane.getChildren().add(scrollPane);

        Platform.runLater(() -> {
            Node viewport = scrollPane.lookup(".viewport");
            if (viewport != null) {
                viewport.setStyle("-fx-background-color: white;"); // or transparent, etc.
            } else {
                System.out.println("Viewport is still null.");
            }
        });

    }

    public DashboardSecondForm getDashboardSecondForm() {
        return dashboardSecondForm;
    }

    public void setDashboardSecondForm(DashboardSecondForm dashboardSecondForm) {
        this.dashboardSecondForm = dashboardSecondForm;
    }

    private void addActionSubPane(ItemAnchorPane itemAnchorPane,int productId) {
        itemAnchorPane.getAddProductButton().setOnAction(e -> {
            if ( dashboardSecondForm != null) {
                ObservableList<Node> children = dashboardSecondForm.anchorDashboardSecond.getChildren();


                try {
                    int orderId = orderService.serachOrder();
                    if ( orderId > 0)  {
                        Optional<CartDto> haveProduct = cartService.serachByProductId(productId, orderId);
                        if (haveProduct.isPresent()) {
                            CartDto cartDto1 = haveProduct.get();
                            cartDto1.setQuantity(cartDto1.getQuantity() + 1);
                            boolean upadte = cartService.upadte(cartDto1);
                            if (!upadte) {
                                new Alert(Alert.AlertType.ERROR, "Not Added").show();
                            }
                        }else {
                            CartDto cartDto = collectData(productId, orderId);
                            boolean save = cartService.save(cartDto);
                            if (!save) {
                                new Alert(Alert.AlertType.ERROR, "Not Added").show();
                            }
                        }
                    }else {
                        Optional<Integer> last = orderService.getLast();
                        int temp = orderService.serachLast();
                        int orId = last.isPresent() ? last.get() : temp > 0 ? temp + 1 :46789;
                        CartDto cartDto = collectData(productId,orId);
                        boolean isSave = cartService.newSave(cartDto);
                        if(isSave) {
                            System.out.println("Added");
                        }else {
                            new Alert(Alert.AlertType.ERROR, "Invalid ID").show();
                        }

                    }

                    try {
                        children.clear();
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Dashboard/sub/subOrderPlaceForm.fxml"));
                        Node load = loader.load();

                        SubOrderPlaceFormController controller = loader.getController();
                        controller.setDashboardController(getDashboardController());
                        controller.setProductCart();

                        children.add(load);
                    } catch (IOException ex) {
                        new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                    }

                } catch (SQLException | ClassNotFoundException ex) {
                    new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
                }
            }
        });
    }

    public DashboardController getDashboardController() {
        return dashboardController;
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }

    private CartDto collectData(int productId,int orderId) {
        CartDto cartDto = new CartDto();
        cartDto.setId(0);
        cartDto.setOrderId(orderId);
        cartDto.setCustomerId(0);
        cartDto.setProductId(productId);
        cartDto.setQuantity(1);
        return cartDto;
    }

    public void searchOnKeyReleased(KeyEvent keyEvent) {
        if(txtSearchBar.getText().isEmpty()) {
            createAll();
        }else {
            try {
                List<ProductDto> all = productService.getWildCard(txtSearchBar.getText() + "%");
                if (!all.isEmpty()) {
                    ArrayList<AnchorPane> itemAnchorPanes = new ArrayList<>();
                    for (ProductDto product : all) {
                        ItemAnchorPane itemAnchorPane = new ItemAnchorPane(product.getImagePath(), product.getName(), product.getPrice(), "Beetroot,Potato,Bell Paper, Sandwich Masala", product.getPoints());
                        addActionSubPane(itemAnchorPane,product.getId());
                        itemAnchorPanes.add(itemAnchorPane.getAnchorPane());
                    }
                    createFullItemPane(itemAnchorPanes);
                }else {
                    new Alert(Alert.AlertType.ERROR, "There don't have any product please add").show();
                }

            } catch (SQLException | ClassNotFoundException e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            }
        }
    }
}
