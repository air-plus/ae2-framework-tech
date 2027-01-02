package com.airplus.ae2ft.registry;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.airplus.ae2ft.AE2FrameworkTech;
import com.airplus.ae2ft.block.ExtendedPatternProviderBlock;
import com.airplus.ae2ft.blockentity.ExtendedPatternProviderBlockEntity;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AE2FrameworkTech.MODID);

    public static final DeferredBlock<ExtendedPatternProviderBlock<ExtendedPatternProviderBlockEntity>>
        EXTENDED_PATTERN_PROVIDER = BLOCKS.register("extended_pattern_provider", ExtendedPatternProviderBlock::new);
}
