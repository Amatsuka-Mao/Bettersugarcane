package com.ran.bettersugarcane.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BoneMealItem.class)
public abstract class BoneMealItemMixin {
    @Inject(method = "growCrop", at = @At("HEAD"), cancellable = true)
    private static void bettersugarcane$growSugarCane(
            ItemStack stack, Level level, BlockPos pos, CallbackInfoReturnable<Boolean> result
    ) {
        if (!level.getBlockState(pos).is(Blocks.SUGAR_CANE)) {
            return;
        }

        int height = 1;
        BlockPos target = pos.above();
        while (height < 3 && level.getBlockState(target).is(Blocks.SUGAR_CANE)) {
            height++;
            target = target.above();
        }
        for (BlockPos below = pos.below(); height < 3 && level.getBlockState(below).is(Blocks.SUGAR_CANE);
             below = below.below()) {
            height++;
        }

        if (height == 3 || level.isOutsideBuildHeight(target) || !level.isEmptyBlock(target)) {
            result.setReturnValue(false);
            return;
        }

        if (level.isClientSide()) {
            result.setReturnValue(true);
            return;
        }

        boolean grew = level.getRandom().nextFloat() < 0.75f
                && level.setBlockAndUpdate(target, Blocks.SUGAR_CANE.defaultBlockState());
        if (grew) {
            stack.shrink(1);
        }
        result.setReturnValue(grew);
    }
}
