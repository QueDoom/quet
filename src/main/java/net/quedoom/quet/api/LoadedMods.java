package net.quedoom.quet.api;

import net.fabricmc.loader.api.FabricLoader;

public class LoadedMods {
    public static final boolean RRV = FabricLoader.getInstance().isModLoaded("rrv");
    public static final boolean TOUGH_AS_NAILS = FabricLoader.getInstance().isModLoaded("toughasnails");
    public static final boolean MODMENU = FabricLoader.getInstance().isModLoaded("modmenu");
    public static final boolean MODMENU_BADGES = FabricLoader.getInstance().isModLoaded("modmenu-badges-lib");
    public static final boolean PRICKLE = FabricLoader.getInstance().isModLoaded("prickle");
    public static final boolean FABRIC_API = FabricLoader.getInstance().isModLoaded("fabricapi");
    public static final boolean FRANCIUM2 = FabricLoader.getInstance().isModLoaded("francium_2");
    public static final boolean QUET = FabricLoader.getInstance().isModLoaded("quet");
    public static final boolean QSMELTERY = FabricLoader.getInstance().isModLoaded("qsmeltery");

    public static void set() {
    }
}
