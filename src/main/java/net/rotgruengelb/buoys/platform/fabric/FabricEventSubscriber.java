package net.rotgruengelb.buoys.platform.fabric;

//? fabric {

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.rotgruengelb.buoys.block.BuoyBlocks;

public class FabricEventSubscriber {

	public static void registerEvents() {
		registerBuoyItems(CreativeModeTabs.COLORED_BLOCKS);
		registerBuoyItems(CreativeModeTabs.FUNCTIONAL_BLOCKS);
	}

	private static void registerBuoyItems(ResourceKey<CreativeModeTab> tab) {
		//? if 1.21.1 {
		/*net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.modifyEntriesEvent(tab).register(entries -> {
			entries.accept(BuoyBlocks.WHITE_BUOY);
			entries.accept(BuoyBlocks.LIGHT_GRAY_BUOY);
			entries.accept(BuoyBlocks.GRAY_BUOY);
			entries.accept(BuoyBlocks.BLACK_BUOY);
			entries.accept(BuoyBlocks.BROWN_BUOY);
			entries.accept(BuoyBlocks.RED_BUOY);
			entries.accept(BuoyBlocks.ORANGE_BUOY);
			entries.accept(BuoyBlocks.YELLOW_BUOY);
			entries.accept(BuoyBlocks.LIME_BUOY);
			entries.accept(BuoyBlocks.GREEN_BUOY);
			entries.accept(BuoyBlocks.CYAN_BUOY);
			entries.accept(BuoyBlocks.LIGHT_BLUE_BUOY);
			entries.accept(BuoyBlocks.BLUE_BUOY);
			entries.accept(BuoyBlocks.PURPLE_BUOY);
			entries.accept(BuoyBlocks.MAGENTA_BUOY);
			entries.accept(BuoyBlocks.PINK_BUOY);

			entries.accept(BuoyBlocks.WHITE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.LIGHT_GRAY_CHAIN_BUOY);
			entries.accept(BuoyBlocks.GRAY_CHAIN_BUOY);
			entries.accept(BuoyBlocks.BLACK_CHAIN_BUOY);
			entries.accept(BuoyBlocks.BROWN_CHAIN_BUOY);
			entries.accept(BuoyBlocks.RED_CHAIN_BUOY);
			entries.accept(BuoyBlocks.ORANGE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.YELLOW_CHAIN_BUOY);
			entries.accept(BuoyBlocks.LIME_CHAIN_BUOY);
			entries.accept(BuoyBlocks.GREEN_CHAIN_BUOY);
			entries.accept(BuoyBlocks.CYAN_CHAIN_BUOY);
			entries.accept(BuoyBlocks.LIGHT_BLUE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.BLUE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.PURPLE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.MAGENTA_CHAIN_BUOY);
			entries.accept(BuoyBlocks.PINK_CHAIN_BUOY);
		});
		*///?} else {
		net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents.modifyOutputEvent(tab).register(entries -> {
			entries.accept(BuoyBlocks.WHITE_BUOY);
			entries.accept(BuoyBlocks.LIGHT_GRAY_BUOY);
			entries.accept(BuoyBlocks.GRAY_BUOY);
			entries.accept(BuoyBlocks.BLACK_BUOY);
			entries.accept(BuoyBlocks.BROWN_BUOY);
			entries.accept(BuoyBlocks.RED_BUOY);
			entries.accept(BuoyBlocks.ORANGE_BUOY);
			entries.accept(BuoyBlocks.YELLOW_BUOY);
			entries.accept(BuoyBlocks.LIME_BUOY);
			entries.accept(BuoyBlocks.GREEN_BUOY);
			entries.accept(BuoyBlocks.CYAN_BUOY);
			entries.accept(BuoyBlocks.LIGHT_BLUE_BUOY);
			entries.accept(BuoyBlocks.BLUE_BUOY);
			entries.accept(BuoyBlocks.PURPLE_BUOY);
			entries.accept(BuoyBlocks.MAGENTA_BUOY);
			entries.accept(BuoyBlocks.PINK_BUOY);

			entries.accept(BuoyBlocks.WHITE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.LIGHT_GRAY_CHAIN_BUOY);
			entries.accept(BuoyBlocks.GRAY_CHAIN_BUOY);
			entries.accept(BuoyBlocks.BLACK_CHAIN_BUOY);
			entries.accept(BuoyBlocks.BROWN_CHAIN_BUOY);
			entries.accept(BuoyBlocks.RED_CHAIN_BUOY);
			entries.accept(BuoyBlocks.ORANGE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.YELLOW_CHAIN_BUOY);
			entries.accept(BuoyBlocks.LIME_CHAIN_BUOY);
			entries.accept(BuoyBlocks.GREEN_CHAIN_BUOY);
			entries.accept(BuoyBlocks.CYAN_CHAIN_BUOY);
			entries.accept(BuoyBlocks.LIGHT_BLUE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.BLUE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.PURPLE_CHAIN_BUOY);
			entries.accept(BuoyBlocks.MAGENTA_CHAIN_BUOY);
			entries.accept(BuoyBlocks.PINK_CHAIN_BUOY);
		});
		//?}
	}
}
//?}
