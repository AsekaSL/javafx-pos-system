package lk.saranga.controller.product;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import lk.saranga.TM.ProductTM;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.IMPL.ProductServiceIMPL;
import lk.saranga.services.custom.ProductService;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductManagerFirstFormController {
    public AnchorPane anchorPaneProduct;
    public TableView<ProductTM> tblProducts;
    public TableColumn<ProductTM,AnchorPane> colProductImage;
    public TableColumn<ProductTM, Label> colStatus;
    public TableColumn<ProductTM,Integer> colProductId;
    public TableColumn<ProductTM, Integer> colQuantity;
    public TableColumn<ProductTM, String> colPrice;
    public TableColumn<ProductTM, AnchorPane> colOnAction;

    private final ProductService productServiceIMPL = ServiceFactory.getInstance().getService(ServiceTypes.PRODUCT_SERVICE);

    public void initialize() {
        addDataToTable();
        tblProducts.setFixedCellSize(80);
    }

    public void btnAddProduct(ActionEvent actionEvent) {
        ObservableList<Node> children = anchorPaneProduct.getChildren();

        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/product/ProductManageSecondForm.fxml"));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    private void addDataToTable() {
        try {
            List<ProductDto> all = productServiceIMPL.getAll();
            List<ProductTM> list = all.stream().map(this::convertDtoToTm).toList();
            ObservableList<ProductTM> productTMS = FXCollections.observableArrayList(list);
            tblProducts.setItems(productTMS);

            colProductImage.setCellValueFactory(new PropertyValueFactory<>("product"));
            colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
            colProductId.setCellValueFactory(new PropertyValueFactory<>("id"));
            colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
            colOnAction.setCellValueFactory(new PropertyValueFactory<>("anchorPane"));

        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private ProductTM convertDtoToTm(ProductDto productDto) {
        ProductTM productTM = new ProductTM();
        productTM.setProduct(createImageView(productDto.getImagePath(), productDto.getName()));
        productTM.setStatus(createLabel(productDto.getQuantity()));
        productTM.setId(productDto.getId());
        productTM.setQuantity(productDto.getQuantity());
        String format = String.format("Rs. %,.2f", productDto.getPrice());
        productTM.setPrice(format);
        productTM.setAnchorPane(createAction(productDto.getId(),productDto.getImagePath()));
        return productTM;
    }

    private AnchorPane createImageView(String link,String name) {
        ImageView imageView = new ImageView(new Image(link));
        imageView.setFitWidth(55);
        imageView.setFitHeight(44);
        imageView.setLayoutX(10);
        imageView.setLayoutY(10);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        Rectangle clip = new Rectangle(55, 44);
        clip.setArcWidth(10);
        clip.setArcHeight(10);
        imageView.setClip(clip);
        AnchorPane anchorPane = new AnchorPane();
        anchorPane.getChildren().add(imageView);
        Label label = new Label(name);
        label.setLayoutX(70);
        label.setLayoutY(25);
        label.setStyle("-fx-font-family: poppins; -fx-font-family: 'Poppins';-fx-font-weight: bold;");
        anchorPane.getChildren().add(label);
        return anchorPane;
    }

    private Label createLabel(int quantity) {
        Label label = new Label(quantity > 0 ? "In stock" : "Not in stock");
        label.setTextFill(quantity > 0 ? Color.GREEN : Color.RED);
        return label;
    }

    private AnchorPane createAction(int id,String link) {
        AnchorPane anchorPane = new AnchorPane();

        //Add edit image to anchorpane
        ImageView imageView = new ImageView(new Image("/images/product/Edit.png"));
        imageView.setFitWidth(25);
        imageView.setFitHeight(25);
        imageView.setLayoutY(20);

        //Add edit label to anchorpane
        Label label = new Label("Edit");
        label.setTextFill(Color.GREEN);
        label.setStyle("-fx-font-family: 'Poppins'");
        label.setLayoutX(40);
        label.setLayoutY(25);

        AnchorPane editAnchorPane = new AnchorPane();
        editAnchorPane.getChildren().add(imageView);
        editAnchorPane.getChildren().add(label);

        Button editButton = new Button();
        editButton.setGraphic(editAnchorPane);
        editButton.setOnAction(e -> editTabNavigate(id));

        //Add delete image
        ImageView deleteImage = new ImageView(new Image("/images/product/bin_icon.png"));
        deleteImage.setFitWidth(25);
        deleteImage.setFitHeight(25);
        deleteImage.setLayoutY(20);

        //Add delete label
        Label deleteLbl = new Label("Delete");
        deleteLbl.setTextFill(Color.ORANGE);
        deleteLbl.setStyle("-fx-font-family: 'Poppins'");
        deleteLbl.setLayoutX(40);
        deleteLbl.setLayoutY(25);

        AnchorPane deleteAnchorPane = new AnchorPane();
        deleteAnchorPane.getChildren().add(deleteImage);
        deleteAnchorPane.getChildren().add(deleteLbl);
        deleteAnchorPane.setPrefWidth(10);

        Button deleteButton = new Button();
        deleteButton.setGraphic(deleteAnchorPane);
        deleteButton.setOnAction(e-> deleteItem(id,link));

        String style = "-fx-background-color: white;" + "-fx-border-width: 0px;";
        editButton.setStyle(style);
        deleteButton.setStyle(style);
        deleteButton.setLayoutX(90);


        anchorPane.getChildren().add(editButton);
        anchorPane.getChildren().add(deleteButton);


        return anchorPane;
    }

    private void editTabNavigate(int id) {
        ObservableList<Node> children = anchorPaneProduct.getChildren();

        children.clear();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/product/ProductManageSecondForm.fxml"));
            Parent load = loader.load();
             ProductManagerSecondFormController controller = loader.getController();
             controller.lblAddProduct.setText("Edit Product");
             controller.btnSaveButton.setText("Update Product");

             controller.setEditProductsInfo(id);
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void deleteItem(int id,String link) {
        String message = "User cancel the deletion";
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION,"Are sure to delete product?" ,ButtonType.YES , ButtonType.NO);
            Optional<ButtonType> button = alert.showAndWait();
            if(button.isPresent()) if (button.get().equals(ButtonType.YES)) if(productServiceIMPL.delete(id)) {
                message = "Successfully delete product";
                deleteImage(link);
            };

        } catch (SQLException | ClassNotFoundException e) {
            message = e.getMessage();
        }finally {
            addDataToTable();
            new Alert( (message.toLowerCase().startsWith("successfully")) ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR, message ).show();
        }
    }

    private void deleteImage(String link) {
        link = link.replace("%20", " ");
        link = link.replace("file:/", "");
        File imageFile = new File(link);
        if(imageFile.delete()) {
            System.out.println("Deleted");
        }
    }

}
