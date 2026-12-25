package com.zlep.mod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = ZlepMod.MODID, name = ZlepMod.NAME, version = ZlepMod.VERSION)
public class ZlepMod {
    public static final String MODID = "zlep";
    public static final String NAME = "Realistic OpenComputers Addon";
    public static final String VERSION = "1.0.0";

    public static final CreativeTabs ZLEP_TAB = new CreativeTabs("zlep_tab") {
        @Override
        public ItemStack getTabIconItem() {
            return new ItemStack(ModItems.LICENSE_CAR);
        }
    };

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModBlocks.init();
        ModItems.init();
    }

