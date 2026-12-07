package net.kconlac.extraindeco.registry;

import net.kconlac.extraindeco.ExtraindecoMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ExtraindecoMod.MODID);

	public static final DeferredItem<BlockItem> TRAIN_TABLE = ITEMS.registerItem("train_table",
			properties -> new BlockItem(ModBlocks.TRAIN_TABLE.get(), properties),
			new Item.Properties());

	public static final DeferredItem<Item> IRONPOLE = ITEMS.registerItem("ironpole", Item::new, new Item.Properties());

	public static final DeferredItem<BlockItem> TRAINBIN = ITEMS.registerItem("trainbin",
			properties -> new BlockItem(ModBlocks.TRAINBIN.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> LUGGAGERACK = ITEMS.registerItem("luggagerack",
			properties -> new BlockItem(ModBlocks.LUGGAGERACK.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGNBASE = ITEMS.registerItem("platformsignbase",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGNBASE.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_1 = ITEMS.registerItem("platformsign_1",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_1.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_2 = ITEMS.registerItem("platformsign_2",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_3 = ITEMS.registerItem("platformsign_3",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_3.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_4 = ITEMS.registerItem("platformsign_4",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_4.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_5 = ITEMS.registerItem("platformsign_5",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_5.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_6 = ITEMS.registerItem("platformsign_6",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_6.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_7 = ITEMS.registerItem("platformsign_7",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_7.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_8 = ITEMS.registerItem("platformsign_8",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_8.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_9 = ITEMS.registerItem("platformsign_9",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_9.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_10 = ITEMS.registerItem("platformsign_10",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_10.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_1T = ITEMS.registerItem("platformsign_1t",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_1T.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> PLATFORMSIGN_2T = ITEMS.registerItem("platformsign_2t",
			properties -> new BlockItem(ModBlocks.PLATFORMSIGN_2T.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBBLUE = ITEMS.registerItem("sbbblue",
			properties -> new BlockItem(ModBlocks.SBBBLUE.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBDOORRED = ITEMS.registerItem("sbbdoorred",
			properties -> new BlockItem(ModBlocks.SBBDOORRED.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> ICDAYLINE_1 = ITEMS.registerItem("icdayline_1",
			properties -> new BlockItem(ModBlocks.ICDAYLINE_1.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> ICDAYLINE_2 = ITEMS.registerItem("icdayline_2",
			properties -> new BlockItem(ModBlocks.ICDAYLINE_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> ICDAYLINE_3 = ITEMS.registerItem("icdayline_3",
			properties -> new BlockItem(ModBlocks.ICDAYLINE_3.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> ICDAYLINE_4 = ITEMS.registerItem("icdayline_4",
			properties -> new BlockItem(ModBlocks.ICDAYLINE_4.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> TRENITALIALOGO_1 = ITEMS.registerItem("trenitalialogo_1",
			properties -> new BlockItem(ModBlocks.TRENITALIALOGO_1.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> TRENITALIALOGOSMALL = ITEMS.registerItem("trenitalialogosmall",
			properties -> new BlockItem(ModBlocks.TRENITALIALOGOSMALL.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> TRENITALIALOGO_2 = ITEMS.registerItem("trenitalialogo_2",
			properties -> new BlockItem(ModBlocks.TRENITALIALOGO_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> TRENITALIALOGO_3 = ITEMS.registerItem("trenitalialogo_3",
			properties -> new BlockItem(ModBlocks.TRENITALIALOGO_3.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> TRENITALIALOGO_4 = ITEMS.registerItem("trenitalialogo_4",
			properties -> new BlockItem(ModBlocks.TRENITALIALOGO_4.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBLOGO = ITEMS.registerItem("sbblogo",
			properties -> new BlockItem(ModBlocks.SBBLOGO.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBLOGO_2 = ITEMS.registerItem("sbblogo_2",
			properties -> new BlockItem(ModBlocks.SBBLOGO_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBLOGO_3 = ITEMS.registerItem("sbblogo_3",
			properties -> new BlockItem(ModBlocks.SBBLOGO_3.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBLOGO_4 = ITEMS.registerItem("sbblogo_4",
			properties -> new BlockItem(ModBlocks.SBBLOGO_4.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBRABE_514 = ITEMS.registerItem("sbbrabe_514",
			properties -> new BlockItem(ModBlocks.SBBRABE_514.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBRABE_5142 = ITEMS.registerItem("sbbrabe_5142",
			properties -> new BlockItem(ModBlocks.SBBRABE_5142.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBRABE_5143 = ITEMS.registerItem("sbbrabe_5143",
			properties -> new BlockItem(ModBlocks.SBBRABE_5143.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBRABE_5144 = ITEMS.registerItem("sbbrabe_5144",
			properties -> new BlockItem(ModBlocks.SBBRABE_5144.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBFLIRTLOGO_1 = ITEMS.registerItem("sbbflirtlogo_1",
			properties -> new BlockItem(ModBlocks.SBBFLIRTLOGO_1.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBFLIRTLOGO_2 = ITEMS.registerItem("sbbflirtlogo_2",
			properties -> new BlockItem(ModBlocks.SBBFLIRTLOGO_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBFLIRTLOGO_3 = ITEMS.registerItem("sbbflirtlogo_3",
			properties -> new BlockItem(ModBlocks.SBBFLIRTLOGO_3.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SBBFLIRTLOGO_4 = ITEMS.registerItem("sbbflirtlogo_4",
			properties -> new BlockItem(ModBlocks.SBBFLIRTLOGO_4.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> DBLOGO_1 = ITEMS.registerItem("dblogo_1",
			properties -> new BlockItem(ModBlocks.DBLOGO_1.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> DBLOGO_2 = ITEMS.registerItem("dblogo_2",
			properties -> new BlockItem(ModBlocks.DBLOGO_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> DPR = ITEMS.registerItem("dpr",
			properties -> new BlockItem(ModBlocks.DPR.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SIGNAL = ITEMS.registerItem("signal",
			properties -> new BlockItem(ModBlocks.SIGNAL.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SIGNAL_2 = ITEMS.registerItem("signal_2",
			properties -> new BlockItem(ModBlocks.SIGNAL_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SCHARFENBERGCOUPLER = ITEMS.registerItem("scharfenbergcoupler",
			properties -> new BlockItem(ModBlocks.SCHARFENBERGCOUPLER.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> SHORTSCHARFENBERGCOUPLER = ITEMS.registerItem("shortscharfenbergcoupler",
			properties -> new BlockItem(ModBlocks.SHORTSCHARFENBERGCOUPLER.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> STATIONBENCH = ITEMS.registerItem("stationbench",
			properties -> new BlockItem(ModBlocks.STATIONBENCH.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> TICKETMACHINE = ITEMS.registerItem("ticketmachine",
			properties -> new BlockItem(ModBlocks.TICKETMACHINE.get(), properties),
			new Item.Properties());

	public static final DeferredItem<Item> DISPLAY = ITEMS.registerItem("display", Item::new, new Item.Properties());

	public static final DeferredItem<BlockItem> COPYCATSCHARFENBERGCOUPLER = ITEMS.registerItem("copycatscharfenbergcoupler",
			properties -> new BlockItem(ModBlocks.COPYCATSCHARFENBERGCOUPLER.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> XMPR_1 = ITEMS.registerItem("xmpr_1",
			properties -> new BlockItem(ModBlocks.XMPR_1.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> XMPR_2 = ITEMS.registerItem("xmpr_2",
			properties -> new BlockItem(ModBlocks.XMPR_2.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> XMPRBLUE = ITEMS.registerItem("xmprblue",
			properties -> new BlockItem(ModBlocks.XMPRBLUE.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> YELLOWLINE = ITEMS.registerItem("yellowline",
			properties -> new BlockItem(ModBlocks.YELLOWLINE.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> BRAILLEINDUCTION = ITEMS.registerItem("brailleinduction",
			properties -> new BlockItem(ModBlocks.BRAILLEINDUCTION.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> BRAILLECAUTION = ITEMS.registerItem("braillecaution",
			properties -> new BlockItem(ModBlocks.BRAILLECAUTION.get(), properties),
			new Item.Properties());

	public static final DeferredItem<BlockItem> BRAILLECAUTIONFULL = ITEMS.registerItem("braillecautionfull",
			properties -> new BlockItem(ModBlocks.BRAILLECAUTIONFULL.get(), properties),
			new Item.Properties());

	private ModItems() {
	}
}
