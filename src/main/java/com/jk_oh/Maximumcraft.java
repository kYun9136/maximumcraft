package com.jk_oh;

import com.jk_oh.block.ModBlocks;
import com.jk_oh.entity.ModEntities;
import com.jk_oh.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.block.Blocks;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import net.minecraft.loot.condition.TableBonusLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Maximumcraft implements ModInitializer {
    public static final String MOD_ID = "maximumcraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {}...", MOD_ID);

        ModBlocks.registerModBlocks();
        ModItems.registerModItems();
        ModEntities.registerModEntities();
        registerLeafLootModifications();

        LOGGER.info("{} initialized successfully.", MOD_ID);
    }

    private void registerLeafLootModifications() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            var fortune = registries.getWrapperOrThrow(RegistryKeys.ENCHANTMENT)
                    .getOrThrow(Enchantments.FORTUNE);

            if (source.isBuiltin() && Blocks.BIRCH_LEAVES.getLootTableKey().equals(key)) {
                tableBuilder.pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .conditionally(SurvivesExplosionLootCondition.builder())
                        .conditionally(TableBonusLootCondition.builder(
                                fortune,
                                0.05f, 0.0625f, 0.083333336f, 0.1f
                        ))
                        .with(ItemEntry.builder(ModItems.ORANGE)));
            }

            if (source.isBuiltin() && Blocks.JUNGLE_LEAVES.getLootTableKey().equals(key)) {
                tableBuilder.pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .conditionally(SurvivesExplosionLootCondition.builder())
                        .conditionally(TableBonusLootCondition.builder(
                                fortune,
                                0.05f, 0.0625f, 0.083333336f, 0.1f
                        ))
                        .with(ItemEntry.builder(ModItems.BANANA)));
            }
        });
    }
}