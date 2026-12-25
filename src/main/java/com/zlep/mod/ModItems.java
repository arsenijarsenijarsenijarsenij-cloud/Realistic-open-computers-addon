package com.zlep.mod;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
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
public class ModItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static Item LICENSE_CAR, LICENSE_TRAIN, LICENSE_PLANE, LICENSE_LOGISTIC;
    public static Item LICENSE_INDUSTRY, LICENSE_MINING, LICENSE_ECOLOGY, LICENSE_PROGRAMMING;

    public static Item INTEL_CELERON_300A, AMD_SEMPRON_3300, INTEL_XEON_X5680;
    public static Item AMD_A10_6800K, INTEL_XEON_PLATINUM_8160, AMD_RYZEN_TREADRIPPER_7980X;

    public static Item RAM_32MB, RAM_512MB, RAM_8GB, RAM_128GB, RAM_256GB, RAM_1TB;
    public static Item HDD_64GB, HDD_250GB, HDD_1TB, SSD_4TB, M2_16TB, M2_128TB;
    public static Item TNT_32, VIDEOCARD, GTX_1080, GTX_2080TI, RTX_2080TI, RTX_9181;

    public static Item MOTHERBOARD_1, TVMOTHERBOARD, ASUS_1PROCESSOR, ASUS_2PROCESSORS, MAX;
    public static Item CASE_1, CASE_2, CASE_3, CASE_4, COMPUTERCASE_1;
    public static Item NOTWORKINGTV, WORKINGTV, MONITOR_180P, MONITOR_1080P, MONITOR_4K, OFFICESET;

        private static void init() {
        LICENSE_CAR = createItem("license_car");
        LICENSE_TRAIN = createItem("license_train");
        LICENSE_PLANE = createItem("license_plane");
        LICENSE_LOGISTIC = createItem("license_logistic");
        LICENSE_INDUSTRY = createItem("license_industry");
        LICENSE_MINING = createItem("license_mining");
        LICENSE_ECOLOGY = createItem("license_ecology");
        LICENSE_PROGRAMMING = createItem("license_programming");

        INTEL_CELERON_300A = createItem("intel_celeron_300a");
        AMD_SEMPRON_3300 = createItem("amd_sempron_3300");
        INTEL_XEON_X5680 = createItem("intel_xeon_x5680");
        AMD_A10_6800K = createItem("amd_a10_6800k");
        INTEL_XEON_PLATINUM_8160 = createItem("intel_xeon_platinum_8160");
        AMD_RYZEN_TREADRIPPER_7980X = createItem("amd_ryzen_treadripper_7980x");

        RAM_32MB = createItem("ram_32mb");
        RAM_512MB = createItem("ram_512mb");
        RAM_8GB = createItem("ram_8gb");
        RAM_128GB = createItem("ram_128gb");
        RAM_256GB = createItem("ram_256gb");
        RAM_1TB = createItem("ram_1tb");

        HDD_64GB = createItem("hdd_64gb");
        HDD_250GB = createItem("hdd_250gb");
        HDD_1TB = createItem("hdd_1tb");
        SSD_4TB = createItem("ssd_4tb");
        M2_16TB = createItem("m2_16tb");
        M2_128TB = createItem("m2_128tb");

        TNT_32 = createItem("tnt_32");
        VIDEOCARD = createItem("videocard");
        GTX_1080 = createItem("gtx_1080");
        GTX_2080TI = createItem("gtx_2080ti");
        RTX_2080TI = createItem("rtx_2080ti");
        RTX_9181 = createItem("rtx_9181");

        MOTHERBOARD_1 = createItem("motherboard_1");
        TVMOTHERBOARD = createItem("tvmotherboard");
        ASUS_1PROCESSOR = createItem("asus_1processor");
        ASUS_2PROCESSORS = createItem("asus_2processors");
        MAX = createItem("max");

        CASE_1 = createItem("case_1");
        CASE_2 = createItem("case_2");
        CASE_3 = createItem("case_3");
        CASE_4 = createItem("case_4");
        COMPUTERCASE_1 = createItem("computercase_1");
        NOTWORKINGTV = createItem("notworkingtv");
        WORKINGTV = createItem("workingtv");
        MONITOR_180P = createItem("180p_monitor");
        MONITOR_1080P = createItem("monitor_1080p");
        MONITOR_4K = createItem("4k_monitor");
        OFFICESET = createItem("officeset");
    }

    private static Item createItem(String name) {
        Item item = new Item()
            .setRegistryName(ZlepMod.MODID, name)
            .setUnlocalizedName(ZlepMod.MODID + "." + name)
            .setCreativeTab(ZlepMod.ZLEP_TAB);
        ITEMS.add(item);
        return item;
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        init();
        event.getRegistry().registerAll(ITEMS.toArray(new Item[0]));
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void registerRenders(ModelRegistryEvent event) {
        for (Item item : ITEMS) {
            ModelLoader.setCustomModelResourceLocation(item, 0,
                new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }
    }
}
