package com.edgerunners.sandevistan.mixin;

import org.spongepowered.asm.mixin.Mixin;

// Шаг 3: замедление тиков мира (заглушка для сборки каркаса)
@Mixin(net.minecraft.server.level.ServerLevel.class)
public class ServerLevelMixin {
}
