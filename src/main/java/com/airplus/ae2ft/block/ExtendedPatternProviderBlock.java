package com.airplus.ae2ft.block;

import com.airplus.ae2ft.blockentity.ExtendedPatternProviderBlockEntity;
import appeng.block.AEBaseEntityBlock;
import appeng.block.crafting.PatternProviderBlock;
import appeng.block.crafting.PushDirection;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

public class ExtendedPatternProviderBlock<T extends ExtendedPatternProviderBlockEntity> extends AEBaseEntityBlock<T> {
    public ExtendedPatternProviderBlock() {
        super(metalProps().forceSolidOn());
        registerDefaultState(defaultBlockState().setValue(PatternProviderBlock.PUSH_DIRECTION, PushDirection.ALL));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PatternProviderBlock.PUSH_DIRECTION);
    }
}
