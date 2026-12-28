package com.edgerunners.sandevistan.network;

import com.edgerunners.sandevistan.SandevistanMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModMessages {

    private ModMessages() {
    }

    private static final String PROTOCOL_VERSION = "1";

    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SandevistanMod.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    private static int packetId = 0;

    public static void register() {
        INSTANCE.messageBuilder(C2SActivatePacket.class, packetId++)
                .decoder(C2SActivatePacket::decode)
                .encoder(C2SActivatePacket::encode)
                .consumerMainThread(C2SActivatePacket::handle)
                .add();

        INSTANCE.messageBuilder(S2CSyncStatePacket.class, packetId++)
                .decoder(S2CSyncStatePacket::decode)
                .encoder(S2CSyncStatePacket::encode)
                .consumerMainThread(S2CSyncStatePacket::handle)
                .add();
    }

    public static void sendToServer(Object message) {
        INSTANCE.sendToServer(message);
    }

    public static void sendToPlayer(Object message, ServerPlayer player) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), message);
    }

    public static void sendToTracking(ServerPlayer player, Object message) {
        INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player), message);
    }
}
