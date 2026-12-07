package net.kconlac.extraindeco.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;

public final class BlockShapes {

	public static final FacingShapes BRAILLE = FacingShapes.uniform(Block.box(0, 0, 0, 16, 0.1, 16));

	public static final FacingShapes COPYCAT_SCHARFENBERG_COUPLER = new FacingShapes(
			Shapes.or(
				Block.box(6, 6, 3, 10, 10, 11),
				Block.box(2, 5, 2, 7, 11, 4),
				Block.box(7, 5, 0, 14, 11, 4),
				Block.box(2, 10, 0, 7, 11, 2),
				Block.box(2, 5, 0, 7, 6, 2),
				Block.box(2, 6, 0, 4, 7, 2),
				Block.box(2, 7, 0, 3, 9, 2),
				Block.box(2, 9, 0, 4, 10, 2),
				Block.box(6, 9, 0, 7, 10, 2),
				Block.box(10, 6, -1, 12, 10, 0),
				Block.box(9, 7, -1, 13, 9, 0),
				Block.box(11, 7, -2, 12, 9, -1),
				Block.box(14, 5, 0, 17, 6, 1),
				Block.box(6, 6, 0, 7, 7, 2),
				Block.box(5, 5, 10, 11, 11, 12),
				Block.box(3, 5, 12, 13, 11, 13),
				Block.box(0, 8, 13, 16, 16, 15),
				Block.box(0, 8, 15, 16, 16, 16),
				Block.box(0, 4, 13, 16, 8, 15),
				Block.box(0, 4, 15, 16, 8, 16)),
			Shapes.or(
				Block.box(5, 6, 6, 13, 10, 10),
				Block.box(12, 5, 2, 14, 11, 7),
				Block.box(12, 5, 7, 16, 11, 14),
				Block.box(14, 10, 2, 16, 11, 7),
				Block.box(14, 5, 2, 16, 6, 7),
				Block.box(14, 6, 2, 16, 7, 4),
				Block.box(14, 7, 2, 16, 9, 3),
				Block.box(14, 9, 2, 16, 10, 4),
				Block.box(14, 9, 6, 16, 10, 7),
				Block.box(16, 6, 10, 17, 10, 12),
				Block.box(16, 7, 9, 17, 9, 13),
				Block.box(17, 7, 11, 18, 9, 12),
				Block.box(15, 5, 14, 16, 6, 17),
				Block.box(14, 6, 6, 16, 7, 7),
				Block.box(4, 5, 5, 6, 11, 11),
				Block.box(3, 5, 3, 4, 11, 13),
				Block.box(1, 8, 0, 3, 16, 16),
				Block.box(0, 8, 0, 1, 16, 16),
				Block.box(1, 4, 0, 3, 8, 16),
				Block.box(0, 4, 0, 1, 8, 16)),
			Shapes.or(
				Block.box(6, 6, 5, 10, 10, 13),
				Block.box(9, 5, 12, 14, 11, 14),
				Block.box(2, 5, 12, 9, 11, 16),
				Block.box(9, 10, 14, 14, 11, 16),
				Block.box(9, 5, 14, 14, 6, 16),
				Block.box(12, 6, 14, 14, 7, 16),
				Block.box(13, 7, 14, 14, 9, 16),
				Block.box(12, 9, 14, 14, 10, 16),
				Block.box(9, 9, 14, 10, 10, 16),
				Block.box(4, 6, 16, 6, 10, 17),
				Block.box(3, 7, 16, 7, 9, 17),
				Block.box(4, 7, 17, 5, 9, 18),
				Block.box(-1, 5, 15, 2, 6, 16),
				Block.box(9, 6, 14, 10, 7, 16),
				Block.box(5, 5, 4, 11, 11, 6),
				Block.box(3, 5, 3, 13, 11, 4),
				Block.box(0, 8, 1, 16, 16, 3),
				Block.box(0, 8, 0, 16, 16, 1),
				Block.box(0, 4, 1, 16, 8, 3),
				Block.box(0, 4, 0, 16, 8, 1)),
			Shapes.or(
				Block.box(3, 6, 6, 11, 10, 10),
				Block.box(2, 5, 9, 4, 11, 14),
				Block.box(0, 5, 2, 4, 11, 9),
				Block.box(0, 10, 9, 2, 11, 14),
				Block.box(0, 5, 9, 2, 6, 14),
				Block.box(0, 6, 12, 2, 7, 14),
				Block.box(0, 7, 13, 2, 9, 14),
				Block.box(0, 9, 12, 2, 10, 14),
				Block.box(0, 9, 9, 2, 10, 10),
				Block.box(-1, 6, 4, 0, 10, 6),
				Block.box(-1, 7, 3, 0, 9, 7),
				Block.box(-2, 7, 4, -1, 9, 5),
				Block.box(0, 5, -1, 1, 6, 2),
				Block.box(0, 6, 9, 2, 7, 10),
				Block.box(10, 5, 5, 12, 11, 11),
				Block.box(12, 5, 3, 13, 11, 13),
				Block.box(13, 8, 0, 15, 16, 16),
				Block.box(15, 8, 0, 16, 16, 16),
				Block.box(13, 4, 0, 15, 8, 16),
				Block.box(15, 4, 0, 16, 8, 16)));

	public static final FacingShapes LUGGAGE_RACK = new FacingShapes(
			Block.box(0, 0, 0, 12, 4, 16),
			Block.box(0, 0, 0, 16, 4, 12),
			Block.box(4, 0, 0, 16, 4, 16),
			Block.box(0, 0, 4, 16, 4, 16));

	public static final FacingShapes PLATFORM_SIGN = new FacingShapes(
			Shapes.or(
				Block.box(2, 2, 6, 14, 14, 9),
				Block.box(-8, 3, 7, 2, 4, 8),
				Block.box(-8, 12, 7, 2, 13, 8)),
			Shapes.or(
				Block.box(7, 2, 2, 10, 14, 14),
				Block.box(8, 3, -8, 9, 4, 2),
				Block.box(8, 12, -8, 9, 13, 2)),
			Shapes.or(
				Block.box(2, 2, 7, 14, 14, 10),
				Block.box(14, 3, 8, 24, 4, 9),
				Block.box(14, 12, 8, 24, 13, 9)),
			Shapes.or(
				Block.box(6, 2, 2, 9, 14, 14),
				Block.box(7, 3, 14, 8, 4, 24),
				Block.box(7, 12, 14, 8, 13, 24)));

	public static final FacingShapes SCHARFENBERG_COUPLER = new FacingShapes(
			Shapes.or(
				Block.box(2, 5, 0, 14, 11, 4),
				Block.box(6, 6, 4, 10, 10, 11),
				Block.box(5, 5, 11, 11, 11, 14),
				Block.box(3, 5, 14, 13, 11, 16),
				Block.box(9, 6, -2, 13, 10, 0),
				Block.box(14, 5, 0, 17, 6, 1)),
			Shapes.or(
				Block.box(12, 5, 2, 16, 11, 14),
				Block.box(5, 6, 6, 12, 10, 10),
				Block.box(2, 5, 5, 5, 11, 11),
				Block.box(0, 5, 3, 2, 11, 13),
				Block.box(16, 6, 9, 18, 10, 13),
				Block.box(15, 5, 14, 16, 6, 17)),
			Shapes.or(
				Block.box(2, 5, 12, 14, 11, 16),
				Block.box(6, 6, 5, 10, 10, 12),
				Block.box(5, 5, 2, 11, 11, 5),
				Block.box(3, 5, 0, 13, 11, 2),
				Block.box(3, 6, 16, 7, 10, 18),
				Block.box(-1, 5, 15, 2, 6, 16)),
			Shapes.or(
				Block.box(0, 5, 2, 4, 11, 14),
				Block.box(4, 6, 6, 11, 10, 10),
				Block.box(11, 5, 5, 14, 11, 11),
				Block.box(14, 5, 3, 16, 11, 13),
				Block.box(-2, 6, 3, 0, 10, 7),
				Block.box(0, 5, -1, 1, 6, 2)));

	public static final FacingShapes SHORT_SCHARFENBERG_COUPLER = new FacingShapes(
			Shapes.or(
				Block.box(2, 5, 8, 14, 11, 12),
				Block.box(3, 5, 15, 13, 11, 16),
				Block.box(5, 5, 14, 11, 11, 15),
				Block.box(6, 6, 12, 10, 10, 14),
				Block.box(9, 6, 6, 13, 10, 8),
				Block.box(14, 5, 8, 17, 6, 9)),
			Shapes.or(
				Block.box(4, 5, 2, 8, 11, 14),
				Block.box(0, 5, 3, 1, 11, 13),
				Block.box(1, 5, 5, 2, 11, 11),
				Block.box(2, 6, 6, 4, 10, 10),
				Block.box(8, 6, 9, 10, 10, 13),
				Block.box(7, 5, 14, 8, 6, 17)),
			Shapes.or(
				Block.box(2, 5, 4, 14, 11, 8),
				Block.box(3, 5, 0, 13, 11, 1),
				Block.box(5, 5, 1, 11, 11, 2),
				Block.box(6, 6, 2, 10, 10, 4),
				Block.box(3, 6, 8, 7, 10, 10),
				Block.box(-1, 5, 7, 2, 6, 8)),
			Shapes.or(
				Block.box(8, 5, 2, 12, 11, 14),
				Block.box(15, 5, 3, 16, 11, 13),
				Block.box(14, 5, 5, 15, 11, 11),
				Block.box(12, 6, 6, 14, 10, 10),
				Block.box(6, 6, 3, 8, 10, 7),
				Block.box(8, 5, -1, 9, 6, 2)));

	public static final FacingShapes SIGNAL = new FacingShapes(
			Block.box(10, -16, 0, 20, 32, 16),
			Block.box(0, -16, 10, 16, 32, 20),
			Block.box(-4, -16, 0, 6, 32, 16),
			Block.box(0, -16, -4, 16, 32, 6));

	public static final FacingShapes SIGNAL_2 = new FacingShapes(
			Block.box(10, 0, 0, 20, 32, 16),
			Block.box(0, 0, 10, 16, 32, 20),
			Block.box(-4, 0, 0, 6, 32, 16),
			Block.box(0, 0, -4, 16, 32, 6));

	public static final FacingShapes STATION_BENCH = new FacingShapes(
			Shapes.or(
				Block.box(1, 0, 2, 15, 9, 15),
				Block.box(1, 0, 13, 15, 20, 19)),
			Shapes.or(
				Block.box(1, 0, 1, 14, 9, 15),
				Block.box(-3, 0, 1, 3, 20, 15)),
			Shapes.or(
				Block.box(1, 0, 1, 15, 9, 14),
				Block.box(1, 0, -3, 15, 20, 3)),
			Shapes.or(
				Block.box(2, 0, 1, 15, 9, 15),
				Block.box(13, 0, 1, 19, 20, 15)));

	public static final FacingShapes TICKET_MACHINE = new FacingShapes(
			Block.box(-8, 0, 0, 24, 48, 16),
			Block.box(0, 0, -8, 16, 48, 24),
			Block.box(-8, 0, 0, 24, 48, 16),
			Block.box(0, 0, -8, 16, 48, 24));

	public static final FacingShapes TRAIN_BIN = new FacingShapes(
			Shapes.or(
				Block.box(4, 11, 12, 12, 12, 16),
				Block.box(4, 9, 14, 12, 11, 16),
				Block.box(5, 7, 14, 11, 9, 16),
				Block.box(5, 8, 13, 11, 11, 14),
				Block.box(4, 12, 12, 12, 13, 16)),
			Shapes.or(
				Block.box(0, 11, 4, 4, 12, 12),
				Block.box(0, 9, 4, 2, 11, 12),
				Block.box(0, 7, 5, 2, 9, 11),
				Block.box(2, 8, 5, 3, 11, 11),
				Block.box(0, 12, 4, 4, 13, 12)),
			Shapes.or(
				Block.box(4, 11, 0, 12, 12, 4),
				Block.box(4, 9, 0, 12, 11, 2),
				Block.box(5, 7, 0, 11, 9, 2),
				Block.box(5, 8, 2, 11, 11, 3),
				Block.box(4, 12, 0, 12, 13, 4)),
			Shapes.or(
				Block.box(12, 11, 4, 16, 12, 12),
				Block.box(14, 9, 4, 16, 11, 12),
				Block.box(14, 7, 5, 16, 9, 11),
				Block.box(13, 8, 5, 14, 11, 11),
				Block.box(12, 12, 4, 16, 13, 12)));

	public static final FacingShapes TRAIN_TABLE = new FacingShapes(
			Shapes.or(
				Block.box(12, 0, 7, 14, 14, 9),
				Block.box(0, 13, 4, 17, 15, 12)),
			Shapes.or(
				Block.box(7, 0, 12, 9, 14, 14),
				Block.box(4, 13, 0, 12, 15, 17)),
			Shapes.or(
				Block.box(2, 0, 7, 4, 14, 9),
				Block.box(-1, 13, 4, 16, 15, 12)),
			Shapes.or(
				Block.box(7, 0, 2, 9, 14, 4),
				Block.box(4, 13, -1, 12, 15, 16)));

	public static final FacingShapes YELLOW_LINE = new FacingShapes(
			Block.box(6, 0, 0, 10, 0.1, 16),
			Block.box(0, 0, 6, 16, 0.1, 10),
			Block.box(6, 0, 0, 10, 0.1, 16),
			Block.box(0, 0, 6, 16, 0.1, 10));

	private BlockShapes() {
	}
}
