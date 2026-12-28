package com.edgerunners.sandevistan.mixin;

import com.edgerunners.sandevistan.core.TimeSlowController;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class LevelEntityTickMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void sandevistan$advancePhase(CallbackInfo ci) {
        TimeSlowController.advancePhase();
    }

    @Inject(method = "tickNonPassenger", at = @At("HEAD"), cancellable = true)
    private void sandevistan$slowEntityTick(Entity entity, CallbackInfo ci) {
        if (TimeSlowController.shouldSkipEntityTick((ClientLevel) (Object) this, entity)) {
            ci.cancel();
        }
    }
}
