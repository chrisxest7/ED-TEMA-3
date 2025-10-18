package com.crissystems.randomcolorchangebutton.entity;

import java.util.Stack;

public class ColorStackModel {
    private Stack<String> stack;

    public ColorStackModel() {
        this.stack = new Stack<>();
    }

    public void push(String item) {
        stack.push(item);
    }

    public String pop() {
        if (!stack.isEmpty()) {
            return stack.pop();
        }
        return null;
    }

    public String getStackContents() {
        return stack.toString();
    }

    public String generateRandomColor() {
        String[] colors = {"#FF5733", "#33FF57", "#3357FF", "#F333FF", "#FF33A6"};
        int randomIndex = (int) (Math.random() * colors.length);
        return colors[randomIndex];
    }
}
