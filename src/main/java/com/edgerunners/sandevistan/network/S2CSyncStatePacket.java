package com.edgerunners.sandevistan.network;

import com.edgerunners.sandevistan.client.ClientPacketHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class S2CSyncStatePacket {

    private final UUID ownerId;
    private final boolean active;
    private final boolean overheating;
    private final int heat;
    private final int maxHeat;

    public S2CSyncStatePacket(UUID ownerId, boolean active, boolean overheating, int heat, int maxHeat) {
        this.ownerId = ownerId;
        this.active = active;
        this.overheating = overheating;
        this.heat = heat;
        this.maxHeat = maxHeat;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isOverheating() {
        return overheating;
    }

    public int getHeat() {
        return heat;
    }

    public int getMaxHeat() {
        return maxHeat;
    }

    public static S2CSyncStatePacket decode(FriendlyByteBuf buf) {
        return new S2CSyncStatePacket(buf.readUUID(), buf.readBoolean(), buf.readBoolean(),
                buf.readVarInt(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeUUID(ownerId);
        buf.writeBoolean(active);
        buf.writeBoolean(overheating);
        buf.writeVarInt(heat);
        buf.writeVarInt(maxHeat);
    }

    public static void handle(S2CSyncStatePacket message, Supplier<NetworkEvent.Context> ctx) {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> ClientPacketHandler.handleSyncState(message));
        ctx.get().setPacketHandled(true);
    }
}
