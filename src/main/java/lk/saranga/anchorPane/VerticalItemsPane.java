package lk.saranga.anchorPane;

import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class VerticalItemsPane {
    private VBox vBox = new VBox(10);

    public ScrollPane addItems(ArrayList<HBox> array) {
        for(HBox hBox: array) {
            vBox.getChildren().add(hBox);
        }

        ScrollPane scrollPane = new ScrollPane(vBox);
        scrollPane.setFitToWidth(true); // Makes scroll content match width
        scrollPane.setPrefHeight(300);  // Same height as mainPane
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        AnchorPane.setTopAnchor(scrollPane, 0.0);
        AnchorPane.setBottomAnchor(scrollPane, 0.0);
        AnchorPane.setLeftAnchor(scrollPane, 0.0);
        AnchorPane.setRightAnchor(scrollPane, 0.0);

        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // hide vertical scrollbar
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle("-fx-border-width: 0; -fx-background-insets: 0;");
        scrollPane.setStyle("-fx-background-color: white;");
        vBox.setStyle("-fx-background-color: white;");
        return scrollPane;
    }

}
