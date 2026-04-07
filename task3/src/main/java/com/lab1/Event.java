package com.lab1;

public class Event {
    private final String type;
    private final Creature attacker;
    private final Creature victim;
    private final boolean isSpectral;
    private final Shadow shadow;

    public Event(String type, Creature attacker, Creature victim, boolean isSpectral, Shadow shadow) {
        if (!victim.isAlive()) {
            throw new IllegalStateException("Victim is already dead");
        }

        this.type = type;
        this.attacker = attacker;
        this.victim = victim;
        this.isSpectral = isSpectral;
        this.shadow = shadow;

        if ("kill".equals(type)) {
            victim.kill();
        }
    }

    public String getType() {
        return type;
    }

    public Creature getAttacker() {
        return attacker;
    }

    public Creature getVictim() {
        return victim;
    }

    public boolean isSpectral() {
        return isSpectral;
    }

    public boolean resolve() {
        int attackerPower = Math.abs(attacker.getType().hashCode() % 100) + 1;
        int victimPower = Math.abs(victim.getType().hashCode() % 100) + 1;

        if (shadow.isMoving()){
            victimPower = (int) Math.ceil(victimPower*(1.5) + shadow.getSize());
        }

        double probability = (double) attackerPower / (attackerPower + victimPower);

        boolean success = Math.random() < probability;

        if ("kill".equals(type) && success) {
            victim.kill();
        }

        return success;
    }
}