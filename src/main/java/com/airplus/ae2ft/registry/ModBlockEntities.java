package com.airplus.ae2ft.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.airplus.ae2ft.AE2FrameworkTech;
import com.airplus.ae2ft.blockentity.ExtendedPatternProviderBlockEntity;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, AE2FrameworkTech.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ExtendedPatternProviderBlockEntity>>
        EXTENDED_PATTERN_PROVIDER = BLOCK_ENTITY_TYPES.register(
            "extended_pattern_provider",
            () -> BlockEntityType.Builder.of(
                ExtendedPatternProviderBlockEntity::new,
                ModBlocks.EXTENDED_PATTERN_PROVIDER.get()
            )
            .build(null)
        );
}
