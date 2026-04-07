package com.lab1;

public class Fog {
    private final double density;
    private final boolean isDark;

    public Fog(long time, boolean isDark) {
        this.density = densityInTime(time);
        this.isDark = isDark;
    }

    public double getDensity() {
        return density;
    }

    public boolean isDark() {
        return isDark;
    }

    private double densityInTime(long time) {
        return Math.pow(0.5 + 0.5 * Math.cos(Math.PI * (177500000 - time)), 2) + 1;
    }
}