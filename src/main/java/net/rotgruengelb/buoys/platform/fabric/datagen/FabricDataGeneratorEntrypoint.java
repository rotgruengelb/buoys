package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric {
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
//? != 1.19.2 {
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//?}

public class FabricDataGeneratorEntrypoint implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator generator) {
		//? != 1.19.2 {
		final FabricDataGenerator.Pack pack = generator.createPack();
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModLanguageProvider::new);
		pack.addProvider((FabricPackOutput output) -> ModModelProvider.create(output));
		//? if 1.21.1 {
		/*pack.addProvider((FabricPackOutput output) -> new ModBlockTagProvider.Fabric(output, generator.getRegistries()));
		pack.addProvider((FabricPackOutput output) -> new ModItemTagProvider.Fabric(output, generator.getRegistries()));
		pack.addProvider((FabricPackOutput output) -> new ModLootTableProvider.Fabric(output, generator.getRegistries()));
		 *///?}
		//?}
	}

}
//?}
