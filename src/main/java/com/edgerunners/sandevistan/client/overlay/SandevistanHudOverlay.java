package com.edgerunners.sandevistan.client.overlay;

import com.edgerunners.sandevistan.client.SandevistanClientState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public final class SandevistanHudOverlay implements IGuiOverlay {

    public static final SandevistanHudOverlay INSTANCE = new SandevistanHudOverlay();

    private SandevistanHudOverlay() {
    }

    @Override
    public void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height) {
        boolean active = SandevistanClientState.active;
        boolean overheating = SandevistanClientState.overheating;
        int heat = SandevistanClientState.heat;
        int maxHeat = Math.max(1, SandevistanClientState.maxHeat);

        if (!active && !overheating && heat <= 0) {
            return;
        }

        if (active) {
            renderVignette(graphics, width, height);
        }
        renderHeatBar(graphics, width, height, active, overheating, heat, maxHeat);
    }

    private void renderVignette(GuiGraphics graphics, int width, int height) {
        int tealTop = 0x00E5CC;
        int edgeBand = height / 6;
        graphics.fillGradient(0, 0, width, edgeBand, argb(tealTop, 80), 0x00000000);
        graphics.fillGradient(0, height - edgeBand, width, height, 0x00000000, argb(tealTop, 80));
        for (int i = 0; i < 10; i++) {
            int alpha = (int) (80 * (1.0 - i / 10.0));
            int color = argb(tealTop, alpha);
            graphics.fill(i * 4, 0, i * 4 + 4, height, color);
            graphics.fill(width - i * 4 - 4, 0, width - i * 4, height, color);
        }
    }

    private void renderHeatBar(GuiGraphics graphics, int width, int height,
                               boolean active, boolean overheating, int heat, int maxHeat) {
        int barWidth = 91;
        int barHeight = 3;
        int x = width / 2 - barWidth / 2;
        int y = height - 31;

        graphics.fill(x - 1, y - 1, x + barWidth + 1, y + barHeight + 1, 0x66000000);

        if (overheating) {
            boolean blink = (System.currentTimeMillis() / 250) % 2 == 0;
            int flashColor = blink ? 0xFFFF5555 : 0x88FF2222;
            graphics.fill(x, y, x + barWidth, y + barHeight, flashColor);
            Font font = Minecraft.getInstance().font;
            graphics.drawCenteredString(font,
                    Component.translatable("overlay.sandevistan.overheat").getString(),
                    width / 2, y - 14, blink ? 0xFFFF5555 : 0xAAFF8888);
        } else {
            float ratio = Math.min(1.0F, heat / (float) maxHeat);
            int filled = (int) (barWidth * ratio);
            int green = 255 - (int) (75 * ratio);
            int blue = 120 + (int) (135 * ratio);
            int fillColor = (0xFF << 24) | (0 << 16) | (green << 8) | blue;
            graphics.fill(x, y, x + filled, y + barHeight, fillColor);
        }
    }

    private static int argb(int rgb, int alpha) {
        return (alpha << 24) | (rgb & 0xFFFFFF);
    }
}
