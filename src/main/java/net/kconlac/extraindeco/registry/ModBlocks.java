package net.kconlac.extraindeco.registry;

import net.kconlac.extraindeco.ExtraindecoMod;
import net.kconlac.extraindeco.block.BlockShapes;
import net.kconlac.extraindeco.block.CopycatScharfenbergCouplerBlock;
import net.kconlac.extraindeco.block.FacingBlock;
import net.kconlac.extraindeco.block.FlatFacingBlock;
import net.kconlac.extraindeco.block.ShapedFacingBlock;
import net.kconlac.extraindeco.block.TicketMachineBlock;
import net.kconlac.extraindeco.block.WaterloggedFacingBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ExtraindecoMod.MODID);

	public static final DeferredBlock<Block> TRAIN_TABLE = BLOCKS.registerBlock("train_table",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.TRAIN_TABLE),
			thin());

	public static final DeferredBlock<Block> TRAINBIN = BLOCKS.registerBlock("trainbin",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.TRAIN_BIN),
			thin());

	public static final DeferredBlock<Block> LUGGAGERACK = BLOCKS.registerBlock("luggagerack",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.LUGGAGE_RACK),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGNBASE = BLOCKS.registerBlock("platformsignbase",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_1 = BLOCKS.registerBlock("platformsign_1",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_2 = BLOCKS.registerBlock("platformsign_2",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_3 = BLOCKS.registerBlock("platformsign_3",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_4 = BLOCKS.registerBlock("platformsign_4",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_5 = BLOCKS.registerBlock("platformsign_5",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_6 = BLOCKS.registerBlock("platformsign_6",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_7 = BLOCKS.registerBlock("platformsign_7",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_8 = BLOCKS.registerBlock("platformsign_8",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_9 = BLOCKS.registerBlock("platformsign_9",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_10 = BLOCKS.registerBlock("platformsign_10",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_1T = BLOCKS.registerBlock("platformsign_1t",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> PLATFORMSIGN_2T = BLOCKS.registerBlock("platformsign_2t",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.PLATFORM_SIGN),
			thin());

	public static final DeferredBlock<Block> SBBBLUE = BLOCKS.registerBlock("sbbblue",
			Block::new,
			solid().requiresCorrectToolForDrops());

	public static final DeferredBlock<Block> SBBDOORRED = BLOCKS.registerBlock("sbbdoorred",
			Block::new,
			solid());

	public static final DeferredBlock<Block> ICDAYLINE_1 = BLOCKS.registerBlock("icdayline_1",
			FacingBlock::new,
			solid().requiresCorrectToolForDrops());

	public static final DeferredBlock<Block> ICDAYLINE_2 = BLOCKS.registerBlock("icdayline_2",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> ICDAYLINE_3 = BLOCKS.registerBlock("icdayline_3",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> ICDAYLINE_4 = BLOCKS.registerBlock("icdayline_4",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> TRENITALIALOGO_1 = BLOCKS.registerBlock("trenitalialogo_1",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> TRENITALIALOGOSMALL = BLOCKS.registerBlock("trenitalialogosmall",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> TRENITALIALOGO_2 = BLOCKS.registerBlock("trenitalialogo_2",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> TRENITALIALOGO_3 = BLOCKS.registerBlock("trenitalialogo_3",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> TRENITALIALOGO_4 = BLOCKS.registerBlock("trenitalialogo_4",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBLOGO = BLOCKS.registerBlock("sbblogo",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBLOGO_2 = BLOCKS.registerBlock("sbblogo_2",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBLOGO_3 = BLOCKS.registerBlock("sbblogo_3",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBLOGO_4 = BLOCKS.registerBlock("sbblogo_4",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBRABE_514 = BLOCKS.registerBlock("sbbrabe_514",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBRABE_5142 = BLOCKS.registerBlock("sbbrabe_5142",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBRABE_5143 = BLOCKS.registerBlock("sbbrabe_5143",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBRABE_5144 = BLOCKS.registerBlock("sbbrabe_5144",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBFLIRTLOGO_1 = BLOCKS.registerBlock("sbbflirtlogo_1",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBFLIRTLOGO_2 = BLOCKS.registerBlock("sbbflirtlogo_2",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBFLIRTLOGO_3 = BLOCKS.registerBlock("sbbflirtlogo_3",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> SBBFLIRTLOGO_4 = BLOCKS.registerBlock("sbbflirtlogo_4",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> DBLOGO_1 = BLOCKS.registerBlock("dblogo_1",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> DBLOGO_2 = BLOCKS.registerBlock("dblogo_2",
			FacingBlock::new,
			solid());

	public static final DeferredBlock<Block> DPR = BLOCKS.registerBlock("dpr",
			Block::new,
			solid());

	public static final DeferredBlock<Block> SIGNAL = BLOCKS.registerBlock("signal",
			properties -> new WaterloggedFacingBlock(properties, BlockShapes.SIGNAL),
			thin());

	public static final DeferredBlock<Block> SIGNAL_2 = BLOCKS.registerBlock("signal_2",
			properties -> new ShapedFacingBlock(properties, BlockShapes.SIGNAL_2),
			thin());

	public static final DeferredBlock<Block> SCHARFENBERGCOUPLER = BLOCKS.registerBlock("scharfenbergcoupler",
			properties -> new ShapedFacingBlock(properties, BlockShapes.SCHARFENBERG_COUPLER),
			thin().sound(SoundType.NETHERITE_BLOCK));

	public static final DeferredBlock<Block> SHORTSCHARFENBERGCOUPLER = BLOCKS.registerBlock("shortscharfenbergcoupler",
			properties -> new ShapedFacingBlock(properties, BlockShapes.SHORT_SCHARFENBERG_COUPLER),
			thin().sound(SoundType.NETHERITE_BLOCK));

	public static final DeferredBlock<Block> STATIONBENCH = BLOCKS.registerBlock("stationbench",
			properties -> new ShapedFacingBlock(properties, BlockShapes.STATION_BENCH),
			thin());

	public static final DeferredBlock<Block> TICKETMACHINE = BLOCKS.registerBlock("ticketmachine",
			properties -> new TicketMachineBlock(properties, BlockShapes.TICKET_MACHINE),
			thin());

	public static final DeferredBlock<Block> COPYCATSCHARFENBERGCOUPLER = BLOCKS.registerBlock("copycatscharfenbergcoupler",
			CopycatScharfenbergCouplerBlock::new,
			thin().sound(SoundType.GRAVEL));

	public static final DeferredBlock<Block> XMPR_1 = BLOCKS.registerBlock("xmpr_1",
			Block::new,
			solid());

	public static final DeferredBlock<Block> XMPR_2 = BLOCKS.registerBlock("xmpr_2",
			Block::new,
			solid().requiresCorrectToolForDrops());

	public static final DeferredBlock<Block> XMPRBLUE = BLOCKS.registerBlock("xmprblue",
			Block::new,
			solid().requiresCorrectToolForDrops());

	public static final DeferredBlock<Block> YELLOWLINE = BLOCKS.registerBlock("yellowline",
			properties -> new FlatFacingBlock(properties, BlockShapes.YELLOW_LINE),
			thin());

	public static final DeferredBlock<Block> BRAILLEINDUCTION = BLOCKS.registerBlock("brailleinduction",
			properties -> new FlatFacingBlock(properties, BlockShapes.BRAILLE),
			thin());

	public static final DeferredBlock<Block> BRAILLECAUTION = BLOCKS.registerBlock("braillecaution",
			properties -> new FlatFacingBlock(properties, BlockShapes.BRAILLE),
			thin());

	public static final DeferredBlock<Block> BRAILLECAUTIONFULL = BLOCKS.registerBlock("braillecautionfull",
			properties -> new ShapedFacingBlock(properties, BlockShapes.BRAILLE),
			thin());

	private static BlockBehaviour.Properties solid() {
		return BlockBehaviour.Properties.of().strength(1f, 10f);
	}

	private static BlockBehaviour.Properties thin() {
		return solid().noOcclusion().isRedstoneConductor((state, level, pos) -> false);
	}

	private ModBlocks() {
	}
}
