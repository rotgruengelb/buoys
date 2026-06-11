package net.rotgruengelb.buoys.item;

//? >= 26.1.2 {
import net.minecraft.server.level.ServerLevel;
//?}
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
//? >= 26.1.2 {
import net.minecraft.world.InteractionResult;
//?} else {
/*import net.minecraft.world.InteractionResultHolder;
 *///?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.jetbrains.annotations.NotNull;

public class BuoyBlockItem extends BlockItem {

	public BuoyBlockItem(Block block, Properties settings) {
		super(block, settings);
	}

	@NotNull
	@Override
	//? >= 26.1.2 {
	public InteractionResult use(Level level, Player player, InteractionHand usedHand) {
	//?} else {
	/*public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
		 *///?}
		Vec3 vec = new Vec3(0, 0, 1).xRot(-player.getXRot() * Mth.DEG_TO_RAD)
				.yRot(-player.getYHeadRot() * Mth.DEG_TO_RAD);

		BlockHitResult hit = level.clip(new ClipContext(
				player.getEyePosition(),
				player.getEyePosition().add(vec.scale(player.blockInteractionRange())),
				ClipContext.Block.COLLIDER,
				ClipContext.Fluid.WATER,
				CollisionContext.empty())
		);

		ItemStack stack = player.getItemInHand(usedHand);

		boolean placed = false;
		if (level.getBlockState(hit.getBlockPos()).is(Blocks.WATER)) {
			boolean b = true;

			//? >= 26.1.2 {
			if (level instanceof ServerLevel serverLevel) {
				b = player.mayInteract(serverLevel, hit.getBlockPos()) && player.mayBuild();
			}
			//?} else {
			/*b = player.mayInteract(level, hit.getBlockPos()) && player.mayBuild();
			 *///?}
			if (b) {
				placed = this.place(new BlockPlaceContext(player, usedHand, stack, hit)).consumesAction();
			}
		}

		//? >= 26.1.2 {
		return placed ? InteractionResult.SUCCESS : InteractionResult.PASS;
		//?} else {
		/*return placed ? InteractionResultHolder.success(stack) : InteractionResultHolder.pass(stack);
		 *///?}
	}
}
