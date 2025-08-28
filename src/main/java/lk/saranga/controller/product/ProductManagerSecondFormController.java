package lk.saranga.controller.product;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.IMPL.ProductServiceIMPL;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.util.Optional;

public class ProductManagerSecondFormController {

    public AnchorPane anchorPaneProduct;
    public TextField txtProductId;
    public TextField txtProductName;
    public TextField txtProductQuantity;
    public TextField txtProdctPrice;
    public TextField txtCategory;
    public TextField txtProductStatus;
    public ImageView productImg;
    public Label lblAddProduct;
    public Button btnSaveButton;

    private final ProductServiceIMPL productServiceIMPL = ServiceFactory.getInstance().getService(ServiceTypes.PRODUCT_SERVICE);

    public void initialize() {
        try {
            txtProductId.setText(String.valueOf(productServiceIMPL.getLastProduct() + 1));
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnBackOnAction(ActionEvent actionEvent) {
        ObservableList<Node> children = anchorPaneProduct.getChildren();

        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/product/ProductManageFirstForm.fxml"));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnSaveProductOnAction(ActionEvent actionEvent) {
        if(btnSaveButton.getText().toLowerCase().startsWith("update")) {
            ProductDto productDto = collectData();
            try {
                boolean upadte = productServiceIMPL.upadte(productDto);
                if (upadte) {
                    new Alert(Alert.AlertType.INFORMATION, "Successfully update product").show();
                }else {
                    new Alert(Alert.AlertType.ERROR, "Not updated").show();
                }
            } catch (SQLException | ClassNotFoundException e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            }
        }else {
            try {
                boolean isSave = productServiceIMPL.save(collectData());
                if(isSave) {
                    clearAllFeilds();
                    this.initialize();
                    new Alert(Alert.AlertType.INFORMATION, "Successfully added product").show();

                }else {
                    new Alert(Alert.AlertType.ERROR, "Not Saved!!").show();
                }
            } catch (SQLException | ClassNotFoundException e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            }
        }
    }

    public void imgViewOnMouseClicked(MouseEvent mouseEvent) {
        try {
            Image image = saveAndGetImage();
            if(image != null) {
                productImg.setImage(image);
            }else {
                new Alert(Alert.AlertType.ERROR, "No Selected Picture").show();
            }
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }


        productImg.setFitWidth(212);
        productImg.setFitHeight(193);
        productImg.setPreserveRatio(false);
        productImg.setSmooth(true);

        Rectangle clip = new Rectangle(212, 193);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        productImg.setClip(clip);
    }

    public void productQuantityKeyReleased(KeyEvent keyEvent) {
        txtProductStatus.setText( Integer.parseInt(txtProductQuantity.getText()) > 0 ? "In Stock" : "Not In Stock");
    }

    private ProductDto collectData() {
        ProductDto productDto = new ProductDto();
        productDto.setId(Integer.parseInt(txtProductId.getText()));
        productDto.setName(txtProductName.getText());
        productDto.setPrice(Double.parseDouble(txtProdctPrice.getText()));
        productDto.setQuantity(Integer.parseInt(txtProductQuantity.getText()));
        productDto.setCategory(txtCategory.getText());
        productDto.setPoints(0.0);
        productDto.setImagePath(productImg.getImage().getUrl());
        return productDto;
    }

    public void setEditProductsInfo(int id) {
        try {
            Optional<ProductDto> search = productServiceIMPL.search(id);
            if(search.isPresent()) {
                ProductDto productDto = search.get();
                txtProductId.setText(String.valueOf(productDto.getId()));
                txtProductName.setText(productDto.getName());
                txtCategory.setText(productDto.getCategory());
                txtProdctPrice.setText(String.valueOf(productDto.getPrice()));
                txtProductQuantity.setText(String.valueOf(productDto.getQuantity()));
                txtProductStatus.setText(productDto.getQuantity() > 0 ? "In Stock" : "Not in Stock");
                addImage(productDto.getImagePath());
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void clearAllFeilds() {
        txtProductId.clear();
        txtProductName.clear();
        txtProdctPrice.clear();
        txtProductQuantity.clear();
        txtCategory.clear();
        txtProductStatus.clear();
        Image image = new Image("/images/product/Add_image.png");
        productImg.setImage(image);
    }

    private Image saveAndGetImage() throws IOException {
        Window window = anchorPaneProduct.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Product image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        File selectedFile = fileChooser.showOpenDialog(window);
        if(selectedFile != null) {
            File filepath = new File(System.getProperty("user.dir") + "\\src\\main\\java\\lk\\saranga\\images\\products");

            if (!filepath.exists()) {
                filepath.mkdirs();
            }

            File file = new File(filepath, selectedFile.getName().replace(' ', '_'));

            Files.copy(selectedFile.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);


            return new Image(file.toURI().toString());
        }else {
            return null;
        }

    }

    private void addImage(String link) {
        productImg.setImage(new Image(link));
        productImg.setFitWidth(212);
        productImg.setFitHeight(193);
        productImg.setPreserveRatio(false);
        productImg.setSmooth(true);

        Rectangle clip = new Rectangle(212, 193);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        productImg.setClip(clip);
    }

}
