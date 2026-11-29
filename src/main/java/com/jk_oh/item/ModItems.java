package com.jk_oh.item;

import com.jk_oh.Maximumcraft;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.AnimalArmorItem;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterials;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final String MOD_ID = Maximumcraft.MOD_ID;

    // Food components (1.21.1)
    private static final FoodComponent RAW_MEAT_FOOD = new FoodComponent.Builder()
            .nutrition(3)
            .saturationModifier(0.3f)
            .build();

    private static final FoodComponent COOKED_MEAT_FOOD = new FoodComponent.Builder()
            .nutrition(8)
            .saturationModifier(0.8f)
            .build();

    private static final FoodComponent FRUIT_FOOD = new FoodComponent.Builder()
            .nutrition(4)
            .saturationModifier(0.3f)
            .build();

    private static final FoodComponent BREAD_FOOD = new FoodComponent.Builder()
            .nutrition(5)
            .saturationModifier(0.6f)
            .build();

    private static final FoodComponent SPECIAL_FOOD = new FoodComponent.Builder()
            .nutrition(6)
            .saturationModifier(1.2f)
            .alwaysEdible()
            .build();

    private static final FoodComponent ENCHANTED_SPECIAL_FOOD = new FoodComponent.Builder()
            .nutrition(8)
            .saturationModifier(1.4f)
            .alwaysEdible()
            .build();

    // Steel & Emerald materials / gear
    public static final Item STEEL_INGOT = registerItem("steel_ingot", new Item(new Item.Settings()));
    public static final Item RAW_STEEL = registerItem("raw_steel", new Item(new Item.Settings()));

    public static final Item STEEL_SWORD = registerItem("steel_sword",
            new SwordItem(ModToolMaterial.STEEL, new Item.Settings()));
    public static final Item STEEL_PICKAXE = registerItem("steel_pickaxe",
            new PickaxeItem(ModToolMaterial.STEEL, new Item.Settings()));
    public static final Item STEEL_AXE = registerItem("steel_axe",
            new AxeItem(ModToolMaterial.STEEL, new Item.Settings()));
    public static final Item STEEL_SHOVEL = registerItem("steel_shovel",
            new ShovelItem(ModToolMaterial.STEEL, new Item.Settings()));
    public static final Item STEEL_HOE = registerItem("steel_hoe",
            new HoeItem(ModToolMaterial.STEEL, new Item.Settings()));

    public static final Item STEEL_HELMET = registerItem("steel_helmet",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item STEEL_CHESTPLATE = registerItem("steel_chestplate",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item STEEL_LEGGINGS = registerItem("steel_leggings",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item STEEL_BOOTS = registerItem("steel_boots",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.BOOTS, new Item.Settings()));
    public static final Item STEEL_HORSE_ARMOR = registerItem("steel_horse_armor",
            new AnimalArmorItem(ModArmorMaterials.STEEL, AnimalArmorItem.Type.EQUESTRIAN, false, new Item.Settings()));

    public static final Item EMERALD_SWORD = registerItem("emerald_sword",
            new SwordItem(ToolMaterials.DIAMOND, new Item.Settings()));
    public static final Item EMERALD_PICKAXE = registerItem("emerald_pickaxe",
            new PickaxeItem(ToolMaterials.DIAMOND, new Item.Settings()));
    public static final Item EMERALD_AXE = registerItem("emerald_axe",
            new AxeItem(ToolMaterials.DIAMOND, new Item.Settings()));
    public static final Item EMERALD_SHOVEL = registerItem("emerald_shovel",
            new ShovelItem(ToolMaterials.DIAMOND, new Item.Settings()));
    public static final Item EMERALD_HOE = registerItem("emerald_hoe",
            new HoeItem(ToolMaterials.DIAMOND, new Item.Settings()));

    public static final Item EMERALD_HELMET = registerItem("emerald_helmet",
            new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item EMERALD_CHESTPLATE = registerItem("emerald_chestplate",
            new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item EMERALD_LEGGINGS = registerItem("emerald_leggings",
            new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item EMERALD_BOOTS = registerItem("emerald_boots",
            new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.BOOTS, new Item.Settings()));

    // Meats & Foods
    public static final Item HORSE_MEAT = registerItem("horse_meat",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_HORSE_MEAT = registerItem("cooked_horse_meat",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item CAMELIDAE = registerItem("camelidae",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_CAMELIDAE = registerItem("cooked_camelidae",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item VENISON = registerItem("venison",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_VENISON = registerItem("cooked_venison",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item CHEVON = registerItem("chevon",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_CHEVON = registerItem("cooked_chevon",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item TURTLE = registerItem("turtle",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_TURTLE = registerItem("cooked_turtle",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item FOX = registerItem("fox",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_FOX = registerItem("cooked_fox",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item WOLF = registerItem("wolf",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_WOLF = registerItem("cooked_wolf",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));
    public static final Item POLAR_BEAR = registerItem("polar_bear",
            new Item(new Item.Settings().food(RAW_MEAT_FOOD)));
    public static final Item COOKED_POLAR_BEAR = registerItem("cooked_polar_bear",
            new Item(new Item.Settings().food(COOKED_MEAT_FOOD)));

    public static final Item WHEAT_GRAIN = registerItem("wheat_grain", new Item(new Item.Settings()));
    public static final Item WHEAT_BREAD = registerItem("wheat_bread",
            new Item(new Item.Settings().food(BREAD_FOOD)));
    public static final Item DIAMOND_APPLE = registerItem("diamond_apple",
            new Item(new Item.Settings().food(SPECIAL_FOOD)));
    public static final Item ORANGE = registerItem("orange",
            new Item(new Item.Settings().food(FRUIT_FOOD)));
    public static final Item GOLDEN_ORANGE = registerItem("golden_orange",
            new Item(new Item.Settings().food(SPECIAL_FOOD)));
    public static final Item ENCHANTED_GOLDEN_ORANGE = registerItem("enchanted_golden_orange",
            new Item(new Item.Settings().food(ENCHANTED_SPECIAL_FOOD)));
    public static final Item BANANA = registerItem("banana",
            new Item(new Item.Settings().food(FRUIT_FOOD)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    public static void registerModItems() {
        Maximumcraft.LOGGER.info("Registering Mod Items for {}", MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(STEEL_INGOT);
            entries.add(RAW_STEEL);
            entries.add(WHEAT_GRAIN);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(HORSE_MEAT);
            entries.add(COOKED_HORSE_MEAT);
            entries.add(CAMELIDAE);
            entries.add(COOKED_CAMELIDAE);
            entries.add(VENISON);
            entries.add(COOKED_VENISON);
            entries.add(CHEVON);
            entries.add(COOKED_CHEVON);
            entries.add(TURTLE);
            entries.add(COOKED_TURTLE);
            entries.add(FOX);
            entries.add(COOKED_FOX);
            entries.add(WOLF);
            entries.add(COOKED_WOLF);
            entries.add(POLAR_BEAR);
            entries.add(COOKED_POLAR_BEAR);
            entries.add(WHEAT_BREAD);
            entries.add(DIAMOND_APPLE);
            entries.add(ORANGE);
            entries.add(GOLDEN_ORANGE);
            entries.add(ENCHANTED_GOLDEN_ORANGE);
            entries.add(BANANA);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(STEEL_SWORD);
            entries.add(STEEL_HELMET);
            entries.add(STEEL_CHESTPLATE);
            entries.add(STEEL_LEGGINGS);
            entries.add(STEEL_BOOTS);
            entries.add(STEEL_HORSE_ARMOR);
            entries.add(EMERALD_SWORD);
            entries.add(EMERALD_HELMET);
            entries.add(EMERALD_CHESTPLATE);
            entries.add(EMERALD_LEGGINGS);
            entries.add(EMERALD_BOOTS);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(STEEL_PICKAXE);
            entries.add(STEEL_AXE);
            entries.add(STEEL_SHOVEL);
            entries.add(STEEL_HOE);
            entries.add(EMERALD_PICKAXE);
            entries.add(EMERALD_AXE);
            entries.add(EMERALD_SHOVEL);
            entries.add(EMERALD_HOE);
        });
    }
}