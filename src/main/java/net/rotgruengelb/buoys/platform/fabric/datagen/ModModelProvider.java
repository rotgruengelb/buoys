package net.rotgruengelb.buoys.platform.fabric.datagen;

//? fabric && != 1.19.2 {

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.rotgruengelb.buoys.Buoys;
import net.rotgruengelb.buoys.datagen.BuoyDataGenerator;
import net.rotgruengelb.buoys.util.BuoyProperties;
import net.rotgruengelb.buoys.util.BuoyProperties.ChainBuoyState;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class ModModelProvider {
	//? if 1.21.1 {
	/*public static Fabric create(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output) {
		return new Fabric(output);
	}
	*///?} else {
	public static Fabric create(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output) {
		return new Fabric(output);
	}
	//?}

	//? if 1.21.1 {
	/*public static net.minecraft.data.models.model.TextureMapping buoyTexture(Block block) {
		Identifier identifier = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block);
		identifier = Identifier.fromNamespaceAndPath(identifier.getNamespace(), identifier.getPath()
				.replace("chain_", "")).withPrefix("block/");
		Buoys.LOGGER.info("Chain Buoy texture: {}", identifier);
		return net.minecraft.data.models.model.TextureMapping.defaultTexture(identifier);
	}
	*///?} else {
	public static net.minecraft.client.data.models.model.TextureMapping buoyTexture(Block block) {
		Identifier identifier = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block);
		identifier = Identifier.fromNamespaceAndPath(identifier.getNamespace(), identifier.getPath()
				.replace("chain_", "")).withPrefix("block/");
		Buoys.LOGGER.info("Chain Buoy texture: {}", identifier);
		return net.minecraft.client.data.models.model.TextureMapping.defaultTexture(new net.minecraft.client.resources.model.sprite.Material(identifier));
	}
	//?}

	//? if 1.21.1 {
	/*public static class Fabric extends net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider {
		public static final net.minecraft.data.models.model.TexturedModel.Provider BUOY = net.minecraft.data.models.model.TexturedModel.createDefault(
				net.minecraft.data.models.model.TextureMapping::defaultTexture,
				block("buoy", net.minecraft.data.models.model.TextureSlot.TEXTURE));
		public static final net.minecraft.data.models.model.TexturedModel.Provider CHAIN_BUOY = net.minecraft.data.models.model.TexturedModel.createDefault(
				ModModelProvider::buoyTexture,
				block("chain_buoy", net.minecraft.data.models.model.TextureSlot.TEXTURE));
		public static final net.minecraft.data.models.model.TexturedModel.Provider CHAIN_BUOY_STRAIGHT_CHAIN = net.minecraft.data.models.model.TexturedModel.createDefault(
				net.minecraft.data.models.model.TextureMapping::defaultTexture,
				block("chain_buoy_straight_chain", "_straight_chain"));
		public static final net.minecraft.data.models.model.TexturedModel.Provider CHAIN_BUOY_DIAGONAL_CHAIN = net.minecraft.data.models.model.TexturedModel.createDefault(
				net.minecraft.data.models.model.TextureMapping::defaultTexture,
				block("chain_buoy_diagonal_chain", "_diagonal_chain"));

		public Fabric(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output) {
			super(output);
		}

		private static net.minecraft.data.models.model.ModelTemplate block(String parent, net.minecraft.data.models.model.TextureSlot... requiredTextureKeys) {
			return new net.minecraft.data.models.model.ModelTemplate(Optional.of(Buoys.id("block/" + parent)), Optional.empty(), requiredTextureKeys);
		}

		private static net.minecraft.data.models.model.ModelTemplate block(String parent, String variant, net.minecraft.data.models.model.TextureSlot... requiredTextureKeys) {
			return new net.minecraft.data.models.model.ModelTemplate(Optional.of(Buoys.id("block/" + parent)), Optional.of(variant), requiredTextureKeys);
		}

		public static net.minecraft.data.models.blockstates.MultiPartGenerator createChainBuoyBlockState(Block block, Identifier baseModelId, Identifier chainStraightModelId, Identifier chainDiagonalModelId, @Nullable Identifier buoyTopModelId) {
			return net.minecraft.data.models.blockstates.MultiPartGenerator.multiPart(block)
					.with(net.minecraft.data.models.blockstates.Condition.condition()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.UPPER),
							net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, getOrAir(buoyTopModelId)))
					.with(net.minecraft.data.models.blockstates.Condition.condition()
									.negatedTerm(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.UPPER),
							net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, baseModelId))
					.with(net.minecraft.data.models.blockstates.Condition.condition()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_N),
							net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, chainStraightModelId))
					.with(net.minecraft.data.models.blockstates.Condition.condition()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_E),
							net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, chainStraightModelId)
									.with(net.minecraft.data.models.blockstates.VariantProperties.Y_ROT, net.minecraft.data.models.blockstates.VariantProperties.Rotation.R90))
					.with(net.minecraft.data.models.blockstates.Condition.condition()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_SW),
							net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, chainDiagonalModelId))
					.with(net.minecraft.data.models.blockstates.Condition.condition()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_SE),
							net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, chainDiagonalModelId)
									.with(net.minecraft.data.models.blockstates.VariantProperties.Y_ROT, net.minecraft.data.models.blockstates.VariantProperties.Rotation.R90));
		}

		public static net.minecraft.data.models.blockstates.MultiVariantGenerator createBuoyBlockState(Block block, Identifier buoyModelId, @Nullable Identifier buoyTopModelId) {
			return net.minecraft.data.models.blockstates.MultiVariantGenerator.multiVariant(block)
					.with(net.minecraft.data.models.blockstates.PropertyDispatch.property(BlockStateProperties.DOUBLE_BLOCK_HALF)
							.select(DoubleBlockHalf.LOWER, net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, buoyModelId))
							.select(DoubleBlockHalf.UPPER, net.minecraft.data.models.blockstates.Variant.variant()
									.with(net.minecraft.data.models.blockstates.VariantProperties.MODEL, getOrAir(buoyTopModelId))));
		}

		public static Identifier getOrAir(Identifier id) {
			return id == null ? Identifier.fromNamespaceAndPath("minecraft", "block/air") : id;
		}

		@Override
		public void generateBlockStateModels(net.minecraft.data.models.BlockModelGenerators generator) {
			for (Block block : BuoyDataGenerator.BUOYS) {
				generator.blockStateOutput.accept(createBuoyBlockState(block, BUOY.create(block, generator.modelOutput), null));
			}
			for (Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				generator.blockStateOutput.accept(createChainBuoyBlockState(block,
						CHAIN_BUOY.create(block, generator.modelOutput),
						CHAIN_BUOY_STRAIGHT_CHAIN.create(block, generator.modelOutput),
						CHAIN_BUOY_DIAGONAL_CHAIN.create(block, generator.modelOutput),
						null));
			}
		}

		@Override
		public void generateItemModels(net.minecraft.data.models.ItemModelGenerators itemModelGenerators) {
		}
	}
	*///?} else {
	public static class Fabric extends net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider {
		public static final net.minecraft.client.data.models.model.TexturedModel.Provider BUOY = net.minecraft.client.data.models.model.TexturedModel.createDefault(
				block -> net.minecraft.client.data.models.model.TextureMapping.defaultTexture(new net.minecraft.client.resources.model.sprite.Material(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block).withPrefix("block/"))),
				blockModel("buoy", net.minecraft.client.data.models.model.TextureSlot.TEXTURE));
		public static final net.minecraft.client.data.models.model.TexturedModel.Provider CHAIN_BUOY = net.minecraft.client.data.models.model.TexturedModel.createDefault(
				ModModelProvider::buoyTexture,
				blockModel("chain_buoy", net.minecraft.client.data.models.model.TextureSlot.TEXTURE));
		public static final net.minecraft.client.data.models.model.TexturedModel.Provider CHAIN_BUOY_STRAIGHT_CHAIN = net.minecraft.client.data.models.model.TexturedModel.createDefault(
				block -> net.minecraft.client.data.models.model.TextureMapping.defaultTexture(new net.minecraft.client.resources.model.sprite.Material(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block).withPrefix("block/"))),
				blockModel("chain_buoy_straight_chain", "_straight_chain"));
		public static final net.minecraft.client.data.models.model.TexturedModel.Provider CHAIN_BUOY_DIAGONAL_CHAIN = net.minecraft.client.data.models.model.TexturedModel.createDefault(
				block -> net.minecraft.client.data.models.model.TextureMapping.defaultTexture(new net.minecraft.client.resources.model.sprite.Material(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block).withPrefix("block/"))),
				blockModel("chain_buoy_diagonal_chain", "_diagonal_chain"));

		public Fabric(net.fabricmc.fabric.api.datagen.v1.FabricPackOutput output) {
			super(output);
		}

		private static net.minecraft.client.data.models.model.ModelTemplate blockModel(String parent, net.minecraft.client.data.models.model.TextureSlot... requiredTextureKeys) {
			return new net.minecraft.client.data.models.model.ModelTemplate(Optional.of(Buoys.id("block/" + parent)), Optional.empty(), requiredTextureKeys);
		}

		private static net.minecraft.client.data.models.model.ModelTemplate blockModel(String parent, String variant, net.minecraft.client.data.models.model.TextureSlot... requiredTextureKeys) {
			return new net.minecraft.client.data.models.model.ModelTemplate(Optional.of(Buoys.id("block/" + parent)), Optional.of(variant), requiredTextureKeys);
		}

		public static Identifier getOrAir(Identifier id) {
			return id == null ? Identifier.fromNamespaceAndPath("minecraft", "block/air") : id;
		}

		private static com.mojang.math.Quadrant yRot90() {
			return com.mojang.math.Quadrant.R90;
		}

		public static net.minecraft.client.data.models.blockstates.MultiPartGenerator createChainBuoyBlockState(Block block, Identifier baseModelId, Identifier chainStraightModelId, Identifier chainDiagonalModelId, @Nullable Identifier buoyTopModelId) {
			return net.minecraft.client.data.models.blockstates.MultiPartGenerator.multiPart(block)
					.with(new net.minecraft.client.data.models.blockstates.ConditionBuilder()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.UPPER),
							new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(getOrAir(buoyTopModelId)))))
					.with(new net.minecraft.client.data.models.blockstates.ConditionBuilder()
									.negatedTerm(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.UPPER),
							new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(baseModelId))))
					.with(new net.minecraft.client.data.models.blockstates.ConditionBuilder()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_N),
							new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(chainStraightModelId))))
					.with(new net.minecraft.client.data.models.blockstates.ConditionBuilder()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_E),
							new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(chainStraightModelId).withYRot(yRot90()))))
					.with(new net.minecraft.client.data.models.blockstates.ConditionBuilder()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_SW),
							new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(chainDiagonalModelId))))
					.with(new net.minecraft.client.data.models.blockstates.ConditionBuilder()
									.term(BuoyProperties.CHAIN_BUOY_STATE, ChainBuoyState.LOWER_CHAIN_SE),
							new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(chainDiagonalModelId).withYRot(yRot90()))));
		}

		public static net.minecraft.client.data.models.blockstates.MultiVariantGenerator createBuoyBlockState(Block block, Identifier buoyModelId, @Nullable Identifier buoyTopModelId) {
			return net.minecraft.client.data.models.blockstates.MultiVariantGenerator.dispatch(block)
					.with(net.minecraft.client.data.models.blockstates.PropertyDispatch.initial(BlockStateProperties.DOUBLE_BLOCK_HALF)
							.select(DoubleBlockHalf.LOWER, new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(buoyModelId))))
							.select(DoubleBlockHalf.UPPER, new net.minecraft.client.data.models.MultiVariant(net.minecraft.util.random.WeightedList.of(new net.minecraft.client.renderer.block.dispatch.Variant(getOrAir(buoyTopModelId))))));
		}

		@Override
		public void generateBlockStateModels(net.minecraft.client.data.models.BlockModelGenerators generator) {
			for (Block block : BuoyDataGenerator.BUOYS) {
				generator.blockStateOutput.accept(createBuoyBlockState(block, BUOY.create(block, generator.modelOutput), null));
			}
			for (Block block : BuoyDataGenerator.CHAIN_BUOYS) {
				generator.blockStateOutput.accept(createChainBuoyBlockState(block,
						CHAIN_BUOY.create(block, generator.modelOutput),
						CHAIN_BUOY_STRAIGHT_CHAIN.create(block, generator.modelOutput),
						CHAIN_BUOY_DIAGONAL_CHAIN.create(block, generator.modelOutput),
						null));
			}
		}

		@Override
		public void generateItemModels(net.minecraft.client.data.models.ItemModelGenerators itemModelGenerators) {
		}
	}
	//?}
}
//?}
