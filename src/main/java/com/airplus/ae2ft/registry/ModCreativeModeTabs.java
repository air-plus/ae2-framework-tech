package com.airplus.ae2ft.registry;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;
import com.airplus.ae2ft.AE2FrameworkTech;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.network.chat.Component;

public final class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AE2FrameworkTech.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB =
        CREATIVE_MODE_TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.ae2ft.main"))
            .icon(() -> ModItems.LAMBDA_CRYSTAL.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                // 方块
                output.accept(ModBlocks.EXTENDED_PATTERN_PROVIDER);

                // 物品
                output.accept(ModItems.LAMBDA_CRYSTAL);
                output.accept(ModItems.LAMBDA_CRYSTAL_DUST);
            })
            .build()
        );
}
