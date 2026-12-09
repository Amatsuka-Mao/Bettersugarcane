package com.ran.bettersugarcane;

import com.mojang.serialization.MapCodec;
import java.util.Set;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootContextUser;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class bettersugarcane implements ModInitializer {
    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.LOOT_FUNCTION_TYPE,
                Identifier.fromNamespaceAndPath("bettersugarcane", "fortune_bonus"), FortuneBonus.CODEC);
        LootTableEvents.MODIFY.register((key, table, source, registries) -> {
            if (key.equals(Blocks.SUGAR_CANE.getLootTable().orElseThrow())) {
                var fortune = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
                table.apply(Holder.direct(new FortuneBonus(fortune)));
            }
        });
    }

    private record FortuneBonus(Holder<Enchantment> enchantment) implements LootItemFunction, LootContextUser {
        static final MapCodec<FortuneBonus> CODEC = Enchantment.CODEC.fieldOf("enchantment")
                .xmap(FortuneBonus::new, FortuneBonus::enchantment);

        @Override
        public MapCodec<FortuneBonus> codec() {
            return CODEC;
        }

        @Override
        public Set<ContextKey<?>> getRequiredParams() {
            return Set.of(LootContextParams.THIS_ENTITY, LootContextParams.TOOL);
        }

        @Override
        public ItemStack apply(ItemStack stack, LootContext context) {
            if (stack.is(Items.SUGAR_CANE) && context.getOptional(LootContextParams.THIS_ENTITY) instanceof Player) {
                var tool = context.getOptional(LootContextParams.TOOL);
                int level = tool == null ? 0 : EnchantmentHelper.getItemEnchantmentLevel(enchantment, tool);
                if (level > 0) {
                    stack.grow(1 + context.getRandom().nextInt(level));
                }
            }
            return stack;
        }
    }
}
