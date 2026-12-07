package net.kconlac.extraindeco.event;

import net.kconlac.extraindeco.block.FacingBlock;
import net.kconlac.extraindeco.entity.SeatEntity;
import net.kconlac.extraindeco.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class BenchSittingHandler {
	private static final double SEAT_HEIGHT = 0.5;

	public static void onRightClickBench(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = level.getBlockState(pos);
		if (!state.is(ModBlocks.STATIONBENCH.get()))
			return;
		Player player = event.getEntity();
		if (player.isShiftKeyDown() || player.isPassenger())
			return;
		if (event.getItemStack().getItem() instanceof BlockItem)
			return;
		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
		if (level.isClientSide())
			return;
		if (!level.getEntitiesOfClass(SeatEntity.class, new AABB(pos)).isEmpty())
			return;
		SeatEntity seat = new SeatEntity(level, pos, SEAT_HEIGHT, state.getValue(FacingBlock.FACING).toYRot());
		level.addFreshEntity(seat);
		player.startRiding(seat);
	}

	private BenchSittingHandler() {
	}
}
