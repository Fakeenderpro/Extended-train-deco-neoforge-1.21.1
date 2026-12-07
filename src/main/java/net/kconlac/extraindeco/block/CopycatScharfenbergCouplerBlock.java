package net.kconlac.extraindeco.block;

import com.simibubi.create.content.decoration.copycat.CopycatBlock;
import com.simibubi.create.content.decoration.copycat.CopycatBlockEntity;
import net.kconlac.extraindeco.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class CopycatScharfenbergCouplerBlock extends CopycatBlock {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

	public CopycatScharfenbergCouplerBlock(Properties properties) {
		super(properties);
		registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return BlockShapes.COPYCAT_SCHARFENBERG_COUPLER.get(state.getValue(FACING));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	@Override
	public BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	public BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	public BlockState getAppearance(BlockState state, BlockAndTintGetter level, BlockPos pos, Direction side,
			@Nullable BlockState queryState, @Nullable BlockPos queryPos) {
		Direction plateSide = state.getOptionalValue(FACING).map(Direction::getOpposite).orElse(Direction.SOUTH);
		if (side != plateSide)
			return state;
		if (queryPos != null && queryPos.equals(pos.relative(plateSide)))
			return state;
		return super.getAppearance(state, level, pos, side, queryState, queryPos);
	}

	@Override
	public boolean canConnectTexturesToward(BlockAndTintGetter reader, BlockPos fromPos, BlockPos toPos, BlockState state) {
		Direction plateSide = state.getOptionalValue(FACING).map(Direction::getOpposite).orElse(Direction.SOUTH);
		if (toPos.equals(fromPos.relative(plateSide)))
			return false;

		BlockState ourMaterial = CopycatBlock.getMaterial(reader, fromPos);
		if (ourMaterial.isAir())
			return false;

		BlockState neighbor = reader.getBlockState(toPos);
		if (neighbor.getBlock() == this)
			return CopycatBlock.getMaterial(reader, toPos).is(ourMaterial.getBlock());

		return neighbor.is(ourMaterial.getBlock());
	}

	@Override
	public BlockEntityType<? extends CopycatBlockEntity> getBlockEntityType() {
		return ModBlockEntities.COPYCAT_SCHARFENBERG_COUPLER.get();
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new CopycatBlockEntity(getBlockEntityType(), pos, state);
	}
}
