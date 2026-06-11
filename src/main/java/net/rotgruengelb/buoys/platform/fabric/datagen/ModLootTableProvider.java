package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.rotgruengelb.buoys.block.BuoyBlocks;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

//? if 1.21.1
//public class ModLootTableProvider extends net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider {
//? if 26.1.2
public class ModLootTableProvider extends LootTableProvider {
	//? if 1.21.1 {
	/*public ModLootTableProvider(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void generate() {
		for (net.minecraft.world.level.block.Block block : BuoyBlocks.BUOYS) {
			this.dropSelf(block);
		}
		for (net.minecraft.world.level.block.Block block : BuoyBlocks.CHAIN_BUOYS) {
			this.dropSelf(block);
		}
	}
}
	*///?} else {
	ModLootTableProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
		super(packOutput, getAllInjectLootTables(), List.of(new LootTableProvider.SubProviderEntry(BlockLootSubProvider::new, LootContextParamSets.BLOCK)), registries);
	}

	private static Set<ResourceKey<LootTable>> getAllInjectLootTables() {
		Set<ResourceKey<LootTable>> injectLootTables = new HashSet<>();
		return injectLootTables;
	}

	public static class BlockLootSubProvider extends net.minecraft.data.loot.BlockLootSubProvider {
		public BlockLootSubProvider(net.minecraft.core.HolderLookup.Provider registries) {
			super(java.util.Set.of(), net.minecraft.world.flag.FeatureFlagSet.of(), registries);
		}

		@Override
		public void generate() {
			for (net.minecraft.world.level.block.Block block : BuoyBlocks.BUOYS) {
				this.dropSelf(block);
			}
			for (net.minecraft.world.level.block.Block block : BuoyBlocks.CHAIN_BUOYS) {
				this.dropSelf(block);
			}
		}
	}
}
//?}
//?}
