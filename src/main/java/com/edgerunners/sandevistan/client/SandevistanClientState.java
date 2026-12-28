package com.edgerunners.sandevistan.client;

import com.edgerunners.sandevistan.core.SandevistanCapability;

public final class SandevistanClientState {

    private SandevistanClientState() {
    }

    public static volatile boolean active;
    public static volatile boolean overheating;
    public static volatile int heat;
    public static volatile int maxHeat = SandevistanCapability.MAX_HEAT;
}
