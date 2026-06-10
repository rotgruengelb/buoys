package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.rotgruengelb.buoys.datagen.BuoyDataGenerator;
import net.rotgruengelb.buoys.util.BuoyTags;

public class ModItemTagProvider {
	//? if 1.21.1 {
	/*public static class Fabric extends net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.ItemTagProvider {
		public Fabric(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registriesFuture) {
			super(output, registriesFuture);
		}

		@Override
		protected void addTags(net.minecraft.core.HolderLookup.Provider wrapperLookup) {
			var buysTagBuilder = this.getOrCreateTagBuilder(BuoyTags.Items.BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.BUOYS) {
				buysTagBuilder.add(block.asItem());
			}

			var chainBuysTagBuilder = this.getOrCreateTagBuilder(BuoyTags.Items.CHAIN_BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				chainBuysTagBuilder.add(block.asItem());
			}
		}
	}
	*///?} else {
	public static class Vanilla extends net.minecraft.data.tags.IntrinsicHolderTagsProvider<net.minecraft.world.item.Item> {
		public Vanilla(net.minecraft.data.PackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookupProvider) {
			super(output, net.minecraft.core.registries.Registries.ITEM, lookupProvider, item -> item.builtInRegistryHolder().key());
		}

		@Override
		protected void addTags(net.minecraft.core.HolderLookup.Provider wrapperLookup) {
			var buysTagBuilder = this.tag(BuoyTags.Items.BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.BUOYS) {
				buysTagBuilder.add(block.asItem());
			}

			var chainBuysTagBuilder = this.tag(BuoyTags.Items.CHAIN_BUOYS);
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				chainBuysTagBuilder.add(block.asItem());
			}
		}
	}
	//?}
}
//?}
