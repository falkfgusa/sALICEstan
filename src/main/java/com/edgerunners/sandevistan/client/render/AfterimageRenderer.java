package com.edgerunners.sandevistan.client.render;

import com.edgerunners.sandevistan.client.SandevistanClientState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class AfterimageRenderer {

    private static final int LIFETIME_TICKS = 14;
    private static final int SPAWN_INTERVAL_TICKS = 2;
    private static final int MAX_GHOSTS = 24;
    private static final float MAX_ALPHA = 0.6F;

    private static final List<Ghost> GHOSTS = new ArrayList<>();
    private static final Map<UUID, Vec3> LAST_POSITIONS = new HashMap<>();

    private record Ghost(RemotePlayer ghost, long createdTick) {
    }

    private AfterimageRenderer() {
    }

    public static void clientTick(Minecraft minecraft) {
        ClientLevel level = minecraft.level;
        if (level == null) {
            GHOSTS.clear();
            LAST_POSITIONS.clear();
            return;
        }
        GHOSTS.removeIf(ghost -> level.getGameTime() - ghost.createdTick() > LIFETIME_TICKS);
        if (minecraft.player == null) {
            return;
        }
        for (AbstractClientPlayer player : level.players()) {
            boolean isActive = player instanceof LocalPlayer
                    ? SandevistanClientState.active
                    : SandevistanClientState.isPlayerActive(player.getUUID());
            if (!isActive) {
                continue;
            }
            if (player.tickCount % SPAWN_INTERVAL_TICKS != 0) {
                continue;
            }
            Vec3 previous = LAST_POSITIONS.put(player.getUUID(), player.position());
            if (previous != null && previous.distanceToSqr(player.position()) > 0.0025D) {
                spawnGhost(level, player);
            }
        }
    }

    private static void spawnGhost(ClientLevel level, AbstractClientPlayer player) {
        if (GHOSTS.size() >= MAX_GHOSTS) {
            GHOSTS.remove(0);
        }
        RemotePlayer ghost = new RemotePlayer(level, player.getGameProfile());
        ghost.setPos(player.getX(), player.getY(), player.getZ());
        ghost.yRotO = player.yRotO;
        ghost.setYRot(player.getYRot());
        ghost.xRotO = player.xRotO;
        ghost.setXRot(player.getXRot());
        ghost.yHeadRotO = player.yHeadRotO;
        ghost.yHeadRot = player.yHeadRot;
        ghost.yBodyRotO = player.yBodyRotO;
        ghost.yBodyRot = player.yBodyRot;
        ghost.setPose(player.getPose());
        ghost.setSprinting(player.isSprinting());
        ghost.swingTime = player.swingTime;
        ghost.attackTime = player.attackTime;
        ghost.hurtTime = player.hurtTime;
        ghost.setNoGravity(true);
        ghost.setSilent(true);
        GHOSTS.add(new Ghost(ghost, level.getGameTime()));
    }

    public static void render(RenderLevelStageEvent event) {
        if (GHOSTS.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (level == null) {
            return;
        }
        float partialTick = event.getPartialTick();
        float now = level.getGameTime() + partialTick;
        PoseStack poseStack = event.getPoseStack();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 cameraPos = camera.getPosition();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();

        for (Ghost ghost : GHOSTS) {
            float progress = (now - ghost.createdTick()) / LIFETIME_TICKS;
            if (progress >= 1.0F) {
                continue;
            }
            float alpha = MAX_ALPHA * (1.0F - progress);
            float red = 0.0F;
            float green = 1.0F - 0.65F * progress;
            float blue = 0.45F + 0.55F * progress;

            Vec3 pos = ghost.ghost().position();
            minecraft.getEntityRenderDispatcher().render(ghost.ghost(),
                    pos.x - cameraPos.x, pos.y - cameraPos.y, pos.z - cameraPos.z,
                    ghost.ghost().getYRot(), partialTick, poseStack,
                    new TintedBufferSource(buffers, red, green, blue, alpha),
                    LightTexture.FULL_BRIGHT);
        }
        buffers.endBatch();
    }
}
