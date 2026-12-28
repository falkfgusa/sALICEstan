package com.edgerunners.sandevistan.client;

import com.edgerunners.sandevistan.core.SandevistanCapability;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class SandevistanClientState {

    public static volatile boolean active;
    public static volatile boolean overheating;
    public static volatile int heat;
    public static volatile int overheatTicks;
    public static volatile int maxHeat = SandevistanCapability.MAX_HEAT;

    public static final Map<UUID, Boolean> ACTIVE_STATES = new ConcurrentHashMap<>();

    private SandevistanClientState() {
    }

    public static void tick() {
        if (active && !overheating) {
            heat = Math.min(maxHeat, heat + 1);
        } else if (overheating) {
            overheatTicks = Math.max(0, overheatTicks - 1);
        } else {
            heat = Math.max(0, heat - SandevistanCapability.COOLING_RATE);
        }
    }

    public static boolean isPlayerActive(UUID uuid) {
        return Boolean.TRUE.equals(ACTIVE_STATES.get(uuid));
    }

    public static void clear() {
        active = false;
        overheating = false;
        heat = 0;
        overheatTicks = 0;
        ACTIVE_STATES.clear();
    }
}
