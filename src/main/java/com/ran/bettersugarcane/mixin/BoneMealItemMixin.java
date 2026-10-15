package com.ran.bettersugarcane.mixin;

import com.ran.bettersugarcane.bettersugarcane;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BoneMealItem.class)
public abstract class BoneMealItemMixin {
    @Inject(method = "growCrop", at = @At("HEAD"), cancellable = true)
    private static void bettersugarcane$growSugarCane(
            ItemStack stack,
            Level world,
            BlockPos pos,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (world instanceof ServerLevel serverWorld && bettersugarcane.tryGrowSugarCane(serverWorld, pos)) {
            cir.setReturnValue(true);
        }
    }
}
