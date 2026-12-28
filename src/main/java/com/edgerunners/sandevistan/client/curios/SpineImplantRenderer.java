package com.edgerunners.sandevistan.client.curios;

import com.edgerunners.sandevistan.client.render.SandevistanItemRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class SpineImplantRenderer implements ICurioRenderer {

    private static final SandevistanItemRenderer ITEM_RENDERER = new SandevistanItemRenderer();

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(ItemStack stack, SlotContext slotContext,
            PoseStack poseStack, RenderLayerParent<T, M> renderLayerParent, MultiBufferSource bufferSource,
            int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks,
            float netHeadYaw, float headPitch) {

        LivingEntity entity = slotContext.entity();
        if (entity == null) {
            return;
        }

        poseStack.pushPose();
        ICurioRenderer.translateIfSneaking(poseStack, entity);
        ICurioRenderer.rotateIfSneaking(poseStack, entity);
        poseStack.translate(0.0D, 0.05D, 0.24D);
        poseStack.scale(0.75F, 0.75F, 0.75F);
        ITEM_RENDERER.renderByItem(stack, ItemDisplayContext.NONE, poseStack, bufferSource, light,
                OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
}
