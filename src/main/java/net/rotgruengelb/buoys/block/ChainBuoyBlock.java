package net.rotgruengelb.buoys.block;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.rotgruengelb.buoys.Buoys;
import net.rotgruengelb.buoys.util.BuoyProperties;
import net.rotgruengelb.buoys.util.BuoyProperties.ChainBuoyState;
import net.rotgruengelb.buoys.util.BuoyTags;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public class ChainBuoyBlock extends AbstractBuoyBlock {
	public static final EnumProperty<ChainBuoyState> STATE = BuoyProperties.CHAIN_BUOY_STATE;
	private static final VoxelShape SHAPE = Block.box(4, 10, 4, 12, 18, 12);
	private static final VoxelShape UPPER_SHAPE = SHAPE.move(0, -1, 0);

	public ChainBuoyBlock(Properties settings) {
		super(settings);
		this.registerDefaultState(this.stateDefinition.any().setValue(STATE, ChainBuoyState.LOWER));
	}

	@Override
	protected BlockState getDefaultOtherHalf(BlockState state) {
		return isLower(state) ? state.setValue(STATE, ChainBuoyState.UPPER) : state.setValue(STATE, ChainBuoyState.LOWER);
	}

	@Override
	public @Nullable BlockState getStateForPlacement(BlockPlaceContext ctx) {
		BlockPos pos = ctx.getClickedPos();
		BlockGetter world = ctx.getLevel();
		AtomicReference<BlockState> blockState = new AtomicReference<>(defaultBlockState());
		if (world.getBlockState(pos.offset(ConnectionDirections.FORCE_NONE)).isAir()) {
			ConnectionDirections.DIRECTIONS.entrySet().stream()
					.filter(entry -> canConnect(world, pos, entry.getKey()))
					.findFirst()
					.ifPresent(entry -> blockState.set(defaultBlockState().setValue(STATE, entry.getValue())));
		}
		Buoys.LOGGER.info("getStateForPlacement {}", blockState.get());
		return blockState.get();
	}

	private boolean canConnect(BlockGetter world, BlockPos pos, Pair<Vec3i, Vec3i> direction) {
		return canConnect(world, pos, direction.getFirst()) || canConnect(world, pos, direction.getSecond());
	}

	private boolean canConnect(BlockGetter world, BlockPos pos, Vec3i direction) {
		return world.getBlockState(pos.offset(direction)).is(BuoyTags.Blocks.LIKE_BUOY);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext context) {
		if (!state.getValue(STATE).isLower()) {
			return UPPER_SHAPE;
		}
		return SHAPE;
	}

	@Override
	protected boolean isLower(BlockState state) {
		return state.getValue(STATE).isLower();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(STATE);
	}

	private static class ConnectionDirections {
		public static final Vec3i FORCE_NONE = new Vec3i(0, 2, 0);

		public static final Map<Pair<Vec3i, Vec3i>, BuoyProperties.ChainBuoyState> DIRECTIONS = new LinkedHashMap<>() {{
			put(offsetPair(0, 0, 1), BuoyProperties.ChainBuoyState.LOWER_CHAIN_N);
			put(offsetPair(1, 0, 0), BuoyProperties.ChainBuoyState.LOWER_CHAIN_E);
			put(offsetPair(1, 0, 1), BuoyProperties.ChainBuoyState.LOWER_CHAIN_SE);
			put(offsetPair(-1, 0, 1), BuoyProperties.ChainBuoyState.LOWER_CHAIN_SW);
		}};

		public static Pair<Vec3i, Vec3i> offsetPair(int x, int y, int z) {
			return new Pair<>(new Vec3i(x, y, z), new Vec3i(-x, -y, -z));
		}
	}
}
