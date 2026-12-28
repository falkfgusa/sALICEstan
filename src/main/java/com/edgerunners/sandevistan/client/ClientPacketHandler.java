package com.edgerunners.sandevistan.client;

import com.edgerunners.sandevistan.network.S2CSyncStatePacket;
import net.minecraft.client.Minecraft;

import java.util.UUID;

public final class ClientPacketHandler {

    private ClientPacketHandler() {
    }

    public static void handleSyncState(S2CSyncStatePacket packet) {
        UUID ownerId = packet.getOwnerId();
        SandevistanClientState.ACTIVE_STATES.put(ownerId, packet.isActive());

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && minecraft.player.getUUID().equals(ownerId)) {
            SandevistanClientState.active = packet.isActive();
            SandevistanClientState.overheating = packet.isOverheating();
            SandevistanClientState.heat = packet.getHeat();
            if (!packet.isActive()) {
                SandevistanClientState.overheatTicks = 0;
            }
            SandevistanClientState.maxHeat = packet.getMaxHeat();
        }
    }
}
