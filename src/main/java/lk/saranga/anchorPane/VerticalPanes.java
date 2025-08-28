package lk.saranga.anchorPane;

import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class VerticalPanes {
    private VBox vBox = new VBox(10);
    private ScrollPane scrollPane;

    public ScrollPane addItems(AnchorPane...array) {
        for (AnchorPane item: array) {
            vBox.getChildren().add(item);
        }
        scrollPane = new ScrollPane(vBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(378);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        AnchorPane.setTopAnchor(scrollPane,0.00);
        AnchorPane.setBottomAnchor(scrollPane,0.00);
        AnchorPane.setLeftAnchor(scrollPane,0.00);
        AnchorPane.setRightAnchor(scrollPane,0.00);

        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // hide vertical scrollbar
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle("-fx-background-color: transparent;");
        //scrollPane.lookup(".viewport").setStyle("-fx-background-color: white;");

        scrollPane.setStyle("-fx-border-width: 0; -fx-background-insets: 0;");
        scrollPane.setStyle("-fx-background-color: white;");
        vBox.setStyle("-fx-background-color: white;");
        return scrollPane;
    }

    public ScrollPane addItems(ArrayList<AnchorPane> array) {
        for (AnchorPane item: array) {
            vBox.getChildren().add(item);
        }
        scrollPane = new ScrollPane(vBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(378);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        AnchorPane.setTopAnchor(scrollPane,0.00);
        AnchorPane.setBottomAnchor(scrollPane,0.00);
        AnchorPane.setLeftAnchor(scrollPane,0.00);
        AnchorPane.setRightAnchor(scrollPane,0.00);

        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // hide vertical scrollbar
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle("-fx-background-color: transparent;");
        //scrollPane.lookup(".viewport").setStyle("-fx-background-color: white;");

        scrollPane.setStyle("-fx-border-width: 0; -fx-background-insets: 0;");
        scrollPane.setStyle("-fx-background-color: white;");
        vBox.setStyle("-fx-background-color: white;");
        return scrollPane;
    }
}
