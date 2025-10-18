package com.crissystems.customerqueuesystem.controller;

import com.crissystems.customerqueuesystem.entity.CustomerQueueEntity;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CustomerQueueController {

    private CustomerQueueEntity customerQueueEntity = new CustomerQueueEntity();

    @FXML
    private TextField customerField;
    @FXML
    private Label statusLabel;
    @FXML
    private Button addButton;
    @FXML
    private Button serveButton;

    @FXML
    public void initialize() {
        addButton.setOnAction(event -> addCustomer());
        serveButton.setOnAction(event -> serveCustomer());
    }

    private void addCustomer() {
        String customerName = customerField.getText();
        customerQueueEntity.addCustomer(customerName);
        updateQueueStatus();
    }

    private void serveCustomer() {
        String servedCustomer = customerQueueEntity.serveCustomer();
        if (servedCustomer != null) {
            statusLabel.setText("Serving customer: " + servedCustomer);
        } else {
            statusLabel.setText("No customers in the queue.");
        }
        updateQueueStatus();
    }

    private void updateQueueStatus() {
        statusLabel.setText("Queue size: " + customerQueueEntity.queueSize());
    }
}
