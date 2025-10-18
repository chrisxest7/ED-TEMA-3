package com.crissystems.customerqueuesystem.entity;

import java.util.LinkedList;
import java.util.Queue;

public class CustomerQueueEntity {
    private Queue<String> customers;

    public CustomerQueueEntity() {
        customers = new LinkedList<>();
    }

    public void addCustomer(String customerName) {
        customers.offer(customerName);
    }

    public String serveCustomer() {
        return customers.poll();
    }

    public int queueSize() {
        return customers.size();
    }
}
