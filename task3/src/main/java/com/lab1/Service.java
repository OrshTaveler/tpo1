package com.lab1;

public class Service {
    private final String id;
    private final String description;
    private final double price;
    private final Location location;

    public Service(String id, String description, double price, Location location) {
        this.id = id;
        this.description = description;
        this.price = price;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public Location getLocation() {
        return location;
    }

    public boolean purchase(Human human) {
        double value = location.chaosLevel();
        return human.isWillingnessToPay() && value >= price;
    }
}
