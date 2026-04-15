package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ClickCounter extends Application {
    private int count = 0;

    @Override
    public void start(Stage stage) {
        Label label = new Label("Clicks: 0");
        label.setFont(Font.font(24));

        Button btn = new Button("Click me!");
        btn.setOnAction(e -> {
            count++;
            label.setText("Clicks: " + count);
        });

        VBox root = new VBox(20, label, btn);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 30;");

        stage.setScene(new Scene(root, 300, 200));
        stage.setTitle("Click Counter");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}