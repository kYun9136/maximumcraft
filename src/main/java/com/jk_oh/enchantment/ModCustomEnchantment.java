package com.jk_oh.enchantment;

import com.jk_oh.Maximumcraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModCustomEnchantment {
    public static final RegistryKey<Enchantment> HARDFIRE = of("hardfire");
    public static final RegistryKey<Enchantment> BUTCHERY = of("butchery");
    public static final RegistryKey<Enchantment> RANGE = of("range");

    private static RegistryKey<Enchantment> of(String name) {
        return RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of(Maximumcraft.MOD_ID, name));
    }
}