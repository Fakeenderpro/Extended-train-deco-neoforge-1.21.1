package net.kconlac.extraindeco.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public class FlatFacingBlock extends ShapedFacingBlock {

	public FlatFacingBlock(Properties properties, FacingShapes shapes) {
		super(properties, shapes);
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
		return 0;
	}
}
