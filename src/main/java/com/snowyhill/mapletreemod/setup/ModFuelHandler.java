package com.snowyhill.mapletreemod.setup;

import com.snowyhill.mapletreemod.MapleTreeMod;
import com.snowyhill.mapletreemod.block.ModLeafLitterBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = MapleTreeMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class ModFuelHandler {

    @SubscribeEvent
    public static void onFuelBurnTime(FurnaceFuelBurnTimeEvent event) {
        if (event.getItemStack().getItem() instanceof BlockItem blockItem
                && blockItem.getBlock() instanceof ModLeafLitterBlock) {
            event.setBurnTime(100);
        }
    }
}