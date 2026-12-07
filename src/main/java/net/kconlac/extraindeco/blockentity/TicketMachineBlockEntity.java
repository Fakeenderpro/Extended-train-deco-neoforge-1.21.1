package net.kconlac.extraindeco.blockentity;

import net.kconlac.extraindeco.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TicketMachineBlockEntity extends BlockEntity {
	public TicketMachineBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.TICKETMACHINE.get(), pos, state);
	}
}
