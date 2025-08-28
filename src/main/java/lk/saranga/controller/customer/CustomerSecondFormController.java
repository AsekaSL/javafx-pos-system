package lk.saranga.controller.customer;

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
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import lk.saranga.dto.custom.CustomerDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.IMPL.CustomerServiceIMPL;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.util.Optional;

public class CustomerSecondFormController {
    public AnchorPane mainAnchorPane;
    public TextField txtCustomerID;
    public TextField txtCustomerName;
    public TextField txtCustomerGender;
    public TextField txtCustomerPhoneNumber;
    public TextField txtCustomerEmail;
    public TextField txtCustomerAddress;
    public ImageView imgViewCustomer;

    private final CustomerServiceIMPL customerService = ServiceFactory.getInstance().getService(ServiceTypes.CUSTOMER_SERVICE);
    public Label cusName;
    public Button btnSaveCustomer;

    public void initialize() {
        setNextTxtId();
    }

    public void btnBackOnAcrion(ActionEvent actionEvent) {
        ObservableList<Node> children = mainAnchorPane.getChildren();
        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/customer/CustomerFirstForm.fxml"));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void btnSaveCustomerOnAction(ActionEvent actionEvent) {
        CustomerDto customerDto = collectData();
        String message;
        try {
            if(btnSaveCustomer.getText().toLowerCase().startsWith("save")) {
                boolean isSave = customerService.save(customerDto);
                if (isSave) {
                    message = "Successfully save customer ";
                    clearFeilds();
                    setNextTxtId();
                }else {
                    message = "Not save customer";
                }
            }else {
                boolean upadte = customerService.upadte(customerDto);
                if(upadte) {
                    message = "Successfully update customer";
                }else {
                    message = "Not update customer";
                }
            }

        } catch (SQLException | ClassNotFoundException e) {
            message = e.getMessage();
        }

        new Alert(message.toLowerCase().startsWith("successfully") ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR, message).show();
    }

    public void imgViewCustomerOnMouseClicked(MouseEvent mouseEvent) {
        try {
            Image image = saveAndGetImage();
            if (image != null) {
                imgViewCustomer.setImage(image);

            }else {
                new Alert(Alert.AlertType.ERROR, "No Any Selected Picture").show();
            }

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

        imgViewCustomer.setFitWidth(212);
        imgViewCustomer.setFitHeight(193);
        imgViewCustomer.setPreserveRatio(false);
        imgViewCustomer.setSmooth(true);

        Rectangle clip = new Rectangle(212, 193);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        imgViewCustomer.setClip(clip);
    }

    private Image saveAndGetImage() throws IOException{
        Window window = mainAnchorPane.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Product image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        File selectedFile = fileChooser.showOpenDialog(window);
        if (selectedFile != null) {
            File filepath = new File(System.getProperty("user.dir") + "\\src\\main\\java\\lk\\saranga\\images\\customers");

            if (!filepath.exists()) {
                filepath.mkdirs();
            }

            File file = new File(filepath, selectedFile.getName().replace(' ', '_'));


            Files.copy(selectedFile.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);

            return new Image(file.toURI().toString());
        }
        return null;
    }

    private CustomerDto collectData() {
        CustomerDto customerDto = new CustomerDto();
        customerDto.setId(Integer.parseInt(txtCustomerID.getText()));
        customerDto.setName(txtCustomerName.getText());
        customerDto.setGender(txtCustomerGender.getText().toLowerCase().equals("male") ? "M" : "F");
        customerDto.setPhoneNumber(txtCustomerPhoneNumber.getText());
        customerDto.setEmail(txtCustomerEmail.getText());
        customerDto.setAddress(txtCustomerAddress.getText());
        customerDto.setImagePath(imgViewCustomer.getImage().getUrl());

        return customerDto;
    }

    private void clearFeilds() {
        imgViewCustomer.setImage(new Image("/images/product/Add_image.png"));
        txtCustomerID.clear();
        txtCustomerName.clear();
        txtCustomerGender.clear();
        txtCustomerEmail.clear();
        txtCustomerPhoneNumber.clear();
        txtCustomerAddress.clear();

    }

    private void setNextTxtId() {
        try {
            Optional<CustomerDto> lastCustomer = customerService.getLastCustomer();
            if(lastCustomer.isPresent()) txtCustomerID.setText(String.valueOf(lastCustomer.get().getId() + 1));
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void setTextFeildToEdit(int id) {
        try {
            Optional<CustomerDto> isSearch = customerService.search(id);
            if (isSearch.isPresent()) {
                CustomerDto customerDto = isSearch.get();
                txtCustomerID.setText(String.valueOf(customerDto.getId()));
                txtCustomerName.setText(customerDto.getName());
                txtCustomerGender.setText(customerDto.getGender().toLowerCase().equals("m") ? "Male" : "Female");
                txtCustomerAddress.setText(customerDto.getAddress());
                txtCustomerEmail.setText(customerDto.getEmail());
                txtCustomerPhoneNumber.setText(customerDto.getPhoneNumber());
                addImage(customerDto.getImagePath());
            }else {
                new Alert(Alert.AlertType.ERROR, "There no any customer").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void addImage(String link) {
        imgViewCustomer.setImage(new Image(link));
        imgViewCustomer.setFitWidth(212);
        imgViewCustomer.setFitHeight(193);
        imgViewCustomer.setPreserveRatio(false);
        imgViewCustomer.setSmooth(true);

        Rectangle clip = new Rectangle(212, 193);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        imgViewCustomer.setClip(clip);
    }
}
