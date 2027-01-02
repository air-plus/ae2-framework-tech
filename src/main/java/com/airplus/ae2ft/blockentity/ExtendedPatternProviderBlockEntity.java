package com.airplus.ae2ft.blockentity;

import appeng.blockentity.crafting.PatternProviderBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import com.airplus.ae2ft.registry.ModBlockEntities;

public class ExtendedPatternProviderBlockEntity extends PatternProviderBlockEntity {
    public ExtendedPatternProviderBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.EXTENDED_PATTERN_PROVIDER.get(), pos, state);
    }
}
