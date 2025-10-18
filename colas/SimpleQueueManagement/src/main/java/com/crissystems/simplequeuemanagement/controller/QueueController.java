package com.crissystems.simplequeuemanagement.controller;

import com.crissystems.simplequeuemanagement.entity.QueueEntity;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class QueueController {
    private QueueEntity queueEntity = new QueueEntity();

    @FXML
    private TextField nameField;
    @FXML
    private Label queueStatusLabel;
    @FXML
    private Button enqueueButton;
    @FXML
    private Button dequeueButton;

    @FXML
    public void initialize() {
        enqueueButton.setOnAction(event -> enqueuePerson());
        dequeueButton.setOnAction(event -> dequeuePerson());
    }

    private void enqueuePerson() {
        String name = nameField.getText();
        queueEntity.enqueue(name);
        updateQueueStatus();
    }

    private void dequeuePerson() {
        String name = queueEntity.dequeue();
        if (name != null) {
            queueStatusLabel.setText(name + " has been removed from the queue.");
        } else {
            queueStatusLabel.setText("Queue is empty.");
        }
        updateQueueStatus();
    }

    private void updateQueueStatus() {
        queueStatusLabel.setText("Queue size: " + queueEntity.size());
    }
}
