package com.edgerunners.sandevistan.registry;

import com.edgerunners.sandevistan.SandevistanMod;
import com.edgerunners.sandevistan.item.SandevistanItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {

    private ModItems() {
    }

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SandevistanMod.MODID);

    public static final RegistryObject<Item> SANDEVISTAN = ITEMS.register("sandevistan",
            () -> new SandevistanItem(new Item.Properties()
                    .stacksTo(1)
                    .fireResistant()
                    .rarity(Rarity.EPIC)));
}
