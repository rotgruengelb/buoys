package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.rotgruengelb.buoys.datagen.BuoyDataGenerator;
import net.rotgruengelb.buoys.util.BuoyTags;

public class ModBlockTagProvider {
	//? if 1.21.1 {
	/*public static class Fabric extends net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.BlockTagProvider {
		public Fabric(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registriesFuture) {
			super(output, registriesFuture);
		}

		@Override
		protected void addTags(net.minecraft.core.HolderLookup.Provider wrapperLookup) {
			var buysTagBuilder = this.getOrCreateTagBuilder(BuoyTags.Blocks.BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.BUOYS) {
				buysTagBuilder.add(block);
			}

			var chainBuysTagBuilder = this.getOrCreateTagBuilder(BuoyTags.Blocks.CHAIN_BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				chainBuysTagBuilder.add(block);
			}

			this.getOrCreateTagBuilder(BuoyTags.Blocks.LIKE_BUOY)
					.addTag(BuoyTags.Blocks.BUOYS)
					.addTag(BuoyTags.Blocks.CHAIN_BUOYS);
		}
	}
	*///?} else {
	public static class Vanilla extends net.minecraft.data.tags.IntrinsicHolderTagsProvider<net.minecraft.world.level.block.Block> {
		public Vanilla(net.minecraft.data.PackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookupProvider) {
			super(output, net.minecraft.core.registries.Registries.BLOCK, lookupProvider, block -> block.builtInRegistryHolder().key());
		}

		@Override
		protected void addTags(net.minecraft.core.HolderLookup.Provider wrapperLookup) {
			var buysTagBuilder = this.tag(BuoyTags.Blocks.BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.BUOYS) {
				buysTagBuilder.add(block);
			}

			var chainBuysTagBuilder = this.tag(BuoyTags.Blocks.CHAIN_BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				chainBuysTagBuilder.add(block);
			}

			this.tag(BuoyTags.Blocks.LIKE_BUOY)
					.addTag(BuoyTags.Blocks.BUOYS)
					.addTag(BuoyTags.Blocks.CHAIN_BUOYS);
		}
	}
	//?}
}
//?}
