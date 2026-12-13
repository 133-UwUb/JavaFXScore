/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.mycompany.javafxbmi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class NewFXMain extends Application {

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label lblTitle = new Label("成績等第計算器");
        lblTitle.getStyleClass().add("title-label");
        grid.add(lblTitle, 0, 0, 2, 1);

        Label lblChinese = new Label("國文分數：");
        TextField txtChinese = new TextField();
        txtChinese.setPromptText("請輸入國文分數");
        grid.add(lblChinese, 0, 1);
        grid.add(txtChinese, 1, 1);

        Label lblEnglish = new Label("英文分數：");
        TextField txtEnglish = new TextField();
        txtEnglish.setPromptText("請輸入英文分數");
        grid.add(lblEnglish, 0, 2);
        grid.add(txtEnglish, 1, 2);

        Label lblMath = new Label("數學分數：");
        TextField txtMath = new TextField();
        txtMath.setPromptText("請輸入數學分數");
        grid.add(lblMath, 0, 3);
        grid.add(txtMath, 1, 3);

        Button btnCalc = new Button("計算");
        grid.add(btnCalc, 1, 4);

        Label lblResult = new Label("");
        lblResult.getStyleClass().add("result-label");
        grid.add(lblResult, 0, 5, 2, 1);

        Score score = new Score();

        btnCalc.setOnAction(e -> {
            try {
                int c = Integer.parseInt(txtChinese.getText().trim());
                int eng = Integer.parseInt(txtEnglish.getText().trim());
                int m = Integer.parseInt(txtMath.getText().trim());

                if (c < 0 || c > 100 || eng < 0 || eng > 100 || m < 0 || m > 100) {
                    lblResult.setText("分數請輸入 0～100 之間的整數！");
                    return;
                }

                score.setScores(c, eng, m);
                double avg = score.getAverage();
                String grade = score.getGrade();

                lblResult.setText(String.format("平均 %.1f，等第 %s", avg, grade));
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入整數數字！");
            }
        });

        Scene scene = new Scene(grid, 380, 320);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("成績等第計算器");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
