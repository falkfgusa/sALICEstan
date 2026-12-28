package com.edgerunners.sandevistan.client;

import com.edgerunners.sandevistan.SandevistanMod;
import com.edgerunners.sandevistan.network.C2SActivatePacket;
import com.edgerunners.sandevistan.network.ModMessages;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SandevistanMod.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.screen != null) {
            return;
        }
        while (KeyBinds.ACTIVATE.consumeClick()) {
            ModMessages.sendToServer(new C2SActivatePacket());
        }
    }
}
