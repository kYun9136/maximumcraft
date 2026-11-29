package com.jk_oh.item;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.block.Block;
import net.minecraft.item.Items;

import java.util.function.Supplier;

public enum ModToolMaterial implements ToolMaterial {
    STEEL(
        1561,        
        8.0f,       
        3.0f,       
        10,         
        () -> Ingredient.ofItems(ModItems.STEEL_INGOT),
        BlockTags.INCORRECT_FOR_DIAMOND_TOOL
    ),
    EMERALD(
        500,        
        6.5f,       
        2.0f,       
        32,         
        () -> Ingredient.ofItems(Items.EMERALD),
        BlockTags.INCORRECT_FOR_IRON_TOOL
    );

    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;
    private final TagKey<Block> inverseTag;

    ModToolMaterial(int itemDurability, float miningSpeed, float attackDamage, int enchantability, Supplier<Ingredient> repairIngredient, TagKey<Block> inverseTag) {
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = repairIngredient;
        this.inverseTag = inverseTag;
    }

    @Override
    public int getDurability() {
        return this.itemDurability;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamage() {
        return this.attackDamage;
    }

    @Override
    public int getEnchantability() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public TagKey<Block> getInverseTag() {
        return this.inverseTag;
    }
}