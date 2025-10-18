package com.crissystems.taskqueuewithcompletionnotification.entity;

import java.util.LinkedList;
import java.util.Queue;

public class TaskQueueEntity {
    private Queue<String> tasks;

    public TaskQueueEntity() {
        this.tasks = new LinkedList<>();
    }

    public void addTask(String task) {
        tasks.offer(task);
    }

    public String completeTask() {
        return tasks.poll();
    }

    public int taskCount() {
        return tasks.size();
    }
}
