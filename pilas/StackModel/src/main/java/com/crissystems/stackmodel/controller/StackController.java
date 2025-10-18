package com.crissystems.stackmodel.controller;

import com.crissystems.stackmodel.entity.StackModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class StackController {

    @FXML
    private TextArea stackDisplay; // Area to show stack content
    @FXML
    private Button pushButton;    // Button to push items
    @FXML
    private Button popButton;     // Button to pop items
    @FXML
    private Label stackLabel;     // Label to show the stack title

    private StackModel model;

    public StackController() {
        this.model = new StackModel();
    }

    // Action when "Push Item" button is clicked
    @FXML
    public void onPushButtonClick() {
        String item = "Item " + (model.getStackContents().split(",").length + 1);
        model.push(item);
        updateStackDisplay();
    }

    // Action when "Pop Item" button is clicked
    @FXML
    public void onPopButtonClick() {
        String item = model.pop();
        if (item != null) {
            updateStackDisplay();
        } else {
            stackDisplay.setText("Stack is empty!");
        }
    }

    // Update the stack display area with the current stack contents
    private void updateStackDisplay() {
        stackDisplay.setText(model.getStackContents());
    }
}