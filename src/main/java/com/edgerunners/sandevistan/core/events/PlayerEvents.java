package com.edgerunners.sandevistan.core.events;

import com.edgerunners.sandevistan.SandevistanMod;
import com.edgerunners.sandevistan.core.SandevistanCapability;
import com.edgerunners.sandevistan.core.SandevistanProvider;
import com.edgerunners.sandevistan.network.S2CSyncStatePacket;
import com.edgerunners.sandevistan.registry.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import top.theillusivec4.curios.api.CuriosApi;

@Mod.EventBusSubscriber(modid = SandevistanMod.MODID)
public class PlayerEvents {

    public static final ResourceLocation SAND_DATA_KEY =
            new ResourceLocation(SandevistanMod.MODID, "sandevistan_data");

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(SAND_DATA_KEY, new SandevistanProvider());
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Player player = event.player;
        if (player == null || player.level().isClientSide || player.isSpectator()) {
            return;
        }
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        serverPlayer.getCapability(SandevistanCapability.INSTANCE).ifPresent(data -> data.tick(serverPlayer));
        if (serverPlayer.tickCount % 40 == 0
                && CuriosApi.getCuriosHelper().findFirstCurio(serverPlayer, ModItems.SANDEVISTAN.get()).isEmpty()) {
            serverPlayer.getCapability(SandevistanCapability.INSTANCE).ifPresent(data -> {
                if (data.isActive()) {
                    data.setActive(false, serverPlayer);
                }
            });
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        event.getOriginal().reviveCaps();
        SandevistanCapability oldData =
                event.getOriginal().getCapability(SandevistanCapability.INSTANCE).orElse(null);
        SandevistanCapability newData =
                event.getEntity().getCapability(SandevistanCapability.INSTANCE).orElse(null);
        if (oldData != null && newData != null) {
            newData.copyFrom(oldData);
            if (event.getEntity() instanceof ServerPlayer serverPlayer) {
                newData.syncToTracking(serverPlayer);
            }
        }
        event.getOriginal().invalidateCaps();
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        syncSelf(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        syncSelf(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        syncSelf(event.getEntity());
    }

    private static void syncSelf(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            SandevistanCapability data = serverPlayer.getCapability(SandevistanCapability.INSTANCE).orElse(null);
            if (data != null) {
                ModMessagesHelper.syncToPlayer(serverPlayer, data);
            }
        }
    }

    private static final class ModMessagesHelper {
        private ModMessagesHelper() {
        }

        private static void syncToPlayer(ServerPlayer player, SandevistanCapability data) {
            com.edgerunners.sandevistan.network.ModMessages.sendToPlayer(
                    new S2CSyncStatePacket(player.getUUID(), data.isActive(), data.isOverheating(),
                            data.getHeat(), SandevistanCapability.MAX_HEAT),
                    player);
        }
    }
}
