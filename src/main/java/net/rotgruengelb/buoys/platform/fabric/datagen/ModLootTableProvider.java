package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.rotgruengelb.buoys.datagen.BuoyDataGenerator;

public class ModLootTableProvider {
	//? if 1.21.1 {
	/*public static class Fabric extends net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider {
		public Fabric(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registriesFuture) {
			super(output, registriesFuture);
		}

		@Override
		public void generate() {
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.BUOYS) {
				this.dropSelf(block);
			}
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				this.dropSelf(block);
			}
		}
	}
	*///?} else {
	public static class Vanilla extends net.minecraft.data.loot.BlockLootSubProvider {
		public Vanilla(net.minecraft.core.HolderLookup.Provider registries) {
			super(java.util.Set.of(), net.minecraft.world.flag.FeatureFlagSet.of(), registries);
		}

		@Override
		public void generate() {
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.BUOYS) {
				this.dropSelf(block);
			}
			for (net.minecraft.world.level.block.Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				this.dropSelf(block);
			}
		}
	}
	//?}
}
//?}
