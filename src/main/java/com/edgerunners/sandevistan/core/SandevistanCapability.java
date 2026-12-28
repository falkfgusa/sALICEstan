package com.edgerunners.sandevistan.core;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public interface SandevistanCapability {

    int MAX_HEAT = 600;
    int OVERHEAT_DURATION = 300;
    int COOLING_RATE = 2;
    int OVERHEAT_DAMAGE_INTERVAL = 30;
    float OVERHEAT_DAMAGE = 1.0F;

    Capability<SandevistanCapability> INSTANCE = CapabilityManager.get(new CapabilityToken<>() {
    });

    boolean isActive();

    boolean isOverheating();

    int getHeat();

    int getOverheatTicks();

    void setActive(boolean active, Player player);

    void toggle(Player player);

    void tick(Player player);

    void copyFrom(SandevistanCapability other);

    void syncToTracking(Player player);
}
