package com.compressedblock;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CompressedBlockMod.MOD_ID);

    // 击杀末影龙掉落的末地之星
    public static final DeferredItem<Item> END_STAR = ITEMS.registerSimpleItem("end_star", new Item.Properties().rarity(Rarity.RARE));

    static {
        // 为所有注册的 15 个压缩方块生成 BlockItem，物品注册名与方块注册名一致
        ModBlocks.allBlocks().forEach(block ->
                ITEMS.register(block.getId().getPath(),
                        () -> new BlockItem(block.get(), new Item.Properties())));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
