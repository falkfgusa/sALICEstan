package com.edgerunners.sandevistan.mixin.client;

import org.spongepowered.asm.mixin.Mixin;

// Шаг 4: хук для рендера afterimage (заглушка для сборки каркаса)
@Mixin(net.minecraft.client.renderer.LevelRenderer.class)
public class LevelRendererMixin {
}
