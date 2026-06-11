package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.rotgruengelb.buoys.block.BuoyBlocks;
import net.rotgruengelb.buoys.util.BuoyTags;

import java.util.List;

public class ModLanguageProvider extends net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider {
	public ModLanguageProvider(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void generateTranslations(net.minecraft.core.HolderLookup.Provider wrapperLookup, TranslationBuilder translationBuilder) {
		for (net.minecraft.world.level.block.Block block : BuoyBlocks.BUOYS) {
			translationBuilder.add(block, convertSnakeToTitle(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block).getPath()));
		}
		for (net.minecraft.world.level.block.Block block : BuoyBlocks.CHAIN_BUOYS) {
			translationBuilder.add(block, convertSnakeToTitle(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block).getPath()));
		}

		for (net.minecraft.tags.TagKey<?> tag : List.of(BuoyTags.Items.BUOYS, BuoyTags.Items.CHAIN_BUOYS, BuoyTags.Items.LIKE_BUOY, BuoyTags.Blocks.BUOYS, BuoyTags.Blocks.CHAIN_BUOYS, BuoyTags.Blocks.LIKE_BUOY)) {
			String path = String.valueOf(tag);
			int slash = path.lastIndexOf('/');
			if (slash >= 0 && slash < path.length() - 1) {
				path = path.substring(slash + 1);
			}
			translationBuilder.add(tag, convertSnakeToTitle(path));
		}
	}

	private static String convertSnakeToTitle(String snake) {
		String[] words = snake.split("_");
		StringBuilder title = new StringBuilder();
		for (String word : words) {
			if (!word.isEmpty()) {
				title.append(Character.toUpperCase(word.charAt(0)))
						.append(word.substring(1).toLowerCase())
						.append(" ");
			}
		}
		return title.toString().trim();
	}
}
//?}
