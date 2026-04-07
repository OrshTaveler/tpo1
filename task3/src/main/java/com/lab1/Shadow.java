package com.lab1;

public class Shadow {
    private final int size;
    private boolean isMoving;

    public Shadow(int size) {
        this.size = size;
        this.isMoving = true;
    }

    public int getSize() {
        return size;
    }

    public boolean isMoving() {
        return isMoving;
    }

    public void stop() {
        this.isMoving = false;
    }

    public void move() {
        this.isMoving = true;
    }
}