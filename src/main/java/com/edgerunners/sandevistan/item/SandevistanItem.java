package com.edgerunners.sandevistan.item;

import com.edgerunners.sandevistan.client.render.SandevistanItemRenderer;
import com.edgerunners.sandevistan.core.SandevistanCapability;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import software.bernie.geckolib.core.animatable.GeoAnimatable;

import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;

public class SandevistanItem extends Item implements ICurioItem, GeoAnimatable {

    private static final RawAnimation IDLE_ANIM =
            RawAnimation.begin().thenLoop("animation.sandevistan.idle");
    private static final RawAnimation ACTIVATE_ANIM =
            RawAnimation.begin().thenPlay("animation.sandevistan.activate");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private static volatile boolean activationPulse;

    public SandevistanItem(Properties properties) {
        super(properties);
    }

    public static void triggerActivation() {
        activationPulse = true;
    }

    private PlayState animPredicate(AnimationState<SandevistanItem> state) {
        if (activationPulse) {
            activationPulse = false;
            state.getController().forceAnimationReset();
            return state.setAndContinue(ACTIVATE_ANIM);
        }
        return state.setAndContinue(IDLE_ANIM);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "implant", 4, this::animPredicate));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public double getTick(Object object) {
        return System.currentTimeMillis() / 50.0D;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private SandevistanItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    this.renderer = new SandevistanItemRenderer();
                }
                return this.renderer;
            }
        });
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public ICurio.SoundInfo getEquipSound(SlotContext slotContext, ItemStack stack) {
        return new ICurio.SoundInfo(SoundEvents.ARMOR_EQUIP_NETHERITE, 1.0F, 1.0F);
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack oldStack) {
        if (slotContext.entity() instanceof Player player && !player.level().isClientSide) {
            player.getCapability(SandevistanCapability.INSTANCE).ifPresent(data -> {
                if (data.isActive()) {
                    data.setActive(false, player);
                }
            });
        }
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.sandevistan.sandevistan.tooltip1").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.sandevistan.sandevistan.tooltip2").withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.translatable("item.sandevistan.sandevistan.tooltip3").withStyle(ChatFormatting.RED));
    }
}
