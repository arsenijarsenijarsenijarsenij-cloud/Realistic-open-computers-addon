package com.zlep.mod;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = ZlepMod.MODID)
public class ModBlocks {
    public static final List<Block> BLOCKS = new ArrayList<>();

    public static Block BLOCK_CASE_1, BLOCK_CASE_2, BLOCK_CASE_3, BLOCK_CASE_4;
    public static Block BLOCK_COMPUTERCASE_1, BLOCK_NOTWORKINGTV, BLOCK_WORKINGTV;
    public static Block BLOCK_180P_MONITOR, BLOCK_MONITOR_1080P, BLOCK_4K_MONITOR;
    public static Block BLOCK_OFFICESET, BLOCK_OFFICESET_1, BLOCK_OFFICESET_2;

    private static Block createBlock(String name) {
        Block block = new Block(Material.IRON)
            .setRegistryName(ZlepMod.MODID, name)
            .setUnlocalizedName(ZlepMod.MODID + "." + name)
            .setCreativeTab(ZlepMod.ZLEP_TAB)
            .setHardness(3.0F);
        BLOCKS.add(block);
        ModItems.ITEMS.add(new ItemBlock(block).setRegistryName(block.getRegistryName()));
        return block;
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        BLOCK_CASE_1 = createBlock("block_case_1");
        BLOCK_CASE_2 = createBlock("block_case_2");
        BLOCK_CASE_3 = createBlock("block_case_3");
        BLOCK_CASE_4 = createBlock("block_case_4");
        BLOCK_COMPUTERCASE_1 = createBlock("block_computercase_1");
        BLOCK_NOTWORKINGTV = createBlock("block_notworkingtv");
        BLOCK_WORKINGTV = createBlock("block_workingtv");
        BLOCK_180P_MONITOR = createBlock("block_180p_monitor");
        BLOCK_MONITOR_1080P = createBlock("block_monitor_1080p");
        BLOCK_4K_MONITOR = createBlock("block_4k_monitor");
        BLOCK_OFFICESET = createBlock("block_officeset");
        BLOCK_OFFICESET_1 = createBlock("block_officeset_1");
        BLOCK_OFFICESET_2 = createBlock("block_officeset_2");

        event.getRegistry().registerAll(BLOCKS.toArray(new Block[0]));
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void registerBlockRenders(ModelRegistryEvent event) {
        for (Block block : BLOCKS) {
            ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), 0,
                new ModelResourceLocation(block.getRegistryName(), "inventory"));
        }
    }
}

