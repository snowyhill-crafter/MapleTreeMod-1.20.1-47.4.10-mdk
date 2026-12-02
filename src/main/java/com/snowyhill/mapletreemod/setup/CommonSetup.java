package com.snowyhill.mapletreemod.setup;


import com.snowyhill.mapletreemod.registry.ModBlocks;
import com.snowyhill.mapletreemod.registry.ModItems;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonSetup {

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            FlowerPotBlock pot = (FlowerPotBlock) Blocks.FLOWER_POT;
            pot.addPlant(ModBlocks.MAPLE_RED_SAPLING.getId(), ModBlocks.POTTED_MAPLE_RED_SAPLING);
            pot.addPlant(ModBlocks.MAPLE_ORANGE_SAPLING.getId(), ModBlocks.POTTED_MAPLE_ORANGE_SAPLING);
            pot.addPlant(ModBlocks.MAPLE_YELLOW_SAPLING.getId(), ModBlocks.POTTED_MAPLE_YELLOW_SAPLING);
            pot.addPlant(ModBlocks.AUTUMN_BIRCH_SAPLING.getId(), ModBlocks.POTTED_AUTUMN_BIRCH_SAPLING);
            pot.addPlant(ModBlocks.AUTUMN_OAK_SAPLING.getId(), ModBlocks.POTTED_AUTUMN_OAK_SAPLING);
            pot.addPlant(ModBlocks.AUTUMN_DARK_OAK_SAPLING.getId(), ModBlocks.POTTED_AUTUMN_DARK_OAK_SAPLING);

            // 苗木：30%
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_RED_SAPLING_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_ORANGE_SAPLING_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_YELLOW_SAPLING_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_BIRCH_SAPLING_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_OAK_SAPLING_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_DARK_OAK_SAPLING_ITEM.get(), 0.30F);

            // 葉ブロック：30%
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_RED_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_ORANGE_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_YELLOW_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_BIRCH_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_OAK_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_DARK_OAK_LEAVES_ITEM.get(), 0.30F);

            // 落ち葉：30%
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_RED_LEAF_LITTER_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_ORANGE_LEAF_LITTER_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_YELLOW_LEAF_LITTER_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_BIRCH_LEAF_LITTER_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_OAK_LEAF_LITTER_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.AUTUMN_DARK_OAK_LEAF_LITTER_ITEM.get(), 0.30F);

            // 食品
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_PANCAKE_ITEM.get(), 1.0F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_TAFFY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MAPLE_COOKIE.get(), 0.85F);
        });
    }
}