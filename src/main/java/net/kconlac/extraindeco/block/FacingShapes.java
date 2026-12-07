package net.kconlac.extraindeco.block;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.VoxelShape;

public record FacingShapes(VoxelShape north, VoxelShape east, VoxelShape south, VoxelShape west) {

	public static FacingShapes uniform(VoxelShape shape) {
		return new FacingShapes(shape, shape, shape, shape);
	}

	public VoxelShape get(Direction facing) {
		return switch (facing) {
			case NORTH -> north;
			case EAST -> east;
			case WEST -> west;
			default -> south;
		};
	}
}
