package com.arinkharkar.emeraldarmor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy {
    @Override
    public void registerRenderers() {
        ItemModelMesher mesher = Minecraft.getMinecraft().getRenderItem().getItemModelMesher();
        register(mesher, ModItems.emeraldSword, "emerald_sword");
        register(mesher, ModItems.emeraldPickaxe, "emerald_pickaxe");
        register(mesher, ModItems.emeraldAxe, "emerald_axe");
        register(mesher, ModItems.emeraldShovel, "emerald_shovel");
        register(mesher, ModItems.emeraldHoe, "emerald_hoe");
        register(mesher, ModItems.emeraldHelmet, "emerald_helmet");
        register(mesher, ModItems.emeraldChestplate, "emerald_chestplate");
        register(mesher, ModItems.emeraldLeggings, "emerald_leggings");
        register(mesher, ModItems.emeraldBoots, "emerald_boots");
    }

    private void register(ItemModelMesher mesher, Item item, String name) {
        mesher.register(item, 0, new ModelResourceLocation(EmeraldArmorMod.MOD_ID + ":" + name, "inventory"));
    }
}
