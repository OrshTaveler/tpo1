package com.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class LocationTest {
    @Test
    void testChaosLevel() {
        Location location = new Location("loc", System.currentTimeMillis());

        location.addSound(new Sound(null, 10));
        location.addSound(new Sound(null, 20));

        double chaos = location.chaosLevel();

        assertTrue(chaos > 0);
    }

    @Test
    void testSoundFromEvent() {
        Creature a = new Creature("a", "ghost");
        Creature b = new Creature("b", "ghost");
        Shadow shadow = new Shadow(2);

        Event event = new Event("kill", a, b, true, shadow);

        Sound sound = Sound.fromEvent(event, 0.5);

        assertNotNull(sound);
        assertTrue(sound.getIntensity() > 0);
    }

    @Test
    void event_creates_sound_and_enables_purchase() {
        Location location = new Location("loc", System.currentTimeMillis());

        Creature attacker = new Creature("a", "ghost");
        Creature victim = new Creature("b", "ghost");
        Shadow shadow = new Shadow(2);
        

        Event event = new Event("kill", attacker, victim, true, shadow);

        location.processEvent(event);

        Service service = new Service("s", "watch horror", 1.0, location);
        Human human = new Human("h", true, false);

        boolean result = service.purchase(human);

        assertEquals(1, location.getSounds().size());
        assertTrue(result);
    }

    @Test
    void kill_event_changes_creature_state() {
        Creature attacker = new Creature("a", "strong");
        Creature victim = new Creature("b", "weak");
        Shadow shadow = new Shadow(3);

        Event event = new Event("kill", attacker, victim, true, shadow);
        event.resolve();

        assertFalse(victim.isAlive());
    }

    @Test
    void multiple_events_increase_chaos_and_affect_price() {
        Location location = new Location("loc", System.currentTimeMillis());

        Creature a = new Creature("a", "ghost");
        Creature b = new Creature("b", "ghost");
        Shadow shadow = new Shadow(2);

        for (int i = 0; i < 5; i++) {
            Event event = new Event("kill", a, b, true, shadow);
            location.processEvent(event);
            b = new Creature("b" + i, "ghost");
        }

        double chaos = location.chaosLevel();

        Service cheap = new Service("s1", "cheap", 1.0, location);
        Service expensive = new Service("s2", "expensive", 100.0, location);

        Human human = new Human("h", true, false);

        assertTrue(chaos > 0);
        assertTrue(cheap.purchase(human));
        assertFalse(expensive.purchase(human));
    }

    @Test
    void no_events_no_value() {
        Location location = new Location("loc", System.currentTimeMillis());

        Service service = new Service("s", "watch", 1.0, location);
        Human human = new Human("h", true, false);

        assertFalse(service.purchase(human));
    }

    @Test
    void human_blocks_purchase_even_if_chaos_high() {
        Location location = new Location("loc", System.currentTimeMillis());

        Creature a = new Creature("a", "ghost");
        Creature b = new Creature("b", "ghost");
        Shadow shadow = new Shadow(2);

        location.processEvent(new Event("kill", a, b, true, shadow));

        Service service = new Service("s", "watch", 0.1, location);
        Human human = new Human("h", false, false);

        assertFalse(service.purchase(human));
    }

    @Test
    void no_events_no_purchase_even_with_density() {
        Location location = new Location("loc", 999999999);

        Service service = new Service("s", "watch", 1.0, location);
        Human human = new Human("h", true, false);

        assertEquals(0, location.getSounds().size());
        assertFalse(service.purchase(human));
    }

    @Test
    void jewish_human_cannot_purchase_even_with_high_chaos() {
        Location location = new Location("loc", 999999999);
    
        Creature a = new Creature("a", "ghost");
        Shadow shadow = new Shadow(2);
    
        for (int i = 0; i < 5; i++) {
            Creature b = new Creature("b" + i, "ghost");
            location.processEvent(new Event("kill", a, b, true, shadow));
        }
    
        Service service = new Service("s", "watch", 1.0, location);
    
        Human human = new Human("h", true,true);
        human.setWillingnessToPay(true);
    
        assertFalse(service.purchase(human));
    }
}
