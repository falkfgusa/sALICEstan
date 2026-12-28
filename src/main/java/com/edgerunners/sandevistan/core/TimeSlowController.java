package com.edgerunners.sandevistan.core;

import com.edgerunners.sandevistan.client.SandevistanClientState;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.List;

public final class TimeSlowController {

    public static final int TICK_DIVISOR = 5;

    private static int phase = 0;

    private TimeSlowController() {
    }

    public static void advancePhase() {
        phase++;
    }

    public static boolean isSlowPhase() {
        return phase % TICK_DIVISOR != 0;
    }

    public static boolean isLevelSlowed(Level level) {
        if (level == null) {
            return false;
        }
        if (level.isClientSide) {
            return SandevistanClientState.active;
        }
        List<? extends Player> players = level.players();
        for (Player player : players) {
            if (player instanceof ServerPlayer serverPlayer
                    && serverPlayer.getCapability(SandevistanCapability.INSTANCE)
                    .filter(SandevistanCapability::isActive).isPresent()) {
                return true;
            }
        }
        return false;
    }

    public static boolean shouldSkipEntityTick(Level level, Entity entity) {
        if (!isLevelSlowed(level)) {
            return false;
        }
        if (entity instanceof Player) {
            return false;
        }
        return isSlowPhase();
    }

    public static boolean shouldSkipBlockEntityTick(Level level) {
        return isLevelSlowed(level) && isSlowPhase();
    }
}
