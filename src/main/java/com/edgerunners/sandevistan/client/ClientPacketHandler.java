package com.edgerunners.sandevistan.client;

import com.edgerunners.sandevistan.network.S2CSyncStatePacket;

public final class ClientPacketHandler {

    private ClientPacketHandler() {
    }

    public static void handleSyncState(S2CSyncStatePacket packet) {
        SandevistanClientState.active = packet.isActive();
        SandevistanClientState.overheating = packet.isOverheating();
        SandevistanClientState.heat = packet.getHeat();
        SandevistanClientState.maxHeat = packet.getMaxHeat();
    }
}
