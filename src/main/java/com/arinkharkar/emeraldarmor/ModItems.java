package com.arinkharkar.emeraldarmor;

import net.minecraft.init.Items;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class ModItems {
    private static final ToolMaterial EMERALD_TOOL = EnumHelper.addToolMaterial(
            "EMERALD", 3, 1800, 9.0F, 3.5F, 14);
    private static final ArmorMaterial EMERALD_ARMOR = EnumHelper.addArmorMaterial(
            "EMERALD", "emeraldarmor:emerald", 36, new int[] {3, 8, 6, 3}, 14,
            SoundEvent.REGISTRY.getObject(new net.minecraft.util.ResourceLocation("item.armor.equip_diamond")));

    public static Item emeraldSword;
    public static Item emeraldPickaxe;
    public static Item emeraldAxe;
    public static Item emeraldShovel;
    public static Item emeraldHoe;
    public static Item emeraldHelmet;
    public static Item emeraldChestplate;
    public static Item emeraldLeggings;
    public static Item emeraldBoots;

    private ModItems() { }

    public static void register() {
        emeraldSword = item(new ItemSword(EMERALD_TOOL), "emerald_sword");
        emeraldPickaxe = item(new ItemPickaxe(EMERALD_TOOL), "emerald_pickaxe");
        emeraldAxe = item(new ItemAxe(EMERALD_TOOL), "emerald_axe");
        emeraldShovel = item(new ItemSpade(EMERALD_TOOL), "emerald_shovel");
        emeraldHoe = item(new ItemHoe(EMERALD_TOOL), "emerald_hoe");

        emeraldHelmet = armor(0, "emerald_helmet");
        emeraldChestplate = armor(1, "emerald_chestplate");
        emeraldLeggings = armor(2, "emerald_leggings");
        emeraldBoots = armor(3, "emerald_boots");

        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldSword), " E ", " E ", " S ", 'E', Items.emerald, 'S', Items.stick);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldPickaxe), "EEE", " S ", " S ", 'E', Items.emerald, 'S', Items.stick);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldAxe), "EE ", "ES ", " S ", 'E', Items.emerald, 'S', Items.stick);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldShovel), " E ", " S ", " S ", 'E', Items.emerald, 'S', Items.stick);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldHoe), "EE ", " S ", " S ", 'E', Items.emerald, 'S', Items.stick);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldHelmet), "EEE", "E E", 'E', Items.emerald);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldChestplate), "E E", "EEE", "EEE", 'E', Items.emerald);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldLeggings), "EEE", "E E", "E E", 'E', Items.emerald);
        GameRegistry.addRecipe(new net.minecraft.item.ItemStack(emeraldBoots), "E E", "E E", 'E', Items.emerald);
    }

    private static Item armor(int type, String name) {
        return item(new ItemArmor(EMERALD_ARMOR, 0, type), name);
    }

    private static Item item(Item item, String name) {
        item.setUnlocalizedName(EmeraldArmorMod.MOD_ID + ":" + name);
        item.setCreativeTab(name.contains("helmet") || name.contains("chestplate") || name.contains("leggings") || name.contains("boots")
                ? CreativeTabs.tabCombat : CreativeTabs.tabTools);
        GameRegistry.registerItem(item, name);
        return item;
    }
}
