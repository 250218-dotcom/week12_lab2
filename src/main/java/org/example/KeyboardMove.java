package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class KeyboardMove extends Application {

    @Override
    public void start(Stage stage) {
        Pane root = new Pane();
        root.setPrefSize(500, 400);

        Rectangle rect = new Rectangle(60, 40, Color.BLUE);
        rect.setX(220);
        rect.setY(180);

        TextField position = new TextField();
        position.setEditable(false);
        position.setLayoutY(370);

        root.getChildren().addAll(rect, position);

        Scene scene = new Scene(root);

        scene.setOnKeyPressed(e -> {
            double x = rect.getX();
            double y = rect.getY();

            switch (e.getCode()) {
                case UP -> y -= 10;
                case DOWN -> y += 10;
                case LEFT -> x -= 10;
                case RIGHT -> x += 10;
            }

            // clamp
            x = Math.max(0, Math.min(x, 500 - 60));
            y = Math.max(0, Math.min(y, 400 - 40));

            rect.setX(x);
            rect.setY(y);

            position.setText("X: " + x + " Y: " + y);
        });

        stage.setScene(scene);
        stage.show();

        root.requestFocus(); // important
    }

    public static void main(String[] args) {
        launch();
    }
}