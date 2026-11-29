package com.jk_oh.entity;

import com.jk_oh.Maximumcraft;
import com.jk_oh.mixin.WolfEntityAccessor;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public class ModEntities {

    public static final EntityType<DeerEntity> DEER = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(Maximumcraft.MOD_ID, "deer"),
            EntityType.Builder.create(DeerEntity::new, SpawnGroup.CREATURE)
                    .dimensions(0.9f, 1.3f)
                    .build()
    );

    public static void registerModEntities() {
        Maximumcraft.LOGGER.info("Registering Mod Entities for " + Maximumcraft.MOD_ID);

        FabricDefaultAttributeRegistry.register(DEER, DeerEntity.createDeerAttributes());

        SpawnRestriction.register(
                DEER,
                SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                AnimalEntity::isValidNaturalSpawn
        );

        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        BiomeKeys.FOREST,
                        BiomeKeys.BIRCH_FOREST,
                        BiomeKeys.OLD_GROWTH_BIRCH_FOREST,
                        BiomeKeys.TAIGA,
                        BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA,
                        BiomeKeys.OLD_GROWTH_PINE_TAIGA,
                        BiomeKeys.SNOWY_TAIGA
                ),
                SpawnGroup.CREATURE,
                DEER,
                10,
                2,
                4
        );

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof WolfEntity wolf && !wolf.isTamed()) {
                ((WolfEntityAccessor) wolf).maximumcraft$getTargetSelector()
                        .add(4, new ActiveTargetGoal<>(wolf, DeerEntity.class, true));
            }
        });
    }
}