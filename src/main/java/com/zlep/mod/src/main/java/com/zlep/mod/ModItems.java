package com.zlep.mod;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = ZlepMod.MODID)
public class ModItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static Item LICENSE_TRAIN;
    public static Item LICENSE_AUTO;
    public static Item LICENSE_FACTORY;
    public static Item LICENSE_ECO;
    public static Item LICENSE_PC;
    public static Item LICENSE_BUILD;
    public static Item LICENSE_AIR;

    public static void init() {
        LICENSE_TRAIN = createItem("license_train");
        LICENSE_AUTO = createItem("license_auto");
        LICENSE_FACTORY = createItem("license_factory");
        LICENSE_ECO = createItem("license_eco");
        LICENSE_PC = createItem("license_pc");
        LICENSE_BUILD = createItem("license_build");
        LICENSE_AIR = createItem("license_air");
    }

    private static Item createItem(String name) {
        Item item = new Item().setRegistryName(name).setUnlocalizedName(name).setCreativeTab(ZlepMod.ZLEP_TAB);
        ITEMS.add(item);
        return item;
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(ITEMS.toArray(new Item[0]));
    }

    @SubscribeEvent
    public static void registerRenders(ModelRegistryEvent event) {
        for (Item item : ITEMS) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }
    }
}
