package com.lab1;


public class Creature {
    private final String id;
    private final String type;
    private boolean isAlive;

    public Creature(String id, String type) {
        this.id = id;
        this.type = type;
        this.isAlive = true;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void kill() {
        this.isAlive = false;
    }
}