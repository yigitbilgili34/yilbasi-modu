package com.yilbasi.mod;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, YilbasiMod.MOD_ID);

    public static final Supplier<CreativeModeTab> MAIN = TABS.register("yilbasi", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.yilbasi"))
            .icon(() -> new ItemStack(ModBlocks.NEON_STAR.get()))
            .displayItems((params, output) -> {
                ModBlocks.ALL_ITEMS.forEach(item -> output.accept(item.get()));
            })
            .build());
}
