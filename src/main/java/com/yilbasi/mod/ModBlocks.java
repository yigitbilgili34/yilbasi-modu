package com.yilbasi.mod;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(YilbasiMod.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(YilbasiMod.MOD_ID);
    public static final List<DeferredItem<BlockItem>> ALL_ITEMS = new ArrayList<>();

    private static DeferredBlock<Block> decor(String name, int light) {
        DeferredBlock<Block> block = BLOCKS.registerBlock(name, DecorBlock::new,
                 props -> props
                        .noCollision()
                        .noOcclusion()
                        .instabreak()
                        .sound(SoundType.GLASS)
                        .lightLevel(state -> light));
        ALL_ITEMS.add(ITEMS.registerSimpleBlockItem(name, block));
        return block;
    }

    public static final DeferredBlock<Block> BULB_STRING_WARM = decor("bulb_string_warm", 12);
    public static final DeferredBlock<Block> BULB_STRING_MULTI = decor("bulb_string_multi", 12);
    public static final DeferredBlock<Block> BULB_STRING_REDWHITE = decor("bulb_string_redwhite", 12);
    public static final DeferredBlock<Block> BULB_STRING_REDBLUE = decor("bulb_string_redblue", 12);
    public static final DeferredBlock<Block> ICICLE_LIGHTS_BLUE = decor("icicle_lights_blue", 11);
    public static final DeferredBlock<Block> ICICLE_LIGHTS_WHITE = decor("icicle_lights_white", 11);
    public static final DeferredBlock<Block> STAR_CURTAIN = decor("star_curtain", 13);
    public static final DeferredBlock<Block> NEON_SNOWFLAKE = decor("neon_snowflake", 12);
    public static final DeferredBlock<Block> NEON_BAUBLE = decor("neon_bauble", 12);
    public static final DeferredBlock<Block> NEON_GIFT = decor("neon_gift", 12);
    public static final DeferredBlock<Block> NEON_CANDY_CANE = decor("neon_candy_cane", 12);
    public static final DeferredBlock<Block> NEON_STAR = decor("neon_star", 12);
    public static final DeferredBlock<Block> SIGN_R1_C1 = decor("sign_r1_c1", 15);
    public static final DeferredBlock<Block> SIGN_R1_C2 = decor("sign_r1_c2", 15);
    public static final DeferredBlock<Block> SIGN_R1_C3 = decor("sign_r1_c3", 15);
    public static final DeferredBlock<Block> SIGN_R1_C4 = decor("sign_r1_c4", 15);
    public static final DeferredBlock<Block> SIGN_R1_C5 = decor("sign_r1_c5", 15);
    public static final DeferredBlock<Block> SIGN_R1_C6 = decor("sign_r1_c6", 15);
    public static final DeferredBlock<Block> SIGN_R1_C7 = decor("sign_r1_c7", 15);
    public static final DeferredBlock<Block> SIGN_R1_C8 = decor("sign_r1_c8", 15);
    public static final DeferredBlock<Block> SIGN_R2_C1 = decor("sign_r2_c1", 15);
    public static final DeferredBlock<Block> SIGN_R2_C2 = decor("sign_r2_c2", 15);
    public static final DeferredBlock<Block> SIGN_R2_C3 = decor("sign_r2_c3", 15);
    public static final DeferredBlock<Block> SIGN_R2_C4 = decor("sign_r2_c4", 15);
    public static final DeferredBlock<Block> SIGN_R2_C5 = decor("sign_r2_c5", 15);
    public static final DeferredBlock<Block> SIGN_R2_C6 = decor("sign_r2_c6", 15);
    public static final DeferredBlock<Block> SIGN_R2_C7 = decor("sign_r2_c7", 15);
    public static final DeferredBlock<Block> SIGN_R2_C8 = decor("sign_r2_c8", 15);
    public static final DeferredBlock<Block> MERRY_CHRISTMAS_SIGN = decor("merry_christmas_sign", 12);
}
