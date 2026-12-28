package com.edgerunners.sandevistan.registry;

import com.edgerunners.sandevistan.SandevistanMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModSounds {

    private ModSounds() {
    }

    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SandevistanMod.MODID);

    public static final RegistryObject<SoundEvent> ACTIVATE = register("sandevistan_activate");
    public static final RegistryObject<SoundEvent> DEACTIVATE = register("sandevistan_deactivate");
    public static final RegistryObject<SoundEvent> OVERHEAT = register("sandevistan_overheat");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(SandevistanMod.MODID, name)));
    }
}
