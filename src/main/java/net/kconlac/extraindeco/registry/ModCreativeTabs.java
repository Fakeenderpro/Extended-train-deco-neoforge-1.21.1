package net.kconlac.extraindeco.registry;

import net.kconlac.extraindeco.ExtraindecoMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExtraindecoMod.MODID);

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = CREATIVE_TABS.register("b",
			() -> CreativeModeTab.builder()
					.title(Component.translatable("item_group.extraindeco.b"))
					.icon(() -> new ItemStack(ModBlocks.TRAIN_TABLE.get()))
					.displayItems((parameters, output) -> {
				output.accept(ModBlocks.TRAIN_TABLE.get());
				output.accept(ModBlocks.TRAINBIN.get());
				output.accept(ModBlocks.LUGGAGERACK.get());
				output.accept(ModBlocks.STATIONBENCH.get());
				output.accept(ModBlocks.TICKETMACHINE.get());
				output.accept(ModBlocks.YELLOWLINE.get());
				output.accept(ModBlocks.BRAILLEINDUCTION.get());
				output.accept(ModBlocks.BRAILLECAUTION.get());
				output.accept(ModBlocks.BRAILLECAUTIONFULL.get());
				output.accept(ModBlocks.PLATFORMSIGNBASE.get());
				output.accept(ModBlocks.PLATFORMSIGN_1.get());
				output.accept(ModBlocks.PLATFORMSIGN_2.get());
				output.accept(ModBlocks.PLATFORMSIGN_3.get());
				output.accept(ModBlocks.PLATFORMSIGN_4.get());
				output.accept(ModBlocks.PLATFORMSIGN_5.get());
				output.accept(ModBlocks.PLATFORMSIGN_6.get());
				output.accept(ModBlocks.PLATFORMSIGN_7.get());
				output.accept(ModBlocks.PLATFORMSIGN_8.get());
				output.accept(ModBlocks.PLATFORMSIGN_9.get());
				output.accept(ModBlocks.PLATFORMSIGN_10.get());
				output.accept(ModBlocks.PLATFORMSIGN_1T.get());
				output.accept(ModBlocks.PLATFORMSIGN_2T.get());
				output.accept(ModBlocks.SBBBLUE.get());
				output.accept(ModBlocks.SBBDOORRED.get());
				output.accept(ModBlocks.ICDAYLINE_1.get());
				output.accept(ModBlocks.ICDAYLINE_2.get());
				output.accept(ModBlocks.ICDAYLINE_3.get());
				output.accept(ModBlocks.ICDAYLINE_4.get());
				output.accept(ModBlocks.TRENITALIALOGO_1.get());
				output.accept(ModBlocks.TRENITALIALOGOSMALL.get());
				output.accept(ModBlocks.TRENITALIALOGO_2.get());
				output.accept(ModBlocks.TRENITALIALOGO_3.get());
				output.accept(ModBlocks.TRENITALIALOGO_4.get());
				output.accept(ModBlocks.SBBLOGO.get());
				output.accept(ModBlocks.SBBLOGO_2.get());
				output.accept(ModBlocks.SBBLOGO_3.get());
				output.accept(ModBlocks.SBBLOGO_4.get());
				output.accept(ModBlocks.SBBRABE_514.get());
				output.accept(ModBlocks.SBBRABE_5142.get());
				output.accept(ModBlocks.SBBRABE_5143.get());
				output.accept(ModBlocks.SBBRABE_5144.get());
				output.accept(ModBlocks.SBBFLIRTLOGO_1.get());
				output.accept(ModBlocks.SBBFLIRTLOGO_2.get());
				output.accept(ModBlocks.SBBFLIRTLOGO_3.get());
				output.accept(ModBlocks.SBBFLIRTLOGO_4.get());
				output.accept(ModBlocks.DBLOGO_1.get());
				output.accept(ModBlocks.DBLOGO_2.get());
				output.accept(ModBlocks.DPR.get());
				output.accept(ModBlocks.XMPR_1.get());
				output.accept(ModBlocks.XMPR_2.get());
				output.accept(ModBlocks.XMPRBLUE.get());
				output.accept(ModBlocks.SIGNAL.get());
				output.accept(ModBlocks.SIGNAL_2.get());
				output.accept(ModBlocks.COPYCATSCHARFENBERGCOUPLER.get());
				output.accept(ModBlocks.SCHARFENBERGCOUPLER.get());
				output.accept(ModBlocks.SHORTSCHARFENBERGCOUPLER.get());
				output.accept(ModItems.IRONPOLE.get());
				output.accept(ModItems.DISPLAY.get());
					})
					.build());

	private ModCreativeTabs() {
	}
}
