package com.edgerunners.sandevistan.client.render;

import com.edgerunners.sandevistan.SandevistanMod;
import com.edgerunners.sandevistan.item.SandevistanItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SandevistanModel extends GeoModel<SandevistanItem> {

    private static final ResourceLocation MODEL =
            new ResourceLocation(SandevistanMod.MODID, "geo/sandevistan.geo.json");
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(SandevistanMod.MODID, "textures/entity/sandevistan.png");
    private static final ResourceLocation ANIMATIONS =
            new ResourceLocation(SandevistanMod.MODID, "animations/sandevistan.animation.json");

    @Override
    public ResourceLocation getModelResource(SandevistanItem animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(SandevistanItem animatable) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(SandevistanItem animatable) {
        return ANIMATIONS;
    }
}
