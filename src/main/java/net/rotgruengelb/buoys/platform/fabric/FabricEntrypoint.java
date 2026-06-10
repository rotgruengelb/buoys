package net.rotgruengelb.buoys.platform.fabric;

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ModInitializer;
import net.rotgruengelb.buoys.Buoys;
import net.rotgruengelb.buoys.block.BuoyBlocks;

@Entrypoint("main")
public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		Buoys.onInitialize();
		BuoyBlocks.registerModBlocks();
		BuoyBlocks.registerModItems();
		FabricEventSubscriber.registerEvents();
	}
}
