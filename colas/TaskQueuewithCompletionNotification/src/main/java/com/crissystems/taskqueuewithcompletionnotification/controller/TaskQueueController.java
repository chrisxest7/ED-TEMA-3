package com.crissystems.taskqueuewithcompletionnotification.controller;

import com.crissystems.taskqueuewithcompletionnotification.entity.TaskQueueEntity;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TaskQueueController {
    private TaskQueueEntity taskQueueEntity = new TaskQueueEntity();

    @FXML
    private TextField taskField;
    @FXML
    private Label taskStatusLabel;
    @FXML
    private Button addTaskButton;
    @FXML
    private Button completeTaskButton;

    @FXML
    public void initialize() {
        addTaskButton.setOnAction(event -> addTask());
        completeTaskButton.setOnAction(event -> completeTask());
    }

    private void addTask() {
        String task = taskField.getText();
        taskQueueEntity.addTask(task);
        taskStatusLabel.setText("Task added. Total tasks: " + taskQueueEntity.taskCount());
    }

    private void completeTask() {
        String task = taskQueueEntity.completeTask();
        if (task != null) {
            taskStatusLabel.setText("Task \"" + task + "\" completed!");
        } else {
            taskStatusLabel.setText("No tasks left.");
        }
    }
}
