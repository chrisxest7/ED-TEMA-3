package com.crissystems.randomcolorchangebutton.controller;

import com.crissystems.randomcolorchangebutton.entity.ColorStackModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;

public class ColorStackController {

    @FXML
    private TextArea stackDisplay;
    @FXML
    private Button pushButton;
    @FXML
    private Button popButton;
    @FXML
    private Label stackLabel;
    @FXML
    private VBox layout;

    private ColorStackModel model;

    public ColorStackController() {
        this.model = new ColorStackModel();
    }

    @FXML
    public void onPushButtonClick() {
        String item = "Item " + (model.getStackContents().split(",").length + 1);
        model.push(item);
        updateStackDisplay();
        changeBackgroundColor();
    }

    @FXML
    public void onPopButtonClick() {
        String item = model.pop();
        if (item != null) {
            updateStackDisplay();
        } else {
            stackDisplay.setText("The stack is empty!");
        }
        changeBackgroundColor();
    }

    private void updateStackDisplay() {
        stackDisplay.setText(model.getStackContents());
    }

    private void changeBackgroundColor() {
        String color = model.generateRandomColor();
        layout.setStyle("-fx-background-color: " + color + ";");
    }
}
