package lk.saranga.anchorPane;

import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;

import java.util.ArrayList;

public class HorizontalItemsPane {
    private HBox hBox= new HBox(35);

    public HBox addItems(ArrayList<AnchorPane> array) {
        for(AnchorPane item: array) {
            hBox.getChildren().add(item);
        }

        AnchorPane.setTopAnchor(hBox, 0.0);
        AnchorPane.setRightAnchor(hBox, 0.0);
        AnchorPane.setLeftAnchor(hBox, 0.0);

        return hBox;
    }
}
