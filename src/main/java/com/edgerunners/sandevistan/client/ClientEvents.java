package com.edgerunners.sandevistan.client;

import com.edgerunners.sandevistan.SandevistanMod;
import com.edgerunners.sandevistan.client.animation.SandevistanAnimator;
import com.edgerunners.sandevistan.client.render.AfterimageRenderer;
import com.edgerunners.sandevistan.item.SandevistanItem;
import com.edgerunners.sandevistan.network.C2SActivatePacket;
import com.edgerunners.sandevistan.network.ModMessages;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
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

        boolean wasActive = SandevistanClientState.active;
        SandevistanClientState.tick();
        AfterimageRenderer.clientTick(minecraft);

        if (SandevistanClientState.active && !wasActive && minecraft.player != null) {
            SandevistanAnimator.playActivation(minecraft.player);
            SandevistanItem.triggerActivation();
        }
        if (!SandevistanClientState.active && wasActive) {
            SandevistanAnimator.stop();
        }

        if (minecraft.player == null || minecraft.screen != null) {
            return;
        }
        while (KeyBinds.ACTIVATE.consumeClick()) {
            ModMessages.sendToServer(new C2SActivatePacket());
        }
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_PARTICLES) {
            AfterimageRenderer.render(event);
        }
    }
}
