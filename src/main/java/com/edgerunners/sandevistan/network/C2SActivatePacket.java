package com.edgerunners.sandevistan.network;

import com.edgerunners.sandevistan.core.SandevistanCapability;
import com.edgerunners.sandevistan.registry.ModItems;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.function.Supplier;

public class C2SActivatePacket {

    public C2SActivatePacket() {
    }

    public void encode(FriendlyByteBuf buf) {
    }

    public static C2SActivatePacket decode(FriendlyByteBuf buf) {
        return new C2SActivatePacket();
    }

    public static void handle(C2SActivatePacket message, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer sender = ctx.get().getSender();
            if (sender == null) {
                return;
            }
                    boolean wearingImplant = CuriosApi.getCuriosHelper()
                .findFirstCurio(sender, ModItems.SANDEVISTAN.get())
                .isPresent();

            if (!wearingImplant) {
                return;
            }
            sender.getCapability(SandevistanCapability.INSTANCE).ifPresent(data -> data.toggle(sender));
        });
        ctx.get().setPacketHandled(true);
    }
}
