package com.arinkharkar.emeraldarmor;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = EmeraldArmorMod.MOD_ID, name = EmeraldArmorMod.NAME, version = EmeraldArmorMod.VERSION)
public class EmeraldArmorMod {
    public static final String MOD_ID = "emeraldarmor";
    public static final String NAME = "Emerald Armor and Tools";
    public static final String VERSION = "1.0";

    @SidedProxy(clientSide = "com.arinkharkar.emeraldarmor.ClientProxy", serverSide = "com.arinkharkar.emeraldarmor.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModItems.register();
        proxy.registerRenderers();
    }
}
