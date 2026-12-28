package com.edgerunners.sandevistan.core;

import com.edgerunners.sandevistan.network.ModMessages;
import com.edgerunners.sandevistan.network.S2CSyncStatePacket;
import com.edgerunners.sandevistan.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.INBTSerializable;

public class SandevistanData implements SandevistanCapability, INBTSerializable<CompoundTag> {

    private boolean active;
    private boolean overheating;
    private int heat;
    private int overheatTicks;

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public boolean isOverheating() {
        return overheating;
    }

    @Override
    public int getHeat() {
        return heat;
    }

    @Override
    public int getOverheatTicks() {
        return overheatTicks;
    }

    @Override
    public void setActive(boolean active, Player player) {
        if (this.active == active) {
            return;
        }
        if (active && overheating) {
            return;
        }
        this.active = active;

        if (player.level().isClientSide) {
            return;
        }
        if (active) {
            player.level().playSound(null, player.blockPosition(),
                    ModSounds.ACTIVATE.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        } else {
            player.level().playSound(null, player.blockPosition(),
                    ModSounds.DEACTIVATE.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        syncToTracking(player);
    }

    @Override
    public void toggle(Player player) {
        setActive(!active, player);
    }

    @Override
    public void tick(Player player) {
        if (player.level().isClientSide) {
            return;
        }

        if (overheating) {
            active = false;
            overheatTicks--;

            if (overheatTicks > 0 && overheatTicks % SandevistanCapability.OVERHEAT_DAMAGE_INTERVAL == 0) {
                player.hurt(player.damageSources().generic(), SandevistanCapability.OVERHEAT_DAMAGE);
            }
            if (overheatTicks % 5 == 0) {
                spawnOverheatParticles(player);
            }
            if (overheatTicks <= 0) {
                overheatTicks = 0;
                overheating = false;
                heat = 0;
                syncToTracking(player);
            }
        } else if (active) {
            if (heat < SandevistanCapability.MAX_HEAT) {
                heat++;
            }
            if (heat >= SandevistanCapability.MAX_HEAT) {
                triggerOverheat(player);
            }
        } else if (heat > 0) {
            heat = Math.max(0, heat - SandevistanCapability.COOLING_RATE);
        }

        if (player.tickCount % 20 == 0 && (active || overheating || heat > 0)) {
            syncToTracking(player);
        }
    }

    private void triggerOverheat(Player player) {
        active = false;
        overheating = true;
        overheatTicks = SandevistanCapability.OVERHEAT_DURATION;

        player.level().playSound(null, player.blockPosition(),
                ModSounds.OVERHEAT.get(), SoundSource.PLAYERS, 1.2F, 0.8F);
        player.displayClientMessage(Component.translatable("message.sandevistan.overheat"), true);
        spawnOverheatParticles(player);
        syncToTracking(player);
    }

    private void spawnOverheatParticles(Player player) {
        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }
        double x = player.getX();
        double y = player.getY() + 1.0D;
        double z = player.getZ();
        level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 2, 0.3D, 0.4D, 0.3D, 0.01D);
        level.sendParticles(ParticleTypes.CLOUD, x, y, z, 4, 0.2D, 0.3D, 0.2D, 0.02D);
    }

    @Override
    public void syncToTracking(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            ModMessages.sendToTracking(serverPlayer,
                    new S2CSyncStatePacket(player.getUUID(), active, overheating, heat, SandevistanCapability.MAX_HEAT));
        }
    }

    @Override
    public void copyFrom(SandevistanCapability other) {
        if (other instanceof SandevistanData data) {
            this.active = data.active;
            this.overheating = data.overheating;
            this.heat = data.heat;
            this.overheatTicks = data.overheatTicks;
        }
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("Active", active);
        tag.putBoolean("Overheating", overheating);
        tag.putInt("Heat", heat);
        tag.putInt("OverheatTicks", overheatTicks);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        active = tag.getBoolean("Active");
        overheating = tag.getBoolean("Overheating");
        heat = tag.getInt("Heat");
        overheatTicks = tag.getInt("OverheatTicks");
    }
}
