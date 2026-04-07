package com.lab1;

public class Human {
    private final String id;
    private boolean willingnessToPay;
    private boolean jewish;

    public Human(String id, boolean willingnessToPay, boolean jewish) {
        this.id = id;
        this.willingnessToPay = willingnessToPay;
        this.jewish = jewish;
    }

    public String getId() {
        return id;
    }

    public boolean isWillingnessToPay() {
        return willingnessToPay;
    }

    public boolean isJewish(){
        return jewish;
    }

    public void setWillingnessToPay(boolean willingnessToPay) {
        if (this.jewish) willingnessToPay = false;
        this.willingnessToPay = willingnessToPay;
    }
}