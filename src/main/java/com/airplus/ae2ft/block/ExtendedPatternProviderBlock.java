package com.airplus.ae2ft.block;

import com.airplus.ae2ft.blockentity.ExtendedPatternProviderBlockEntity;
import appeng.block.AEBaseEntityBlock;
import appeng.block.crafting.PatternProviderBlock;
import appeng.block.crafting.PushDirection;

public class ExtendedPatternProviderBlock<T extends ExtendedPatternProviderBlockEntity> extends AEBaseEntityBlock<T> {
    public ExtendedPatternProviderBlock() {
        super(metalProps().forceSolidOn());
        registerDefaultState(defaultBlockState().setValue(PatternProviderBlock.PUSH_DIRECTION, PushDirection.ALL));
    }
}
