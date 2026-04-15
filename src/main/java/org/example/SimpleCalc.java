package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SimpleCalc extends Application {

    @Override
    public void start(Stage stage) {
        TextField num1 = new TextField();
        TextField num2 = new TextField();
        TextField result = new TextField();
        result.setEditable(false);

        Button calc = new Button("Calculate");
        Button clear = new Button("Clear");

        calc.setOnAction(e -> {
            try {
                double a = Double.parseDouble(num1.getText());
                double b = Double.parseDouble(num2.getText());
                result.setText(String.format("Sum: %.2f", a + b));
            } catch (Exception ex) {
                result.setText("Invalid input!");
            }
        });

        clear.setOnAction(e -> {
            num1.clear();
            num2.clear();
            result.clear();
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-padding: 20;");
        grid.setAlignment(Pos.CENTER);

        grid.add(new Label("Number 1"), 0, 0);
        grid.add(num1, 1, 0);
        grid.add(new Label("Number 2"), 0, 1);
        grid.add(num2, 1, 1);
        grid.add(calc, 0, 2);
        grid.add(clear, 1, 2);
        grid.add(result, 1, 3);

        stage.setScene(new Scene(grid, 300, 200));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}