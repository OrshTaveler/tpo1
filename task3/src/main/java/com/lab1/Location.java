package com.lab1;

import java.util.ArrayList;
import java.util.List;

public class Location {
    private String id;
    private boolean isDark;
    private Fog fog;
    private List<Shadow> shadows = new ArrayList<>();
    private List<Sound> sounds = new ArrayList<>();

    private boolean isDay(long timestampMillis) {
        int hour = java.time.Instant.ofEpochMilli(timestampMillis)
                .atZone(java.time.ZoneId.of("Europe/Moscow"))
                .getHour();

        return hour >= 6 && hour < 18;
    }

    public Location(String id, long time) {
        this.isDark = isDay(time);
        fog = new Fog(time, isDark);
    }

    public String getId() {
        return id;
    }

    public boolean isDark() {
        return isDark;
    }

    public Fog getFog() {
        return fog;
    }

    public void setFog(Fog fog) {
        this.fog = fog;
    }

    public List<Shadow> getShadows() {
        return shadows;
    }

    public List<Sound> getSounds() {
        return sounds;
    }

    public void addShadow(Shadow shadow) {
        shadows.add(shadow);
    }

    public void addSound(Sound sound) {
        sounds.add(sound);
    }

    public double chaosLevel() {
        return sounds.size() * fog.getDensity();
    }

    public void processEvent(Event event) {
        Sound sound = Sound.fromEvent(event, fog.getDensity());
        addSound(sound);
    }
}