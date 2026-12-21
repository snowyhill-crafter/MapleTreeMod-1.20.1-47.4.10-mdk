package com.snowyhill.mapletreemod.worldgen.biome;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class ModOverworldRegion extends Region {
    public ModOverworldRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry,
                          Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {

        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        // カエデの森
        new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.COOL)
                .humidity(ParameterUtils.Humidity.NEUTRAL, ParameterUtils.Humidity.WET)
                .continentalness(
                        ParameterUtils.Continentalness.MID_INLAND,
                        ParameterUtils.Continentalness.FAR_INLAND
                )
                .erosion(
                        ParameterUtils.Erosion.EROSION_2,
                        ParameterUtils.Erosion.EROSION_3,
                        ParameterUtils.Erosion.EROSION_4
                )
                .depth(
                        ParameterUtils.Depth.SURFACE,
                        ParameterUtils.Depth.FLOOR
                )//バイオームの縦の重なり対策
                .build()
                .forEach(point -> builder.add(point, ModBiomes.MAPLE_FOREST));

        // 秋シラカバの森
        new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.COOL)
                .humidity(ParameterUtils.Humidity.NEUTRAL)
                .continentalness(
                        ParameterUtils.Continentalness.MID_INLAND,
                        ParameterUtils.Continentalness.FAR_INLAND
                )
                .erosion(
                        ParameterUtils.Erosion.EROSION_2,
                        ParameterUtils.Erosion.EROSION_3,
                        ParameterUtils.Erosion.EROSION_4
                )
                .depth(
                        ParameterUtils.Depth.SURFACE,
                        ParameterUtils.Depth.FLOOR
                )//バイオームの縦の重なり対策
                .build()
                .forEach(point -> builder.add(point, ModBiomes.AUTUMN_BIRCH_FOREST));
//秋めくオークの森
        new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.COOL)
                .humidity(ParameterUtils.Humidity.NEUTRAL, ParameterUtils.Humidity.WET)
                .continentalness(ParameterUtils.Continentalness.NEAR_INLAND)
                .erosion(
                        ParameterUtils.Erosion.EROSION_2,
                        ParameterUtils.Erosion.EROSION_3,
                        ParameterUtils.Erosion.EROSION_4,
                        ParameterUtils.Erosion.EROSION_5
                )
                .depth(
                        ParameterUtils.Depth.SURFACE,
                        ParameterUtils.Depth.FLOOR
                )//バイオームの縦の重なり対策
                .build()
                .forEach(point -> builder.add(point, ModBiomes.AUTUMN_OAK_FOREST));

        // 中～遠内陸：既存のカエデ・秋シラカバと重ならない平坦寄りの地形
        new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.COOL)
                .humidity(ParameterUtils.Humidity.NEUTRAL, ParameterUtils.Humidity.WET)
                .continentalness(
                        ParameterUtils.Continentalness.MID_INLAND,
                        ParameterUtils.Continentalness.FAR_INLAND
                )
                .erosion(ParameterUtils.Erosion.EROSION_5)
                .depth(
                        ParameterUtils.Depth.SURFACE,
                        ParameterUtils.Depth.FLOOR
                )//バイオームの縦の重なり対策
                .build()
                .forEach(point -> builder.add(point, ModBiomes.AUTUMN_OAK_FOREST));


    // 秋めく暗い森
new ParameterUtils.ParameterPointListBuilder()
        .temperature(ParameterUtils.Temperature.COOL)
        .humidity(ParameterUtils.Humidity.HUMID)
        .continentalness(
            ParameterUtils.Continentalness.NEAR_INLAND,
            ParameterUtils.Continentalness.MID_INLAND,
            ParameterUtils.Continentalness.FAR_INLAND
            )
        .erosion(
            ParameterUtils.Erosion.EROSION_2,
            ParameterUtils.Erosion.EROSION_3,
            ParameterUtils.Erosion.EROSION_4,
            ParameterUtils.Erosion.EROSION_5
            )
        .depth(
                ParameterUtils.Depth.SURFACE,
                ParameterUtils.Depth.FLOOR
        )//バイオームの縦の重なり対策
        .build()
        .forEach(point -> builder.add(
    point, ModBiomes.AUTUMN_DARK_FOREST));
        // バイオームの生成条件をTerraBlenderに反映
        builder.build().forEach(mapper);
    }

}

