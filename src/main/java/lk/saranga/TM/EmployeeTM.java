package lk.saranga.TM;

import javafx.scene.layout.AnchorPane;

public class EmployeeTM {
    private String name;
    private String position;
    private AnchorPane anchorPane;

    public EmployeeTM() {
    }

    public EmployeeTM(String name, String position, AnchorPane anchorPane) {
        this.name = name;
        this.position = position;
        this.anchorPane = anchorPane;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public AnchorPane getAnchorPane() {
        return anchorPane;
    }

    public void setAnchorPane(AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
    }
}
