package com.yilbasi.mod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(YilbasiMod.MOD_ID)
public class YilbasiMod {
    public static final String MOD_ID = "yilbasi";

    public YilbasiMod(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModBlocks.ITEMS.register(modBus);
        ModTabs.TABS.register(modBus);
    }
}
