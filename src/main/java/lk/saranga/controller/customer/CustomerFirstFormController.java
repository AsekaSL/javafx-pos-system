package lk.saranga.controller.customer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import lk.saranga.TM.CustomerTM;
import lk.saranga.dto.custom.CustomerDetailsDto;
import lk.saranga.dto.custom.CustomerDto;
import lk.saranga.repo.custom.CustomerReposertory;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.CustomerService;
import lk.saranga.services.custom.IMPL.CustomerServiceIMPL;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CustomerFirstFormController {
    public AnchorPane anchorPaneCustomer;
    public TableView<CustomerTM> tblCustomer;
    public TableColumn<CustomerTM, AnchorPane> colCusName;
    public TableColumn<CustomerTM, Integer> colCusOrder;
    public TableColumn<CustomerTM, Double> colCusSpent;
    public TableColumn<CustomerTM, String> colCusGender;
    public TableColumn<CustomerTM, AnchorPane> colCusOnAction;
    public TableColumn<CustomerTM, String> colCusPhoneNumber;

    private CustomerService customerService = ServiceFactory.getInstance().getService(ServiceTypes.CUSTOMER_SERVICE);

    public void initialize() {
        setTableCustomers();
    }

    public void btnAddCustomerOnAction(ActionEvent actionEvent) {
        ObservableList<Node> children = anchorPaneCustomer.getChildren();
        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/customer/CustomerSecondForm.fxml"));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void setTableCustomers() {
        try {
            List<CustomerDetailsDto> customerDetails = customerService.getCustomerDetails();
            if(!customerDetails.isEmpty()) {
                List<CustomerTM> list = customerDetails.stream().map(this::convertDtoToTm).toList();
                ObservableList<CustomerTM> customerTMS = FXCollections.observableArrayList(list);
                tblCustomer.setItems(customerTMS);
                tblCustomer.setFixedCellSize(70);

                colCusName.setCellValueFactory(new PropertyValueFactory<>("imageView"));
                colCusOrder.setCellValueFactory(new PropertyValueFactory<>("order"));
                colCusSpent.setCellValueFactory(new PropertyValueFactory<>("spent"));
                colCusGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
                colCusPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
                colCusOnAction.setCellValueFactory(new PropertyValueFactory<>("onActionPane"));
            }else {
                new Alert(Alert.AlertType.ERROR,  "There no any data").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }

    private CustomerTM convertDtoToTm(CustomerDetailsDto customerDetails) {
        CustomerTM customerTM = new CustomerTM();
        customerTM.setImageView(createImageView(customerDetails.getImagePath(), customerDetails.getName()));
        customerTM.setOrder(customerDetails.getOrders());
        customerTM.setSpent(customerDetails.getSpend());
        customerTM.setGender(customerDetails.getGender().toLowerCase().equals("m") ? "Male" : "Female");
        customerTM.setPhoneNumber(customerDetails.getPhoneNumber());
        customerTM.setOnActionPane(createAction(customerDetails.getId(), customerDetails.getImagePath()));
        return customerTM;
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

    private void editTabNavigate(int id){
        ObservableList<Node> children = anchorPaneCustomer.getChildren();
        children.clear();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/customer/CustomerSecondForm.fxml"));
            Node load = loader.load();
            CustomerSecondFormController controller = loader.getController();
            controller.cusName.setText("Edit Customer");
            controller.setTextFeildToEdit(id);
            controller.btnSaveCustomer.setText("Update Customer");
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void deleteItem(int id,String link) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Do you want to delete customer ? ", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();
        String message = "User canceled the deletion";
        if(buttonType.isPresent()) {
            if ( buttonType.get().equals(ButtonType.YES)) {
                try {
                    boolean delete = customerService.delete(id);
                    if(delete) {
                        message = "Successfully delete customer";
                        setTableCustomers();
                    }else {
                        message = "Not delete customer";
                    }
                } catch (SQLException | ClassNotFoundException e) {
                    message = e.getMessage();
                }
            }
        }
        new Alert(message.toLowerCase().startsWith("successfully") ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR, message).show();
    }

}
