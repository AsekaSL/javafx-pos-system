package lk.saranga.controller.setting.sub;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import lk.saranga.dto.custom.EmployeeDto;
import lk.saranga.services.ServiceFactory;
import lk.saranga.services.ServiceTypes;
import lk.saranga.services.custom.EmployeeService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class SettingThirdFormController {

    public AnchorPane mainAnchorPane;
    public Label lblTitle;
    public Button btnSave;
    public Label lblDescription2;
    public Label lblDescription;
    public TextField txtFName;
    public TextField txtLName;
    public TextField txtEmail;
    public TextField txtPhoneNumber;
    public TextField txtDob;
    public TextField txtPosition;
    public Label lblPassword;
    public PasswordField txtPassword;
    public Label lblConPassword;
    public PasswordField txtConPassword;

    private final EmployeeService employeeService = ServiceFactory.getInstance().getService(ServiceTypes.EMPLOYEE_SERVICE);

    public void btnSaveOnAction(ActionEvent actionEvent) {
        String message;
        if ( btnSave.getText().equals("Save Employee") ) {
            if ( checkPassword()) {
                try {
                    boolean save = employeeService.save(collectData());
                    if (save) {
                        message = "Successfully save the employee";
                    }else {
                        message = "Not saved the employee";
                    }
                } catch (SQLException | ClassNotFoundException e) {
                    message = e.getMessage();
                }
            }else {
                message = "Incorrect Password";
            }
            new Alert(message.toLowerCase().startsWith("successfully") ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR, message).showAndWait();
            if (!message.toLowerCase().startsWith("incorrect")) navigate();
        }else {
            try {
                boolean upadte = employeeService.upadte(collectData());
                if ( upadte) {
                    new Alert(Alert.AlertType.INFORMATION, "Successfully updated employee").showAndWait();
                }else {
                    new Alert(Alert.AlertType.ERROR, "Not updated employee").showAndWait();
                }
            } catch (SQLException | ClassNotFoundException e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
            }
            navigate();
        }
    }

    private EmployeeDto collectData() {
        EmployeeDto employeeDto = new EmployeeDto(txtPassword.isVisible() ? 0 : Integer.parseInt(txtPassword.getText()), txtFName.getText(), txtLName.getText(), txtPassword.isVisible() ? txtPassword.getText() : " ", txtDob.getText(), txtEmail.getText(), txtPhoneNumber.getText(), txtPosition.getText(),"");
        return employeeDto;
    }

    private boolean checkPassword() {
        return txtPassword.getText().equals(txtConPassword.getText());
    }

    private void navigate() {
        ObservableList<Node> children = mainAnchorPane.getChildren();
        children.clear();

        try {
            Node load = FXMLLoader.load(getClass().getResource("/view/setting/sub/settingSecondForm.fxml"));
            children.add(load);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    public void editSetData(int id) {
        try {
            Optional<EmployeeDto> search = employeeService.search(id);
            if (search.isPresent()) {
                EmployeeDto employeeDto = search.get();
                txtPassword.setText(String.valueOf(id));
                txtFName.setText(employeeDto.getfName());
                txtLName.setText(employeeDto.getlName());
                txtDob.setText(employeeDto.getDob());
                txtPhoneNumber.setText(employeeDto.getPhoneNumber());
                txtEmail.setText(employeeDto.getEmail());
                txtPosition.setText(employeeDto.getPosition());
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR,e.getMessage()).show();
        }
    }
}
