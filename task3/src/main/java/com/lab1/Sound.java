package com.lab1;


public class Sound {
    private final Event sourceEvent;
    private final int intensity;

    public Sound(Event sourceEvent, int intensity) {
        this.sourceEvent = sourceEvent;
        this.intensity = intensity;
    }

    public Event getSourceEvent() {
        return sourceEvent;
    }

    public int getIntensity() {
        return intensity;
    }
    
    public static Sound fromEvent(Event event, double density) {
        int base = event.getType().equals("kill") ? 80 : 30;
        int intensity = (int)(base * (1 + density));

        return new Sound(event, intensity);
    }
}
