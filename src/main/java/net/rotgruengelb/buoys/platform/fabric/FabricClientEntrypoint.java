package net.rotgruengelb.buoys.platform.fabric;

//? fabric {

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ClientModInitializer;
import net.rotgruengelb.buoys.Buoys;
import net.rotgruengelb.buoys.block.BuoyBlocks;
import net.rotgruengelb.buoys.datagen.BuoyDataGenerator;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		Buoys.onInitializeClient();
		BuoyDataGenerator.createDatagenLists();
		//? if 1.21.1 {
		/*net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap.INSTANCE.putBlocks(net.minecraft.client.renderer.RenderType.cutout(), BuoyBlocks.CHAIN_BUOYS.toArray(new net.minecraft.world.level.block.Block[0]));
		*///?}
	}
}
//?}
