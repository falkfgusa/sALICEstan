package com.edgerunners.sandevistan.item;

import top.theillusivec4.curios.api.type.capability.ICurio;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import javax.annotation.Nullable;
import java.util.List;

public class SandevistanItem extends Item implements ICurioItem {

    public SandevistanItem(Properties properties) {
        super(properties);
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
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        // Тики состояния импланта (нагрев, перегрев, синхронизация) выполняются
        // в capability игрока: core.events.PlayerEvents -> SandevistanCapability.tick.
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
