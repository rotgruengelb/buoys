package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.rotgruengelb.buoys.Buoys;
import net.rotgruengelb.buoys.block.BuoyBlock;
import net.rotgruengelb.buoys.block.BuoyBlocks;
import org.jetbrains.annotations.NotNull;

//? if 1.21.1
//import net.minecraft.data.PackOutput;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

	public static List<Item> DYES = List.of(Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE, Items.CYAN_DYE, Items.GRAY_DYE, Items.GREEN_DYE, Items.LIGHT_BLUE_DYE, Items.LIGHT_GRAY_DYE, Items.LIME_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.PINK_DYE, Items.PURPLE_DYE, Items.RED_DYE, Items.YELLOW_DYE, Items.WHITE_DYE);

	private final CompletableFuture<HolderLookup.Provider> registriesFuture;

	public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
		this.registriesFuture = registriesFuture;
	}


	//? if 1.21.1 {
	/*@Override
	public void buildRecipes(RecipeOutput recipeOutput) {
		IntRecipeProvider provider = new IntRecipeProvider(this.output, this.registriesFuture);
		provider.buildRecipes(recipeOutput);
	}
	*///? } else {
	@Override
	protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
		return new IntRecipeProvider(provider, recipeOutput);
	}
	//? }


	@Override
	public @NotNull String getName() {
		return Buoys.MOD_ID + ":recipe_provider";
	}

	static class IntRecipeProvider extends RecipeProvider {

		//? if 1.21.1 {
		/*public IntRecipeProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture) {
			super(packOutput, completableFuture);
		}

		@Override
		public void buildRecipes(RecipeOutput recipeOutput) {
			List<Item> buoyItems = BuoyBlocks.BUOYS.stream().map(Block::asItem).toList();
			List<Item> chainBuoyItems = BuoyBlocks.CHAIN_BUOYS.stream().map(Block::asItem).toList();
			colorBlockWithDye(recipeOutput, DYES, buoyItems, "buoy");
			colorBlockWithDye(recipeOutput, DYES, chainBuoyItems, "chain_buoy");
			offerBuoyRecipes(recipeOutput, DYES, buoyItems);
			offerChainBuoyRecipes(recipeOutput, DYES, chainBuoyItems);
		}
		*///? } else {
		protected IntRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
			super(provider, recipeOutput);
		}

		@Override
		public void buildRecipes() {
			List<Item> buoyItems = BuoyBlocks.BUOYS.stream().map(Block::asItem).toList();
			List<Item> chainBuoyItems = BuoyBlocks.CHAIN_BUOYS.stream().map(Block::asItem).toList();
			HolderGetter<Item> items = this.registries.lookupOrThrow(net.minecraft.core.registries.Registries.ITEM);
			offerDyeableRecipesImpl(items, this.output, DYES, buoyItems, "buoy");
			offerDyeableRecipesImpl(items, this.output, DYES, chainBuoyItems, "chain_buoy");
			offerBuoyRecipes(items, this.output, DYES, buoyItems);
			offerChainBuoyRecipes(items, this.output, DYES, chainBuoyItems);
		}
		//? }

		//? if 1.21.1 {
		/*private void offerBuoyRecipes(RecipeOutput exporter, List<Item> dyes, List<Item> buoys) {
			for (int i = 0; i < dyes.size(); i++) {
				ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, buoys.get(i), 2)
						.pattern(" . ")
						.pattern("__O")
						.pattern("__O")
						.define('_', ItemTags.WOODEN_SLABS)
						.define('O', dyes.get(i))
						.define('.', Items.IRON_NUGGET)
						.group("buoy")
						.unlockedBy("in_water", insideOf(Blocks.WATER))
						.save(exporter);
			}
		}

		private void offerChainBuoyRecipes(RecipeOutput exporter, List<Item> dyes, List<Item> chainBuoys) {
			for (int i = 0; i < dyes.size(); i++) {
				ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, chainBuoys.get(i), 4)
						.pattern("-_O")
						.pattern(" _O")
						.define('_', ItemTags.WOODEN_SLABS)
						.define('O', dyes.get(i))
						.define('-', ConventionalItemTags.CHAINS)
						.group("chain_buoy")
						.unlockedBy("in_water", insideOf(Blocks.WATER))
						.save(exporter);
			}
		}
		*///? } else {
		private void offerBuoyRecipes(HolderGetter<Item> items, RecipeOutput exporter, List<Item> dyes, List<Item> buoys) {
			for (int i = 0; i < dyes.size(); i++) {
				ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, buoys.get(i), 2)
						.pattern(" . ")
						.pattern("__O")
						.pattern("__O")
						.define('_', ItemTags.WOODEN_SLABS)
						.define('O', dyes.get(i))
						.define('.', Items.IRON_NUGGET)
						.group("buoy")
						.unlockedBy("in_water", insideOf(Blocks.WATER))
						.save(exporter);
			}
		}

		private void offerChainBuoyRecipes(HolderGetter<Item> items, RecipeOutput exporter, List<Item> dyes, List<Item> chainBuoys) {
			for (int i = 0; i < dyes.size(); i++) {
				ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, chainBuoys.get(i), 4)
						.pattern("-_O")
						.pattern(" _O")
						.define('_', ItemTags.WOODEN_SLABS)
						.define('O', dyes.get(i))
						.define('-', ConventionalItemTags.CHAINS)
						.group("chain_buoy")
						.unlockedBy("in_water", insideOf(Blocks.WATER))
						.save(exporter);
			}
		}
		//? }

		//? if 26.1.2 {
		private void offerDyeableRecipesImpl(HolderGetter<Item> items, RecipeOutput exporter, List<Item> dyes, List<Item> dyeables, String group) {
			for (int i = 0; i < dyes.size(); i++) {
				Item dye = dyes.get(i);
				Item dyeable = dyeables.get(i);
				Item[] others = dyeables.stream().filter(d -> !d.equals(dyeable)).toArray(Item[]::new);
				ShapelessRecipeBuilder.shapeless(items, RecipeCategory.BUILDING_BLOCKS, dyeable)
						.requires(dye)
						.requires(Ingredient.of(others))
						.group(group)
						.unlockedBy("has_needed_dye", has(dye))
						.save(exporter, "dye_" + getItemName(dyeable));
			}
		}
		//?}
	}
}
//?}
