package com.airplus.ae2ft.registry;

import net.neoforged.neoforge.registries.DeferredRegister;
import com.airplus.ae2ft.AE2FrameworkTech;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.world.item.Item;
import com.airplus.ae2ft.item.LambdaCrystalItem;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AE2FrameworkTech.MODID);

    public static final DeferredItem<Item> LAMBDA_CRYSTAL = ITEMS.registerItem(
        "lambda_crystal", LambdaCrystalItem::new, new Item.Properties()
    );

    public static final DeferredItem<Item> LAMBDA_CRYSTAL_DUST = ITEMS.registerSimpleItem(
        "lambda_crystal_dust", new Item.Properties()
    );
}
