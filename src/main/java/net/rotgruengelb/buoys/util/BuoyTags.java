package net.rotgruengelb.buoys.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.rotgruengelb.buoys.Buoys;

public class BuoyTags {
	public static class Blocks {
		public static final TagKey<Block> BUOYS = createTagKey(Registries.BLOCK, "buoys");
		public static final TagKey<Block> CHAIN_BUOYS = createTagKey(Registries.BLOCK, "chain_buoys");
		public static final TagKey<Block> LIKE_BUOY = createTagKey(Registries.BLOCK, "like_buoy");
	}
	public static class Items {
		public static final TagKey<Item> BUOYS = createTagKey(Registries.ITEM, "buoys");
		public static final TagKey<Item> CHAIN_BUOYS = createTagKey(Registries.ITEM, "chain_buoys");
		public static final TagKey<Item> LIKE_BUOY = createTagKey(Registries.ITEM, "like_buoy");
	}

	private static <Y> TagKey<Y> createTagKey(ResourceKey<? extends net.minecraft.core.Registry<Y>> registryKey, String path) {
		Identifier id = Buoys.id(path);
		return TagKey.create(registryKey, id);
	}

	public static void registerModTags() {
		Buoys.LOGGER.debug("Registering BuoyTags for " + Buoys.MOD_ID);
	}
}
