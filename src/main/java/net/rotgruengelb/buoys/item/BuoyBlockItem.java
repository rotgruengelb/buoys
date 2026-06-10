package net.rotgruengelb.buoys.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public class BuoyBlockItem extends BlockItem {

	public BuoyBlockItem(Block block, Item.Properties settings) {
		super(block, settings);
	}

	@Override
	public BlockPlaceContext updatePlacementContext(BlockPlaceContext context) {
		Level world = context.getLevel();
		Player player = context.getPlayer();
		InteractionHand hand = context.getHand();
		if (player == null) {
			return context;
		}
		Vec3 vec = new Vec3(0, 0, 1)
				.xRot(-player.getXRot() * (float) (Math.PI / 180.0))
				.yRot(-player.getYHeadRot() * (float) (Math.PI / 180.0));

		BlockHitResult hit = world.clip(new ClipContext(
				player.getEyePosition(),
				player.getEyePosition().add(vec.scale(player.blockInteractionRange())),
				ClipContext.Block.COLLIDER,
				ClipContext.Fluid.WATER,
				CollisionContext.empty()
		));

		BlockPos pos = hit.getBlockPos();
		if (world.getBlockState(pos).is(Blocks.WATER)) {
			return new BlockPlaceContext(world, player, hand, context.getItemInHand(), hit);
		}
		return null;
	}
}
