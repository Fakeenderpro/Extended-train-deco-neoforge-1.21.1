package net.kconlac.extraindeco.event;

import java.util.List;

import net.kconlac.extraindeco.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.registries.DeferredBlock;

public final class WrenchHandler {
	private static final ResourceLocation CREATE_WRENCH = ResourceLocation.fromNamespaceAndPath("create", "wrench");

	private static final List<DeferredBlock<Block>> ROTATABLE_BLOCKS = List.of(
			ModBlocks.SCHARFENBERGCOUPLER,
			ModBlocks.TICKETMACHINE,
			ModBlocks.STATIONBENCH,
			ModBlocks.TRAIN_TABLE,
			ModBlocks.TRAINBIN,
			ModBlocks.LUGGAGERACK,
			ModBlocks.SIGNAL_2,
			ModBlocks.SIGNAL,
			ModBlocks.PLATFORMSIGN_1,
			ModBlocks.PLATFORMSIGN_2,
			ModBlocks.PLATFORMSIGN_3,
			ModBlocks.PLATFORMSIGN_4,
			ModBlocks.PLATFORMSIGN_5,
			ModBlocks.PLATFORMSIGN_6,
			ModBlocks.PLATFORMSIGN_7,
			ModBlocks.PLATFORMSIGN_8,
			ModBlocks.PLATFORMSIGN_9,
			ModBlocks.PLATFORMSIGN_10,
			ModBlocks.PLATFORMSIGN_1T,
			ModBlocks.PLATFORMSIGN_2T,
			ModBlocks.PLATFORMSIGNBASE,
			ModBlocks.BRAILLEINDUCTION,
			ModBlocks.BRAILLECAUTION,
			ModBlocks.YELLOWLINE,
			ModBlocks.SHORTSCHARFENBERGCOUPLER
	);

	private static final List<DeferredBlock<Block>> REMOVABLE_BLOCKS = List.of(
			ModBlocks.SCHARFENBERGCOUPLER,
			ModBlocks.TICKETMACHINE,
			ModBlocks.STATIONBENCH,
			ModBlocks.TRAIN_TABLE,
			ModBlocks.TRAINBIN,
			ModBlocks.LUGGAGERACK,
			ModBlocks.SIGNAL_2,
			ModBlocks.SIGNAL,
			ModBlocks.PLATFORMSIGN_1,
			ModBlocks.PLATFORMSIGN_2,
			ModBlocks.PLATFORMSIGN_3,
			ModBlocks.PLATFORMSIGN_4,
			ModBlocks.PLATFORMSIGN_5,
			ModBlocks.PLATFORMSIGN_6,
			ModBlocks.PLATFORMSIGN_7,
			ModBlocks.PLATFORMSIGN_8,
			ModBlocks.PLATFORMSIGN_9,
			ModBlocks.PLATFORMSIGN_10,
			ModBlocks.PLATFORMSIGN_1T,
			ModBlocks.PLATFORMSIGN_2T,
			ModBlocks.PLATFORMSIGNBASE,
			ModBlocks.BRAILLECAUTION,
			ModBlocks.BRAILLECAUTIONFULL,
			ModBlocks.BRAILLEINDUCTION,
			ModBlocks.YELLOWLINE,
			ModBlocks.SHORTSCHARFENBERGCOUPLER
	);

	public static void onWrenchRemove(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		Player player = event.getEntity();
		if (!player.isShiftKeyDown())
			return;
		ItemStack held = event.getItemStack();
		if (!isCreateWrench(held))
			return;
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = level.getBlockState(pos);
		if (!isListed(REMOVABLE_BLOCKS, state))
			return;
		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
		if (!(level instanceof ServerLevel serverLevel))
			return;
		BlockEntity blockEntity = level.getBlockEntity(pos);
		List<ItemStack> drops = Block.getDrops(state, serverLevel, pos, blockEntity, player, held);
		level.removeBlock(pos, false);
		level.levelEvent(2001, pos, Block.getId(state));
		for (ItemStack drop : drops) {
			if (!player.getInventory().add(drop))
				player.drop(drop, false);
		}
	}

	public static void onWrenchRotate(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		Player player = event.getEntity();
		if (player.isShiftKeyDown())
			return;
		ItemStack held = event.getItemStack();
		if (!isCreateWrench(held))
			return;
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = level.getBlockState(pos);
		if (!isListed(ROTATABLE_BLOCKS, state))
			return;
		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
		if (!(level instanceof ServerLevel serverLevel))
			return;
		BlockState rotated = state.rotate(Rotation.CLOCKWISE_90);
		if (rotated == state)
			return;
		serverLevel.setBlock(pos, rotated, Block.UPDATE_ALL);
		serverLevel.playSound(null, pos, SoundEvents.WOODEN_TRAPDOOR_OPEN, SoundSource.BLOCKS, 0.4f, 1.1f);
	}

	private static boolean isCreateWrench(ItemStack stack) {
		return CREATE_WRENCH.equals(BuiltInRegistries.ITEM.getKey(stack.getItem()));
	}

	private static boolean isListed(List<DeferredBlock<Block>> blocks, BlockState state) {
		for (DeferredBlock<Block> block : blocks) {
			if (state.is(block.get()))
				return true;
		}
		return false;
	}

	private WrenchHandler() {
	}
}
