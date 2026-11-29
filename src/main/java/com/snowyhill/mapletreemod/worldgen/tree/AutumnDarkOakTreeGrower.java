package com.snowyhill.mapletreemod.worldgen.tree;

import com.snowyhill.mapletreemod.worldgen.features.ModFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractMegaTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class AutumnDarkOakTreeGrower extends AbstractMegaTreeGrower { //2×2の幹のためにAbstractMegaTreeGrowerを使用

    @Override
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(
            RandomSource random, boolean hasFlowers) {
        return null;
    }

    @Override
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredMegaFeature(
            RandomSource random) {
        return ModFeatures.AUTUMN_DARK_OAK_TREE_KEY;
    }
}