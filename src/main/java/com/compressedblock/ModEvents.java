package com.compressedblock;

import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@EventBusSubscriber(modid = CompressedBlockMod.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        // 当实体死亡且实体是末影龙时
        if (event.getEntity() instanceof EnderDragon dragon && !dragon.level().isClientSide) {
            // 在龙的位置生成一个额外掉落的末地之星
            ItemEntity drop = new ItemEntity(
                    dragon.level(),
                    dragon.getX(),
                    dragon.getY(),
                    dragon.getZ(),
                    new ItemStack(ModItems.END_STAR.get())
            );
            event.getDrops().add(drop);
        }
    }
}
