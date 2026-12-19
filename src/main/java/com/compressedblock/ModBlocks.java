package com.compressedblock;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CompressedBlockMod.MOD_ID);

    private static final List<DeferredBlock<Block>> ALL_BLOCKS = new ArrayList<>();

    static {
        for (int level = 1; level <= 5; level++) {
            final int i = level;
            // 压缩铁块
            ALL_BLOCKS.add(registerCompressed("iron", i, MapColor.METAL, 5.0F, 6.0F));
            // 压缩金块
            ALL_BLOCKS.add(registerCompressed("gold", i, MapColor.GOLD, 3.0F, 6.0F));
            // 压缩钻石块
            ALL_BLOCKS.add(registerCompressed("diamond", i, MapColor.DIAMOND, 5.0F, 12.0F));
        }
    }

    private static DeferredBlock<Block> registerCompressed(String material, int level, MapColor color,
                                                           float destroyTime, float explosionResistance) {
        String name = "compressed_" + material + "_" + level + "x";
        return BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of()
                .mapColor(color)
                .requiresCorrectToolForDrops()
                .strength(destroyTime * level, explosionResistance * level)
                .sound(SoundType.METAL)));
    }

    /** 按 iron/gold/diamond 与 1x~5x 顺序返回全部 15 个压缩方块。 */
    public static List<DeferredBlock<Block>> allBlocks() {
        return Collections.unmodifiableList(ALL_BLOCKS);
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
