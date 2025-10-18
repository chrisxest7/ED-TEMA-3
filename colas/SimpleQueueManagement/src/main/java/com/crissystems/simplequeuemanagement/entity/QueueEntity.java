package com.crissystems.simplequeuemanagement.entity;

import java.util.LinkedList;
import java.util.Queue;

public class QueueEntity {
    private Queue<String> queue;

    public QueueEntity() {
        this.queue = new LinkedList<>();
    }

    public void enqueue(String name) {
        queue.offer(name);
    }

    public String dequeue() {
        return queue.poll();
    }

    public String peek() {
        return queue.peek();
    }

    public int size() {
        return queue.size();
    }
}
