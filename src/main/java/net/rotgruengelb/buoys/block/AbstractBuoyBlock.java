package net.rotgruengelb.buoys.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractBuoyBlock extends Block {

	public AbstractBuoyBlock(Properties settings) {
		super(settings);
	}

	protected void breakDoubleBlock(Level world, BlockPos pos, BlockState state, Player player) {
		BlockPos otherHalfPos = isLower(state) ? pos.above() : pos.below();
		BlockState otherHalfState = world.getBlockState(otherHalfPos);

		if (otherHalfState.is(this)) {
			int flags = Block.UPDATE_ALL;
			if (player.isCreative()) {
				flags = Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS;
			}

			BlockState replacementState = isLower(otherHalfState) ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState();
			world.setBlock(otherHalfPos, replacementState, flags);
			world.levelEvent(player, LevelEvent.PARTICLES_DESTROY_BLOCK, otherHalfPos, Block.getId(otherHalfState));
		}
	}

	abstract protected boolean isLower(BlockState state);

	@Override
	public void setPlacedBy(Level world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
		if (!world.isClientSide()) {
			world.setBlock(pos.above(), getDefaultOtherHalf(state), Block.UPDATE_ALL);
		}
	}

	abstract protected BlockState getDefaultOtherHalf(BlockState state);

	@Override
	public BlockState playerWillDestroy(Level world, BlockPos pos, BlockState state, Player player) {
		if (!world.isClientSide()) {
			breakDoubleBlock(world, pos, state, player);
		}

		super.playerWillDestroy(world, pos, state, player);
		return state;
	}

	@Override
	abstract public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext context);

	@Override
	public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
		if (world.getBlockState(pos).is(Blocks.WATER)) {
			return world.getBlockState(pos.above()).isAir();
		}
		return false;
	}

	@Override
	public FluidState getFluidState(BlockState state) {
		if (isLower(state)) {
			return Fluids.WATER.getSource(false);
		}
		return Fluids.EMPTY.defaultFluidState();
	}

	@Override
	abstract protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder);
}
