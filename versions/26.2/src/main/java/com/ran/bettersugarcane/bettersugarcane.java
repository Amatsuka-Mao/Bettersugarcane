package com.ran.bettersugarcane;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
public class bettersugarcane implements ModInitializer {
    @Override
    public void onInitialize() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            ItemStack itemStack = player.getItemInHand(hand);
            BlockPos pos = hitResult.getBlockPos();
            BlockState state = world.getBlockState(pos);
            Block block = state.getBlock();

            if (block != Blocks.SUGAR_CANE || !itemStack.is(Items.BONE_MEAL)) {
                return InteractionResult.PASS;
            }

// 在客户端处理交互，因此原始骨粉处理

// 不会再次运行。实际的生长操作由服务器执行。
            if (world.isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            if (world instanceof ServerLevel serverWorld && tryGrowSugarCane(serverWorld, pos)) {
                if (!player.isCreative()) {
                    itemStack.shrink(1);
                }
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.FAIL;
        });

        // 监听甘蔗破坏
        PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
            if (!world.isClientSide() && state.getBlock() == Blocks.SUGAR_CANE) {
                handleFortuneEffect((ServerLevel) world, player, pos);
            }
            return true;
        });
    }

    /**
     * 从其任何节段都能长出甘蔗茎。这也被称为

* 来自骨粉混合物，因此分配器和玩家互动表现

* 完全相同。
     */
    public static boolean tryGrowSugarCane(ServerLevel world, BlockPos pos) {
        if (!world.getBlockState(pos).is(Blocks.SUGAR_CANE)) {
            return false;
        }

        BlockPos topPos = pos;
        while (world.getBlockState(topPos.above()).is(Blocks.SUGAR_CANE)) {
            topPos = topPos.above();
        }

        int height = 0;
        for (BlockPos segmentPos = topPos;
             height < 3 && world.getBlockState(segmentPos).is(Blocks.SUGAR_CANE);
             segmentPos = segmentPos.below()) {
            height++;
        }

        BlockPos growPos = topPos.above();
        if (height >= 3 || !world.getBlockState(growPos).isAir()) {
            return false;
        }

        if (world.getRandom().nextFloat() >= 0.75f) {
            return false;
        }

        world.setBlockAndUpdate(growPos, Blocks.SUGAR_CANE.defaultBlockState());
        // 将所有效果打包在一个数据包中发送。这模拟了骨粉粒子效果。

// 无需依赖客户端世界事件处理程序。
        world.sendParticles(
                ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5,
                pos.getY() + 0.5,
                pos.getZ() + 0.5,
                15,
                0.5,
                0.5,
                0.5,
                0.01
        );
        return true;
    }

    private static void handleFortuneEffect(ServerLevel world, Player player, BlockPos pos) {
        ItemStack heldItem = player.getMainHandItem();
        int fortuneLevel = getFortuneLevel(world, heldItem);

        // 计算掉落数量（基础掉落 1，时运附魔增加）
        int dropAmount = 1;
        if (fortuneLevel > 0) {
            dropAmount += world.getRandom().nextInt(fortuneLevel) + 1; // 例如时运 III 可能最多掉 4 个
            // 掉落额外的甘蔗
            for (int i = 0; i < dropAmount; i++) {
                Block.popResource(world, pos, new ItemStack(Items.SUGAR_CANE));
            }
        }


    }

    public static int getFortuneLevel(ServerLevel server, ItemStack stack) {
        Holder<Enchantment> fortuneEntry = getEnchantmentEntry(server);
        return EnchantmentHelper.getItemEnchantmentLevel(fortuneEntry, stack);
    }

    private static Holder<Enchantment> getEnchantmentEntry(ServerLevel server) {
        return server.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.FORTUNE);
    }
}
