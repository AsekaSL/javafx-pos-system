package lk.saranga.controller.setting.sub;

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
import lk.saranga.TM.EmployeeTM;
import lk.saranga.dto.custom.EmployeeDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.EmployeeService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class SettingSecondFormController {
    public AnchorPane subAnchorPane;
    public TableView<EmployeeTM> tblEmployee;
    public TableColumn<EmployeeTM, String> colNames;
    public TableColumn<EmployeeTM,String> colPosition;
    public TableColumn<EmployeeTM, AnchorPane> colAction;

    private final EmployeeService employeeService = ServiceFactory.getInstance().getService(ServiceTypes.EMPLOYEE_SERVICE);

    public void initialize() {
        setDataToTable();
    }

    public void btnAddEmployeeOnAction(ActionEvent actionEvent) {
        ObservableList<Node> children = subAnchorPane.getChildren();
        children.clear();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/setting/sub/settingThirdForm.fxml"));
            Node load = loader.load();
            SettingThirdFormController controller = loader.getController();
            controller.lblTitle.setText("< Add Employee");
            controller.btnSave.setText("Save Employee");
            controller.lblDescription.setVisible(false);
            controller.lblDescription2.setVisible(false);
            controller.lblPassword.setVisible(true);
            controller.lblConPassword.setVisible(true);
            controller.txtPassword.setVisible(true);
            controller.txtConPassword.setVisible(true);
            children.add(load);

        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void setDataToTable() {
        try {
            List<EmployeeDto> all = employeeService.getAll();
            if(!all.isEmpty()) {
                List<EmployeeTM> list = all.stream().map(this::convertDtoToTM).toList();
                ObservableList<EmployeeTM> employeeTMS = FXCollections.observableArrayList(list);
                tblEmployee.setItems(employeeTMS);
                tblEmployee.setFixedCellSize(50);

                colNames.setCellValueFactory(new PropertyValueFactory<>("name"));
                colPosition.setCellValueFactory(new PropertyValueFactory<>("position"));
                colAction.setCellValueFactory(new PropertyValueFactory<>("anchorPane"));
            }else {
                new Alert(Alert.AlertType.ERROR, "There no any data").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private EmployeeTM convertDtoToTM(EmployeeDto employeeDto) {
        EmployeeTM employeeTM = new EmployeeTM();
        employeeTM.setName(employeeDto.getfName());
        employeeTM.setPosition(employeeDto.getPosition());
        employeeTM.setAnchorPane(createAction(employeeDto.getId(), employeeDto.getImagePath()));
        return employeeTM;
    }

    private AnchorPane createAction(int id,String link) {
        AnchorPane anchorPane = new AnchorPane();

        //Add edit image to anchorpane
        ImageView imageView = new ImageView(new Image("/images/product/Edit.png"));
        imageView.setFitWidth(25);
        imageView.setFitHeight(25);
        imageView.setLayoutY(10);

        //Add edit label to anchorpane
        Label label = new Label("Edit");
        label.setTextFill(Color.GREEN);
        label.setStyle("-fx-font-family: 'Poppins'");
        label.setLayoutX(40);
        label.setLayoutY(15);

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
        deleteImage.setLayoutY(10);

        //Add delete label
        Label deleteLbl = new Label("Delete");
        deleteLbl.setTextFill(Color.ORANGE);
        deleteLbl.setStyle("-fx-font-family: 'Poppins'");
        deleteLbl.setLayoutX(40);
        deleteLbl.setLayoutY(15);

        AnchorPane deleteAnchorPane = new AnchorPane();
        deleteAnchorPane.getChildren().add(deleteImage);
        deleteAnchorPane.getChildren().add(deleteLbl);
        deleteAnchorPane.setPrefWidth(10);

        Button deleteButton = new Button();
        deleteButton.setGraphic(deleteAnchorPane);
        deleteButton.setOnAction(e-> deleteEmployee(id,link));

        String style = "-fx-background-color: white;" + "-fx-border-width: 0px;";
        editButton.setStyle(style);
        deleteButton.setStyle(style);
        deleteButton.setLayoutX(90);


        anchorPane.getChildren().add(editButton);
        anchorPane.getChildren().add(deleteButton);


        return anchorPane;
    }

    private void editTabNavigate(int id) {
        ObservableList<Node> children = subAnchorPane.getChildren();
        children.clear();


        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/setting/sub/settingThirdForm.fxml"));
            Node load = loader.load();
            SettingThirdFormController controller = loader.getController();
            controller.editSetData(id);
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }


    private void deleteEmployee(int id, String link) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Do you want delete employee ? ", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> buttonType = alert.showAndWait();
        String message = "User cancel the deletion";;
        if(buttonType.isPresent()) {
            if(buttonType.get().equals(ButtonType.YES) ) {
                try {
                    boolean isDelete = employeeService.delete(id);
                    if(isDelete) {
                        message = "Successfully delete the employee";
                        setDataToTable();
                    }else {
                         message = "Not deleted the employee";
                    }
                } catch (SQLException | ClassNotFoundException e) {
                    message = e.getMessage();
                }
            }
        }
        new Alert(message.toLowerCase().startsWith("successfully") ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR, message).show();
    }
}