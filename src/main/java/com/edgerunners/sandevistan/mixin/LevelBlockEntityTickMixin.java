package com.edgerunners.sandevistan.mixin;

import com.edgerunners.sandevistan.core.TimeSlowController;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Level.class)
public class LevelBlockEntityTickMixin {

    @Inject(method = "tickBlockEntities", at = @At("HEAD"), cancellable = true)
    private void sandevistan$slowBlockEntityTicks(CallbackInfo ci) {
        if (TimeSlowController.shouldSkipBlockEntityTick((Level) (Object) this)) {
            ci.cancel();
        }
    }
}
