package com.crissystems.stackmodel.entity;

import java.util.Stack;

public class StackModel {

    private Stack<String> stack;

    public StackModel() {
        this.stack = new Stack<>();
    }

    // Push an item onto the stack
    public void push(String item) {
        stack.push(item);
    }

    // Pop an item from the stack
    public String pop() {
        if (!stack.isEmpty()) {
            return stack.pop();
        }
        return null;
    }

    // Get the current stack contents as a string
    public String getStackContents() {
        return stack.toString();
    }
}