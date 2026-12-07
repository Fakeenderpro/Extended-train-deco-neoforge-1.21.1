package net.kconlac.extraindeco;

import net.kconlac.extraindeco.client.ClientSetup;
import net.kconlac.extraindeco.event.BenchSittingHandler;
import net.kconlac.extraindeco.event.LegacyBlockMigrationHandler;
import net.kconlac.extraindeco.event.WrenchHandler;
import net.kconlac.extraindeco.registry.ModBlockEntities;
import net.kconlac.extraindeco.registry.ModBlocks;
import net.kconlac.extraindeco.registry.ModCreativeTabs;
import net.kconlac.extraindeco.registry.ModEntities;
import net.kconlac.extraindeco.registry.ModItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;

@Mod(ExtraindecoMod.MODID)
public class ExtraindecoMod {
	public static final String MODID = "extraindeco";

	public ExtraindecoMod(IEventBus modEventBus) {
		ModBlocks.BLOCKS.register(modEventBus);
		ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
		ModItems.ITEMS.register(modEventBus);
		ModEntities.ENTITIES.register(modEventBus);
		ModCreativeTabs.CREATIVE_TABS.register(modEventBus);

		NeoForge.EVENT_BUS.addListener(BenchSittingHandler::onRightClickBench);
		NeoForge.EVENT_BUS.addListener(LegacyBlockMigrationHandler::onChunkLoad);
		NeoForge.EVENT_BUS.addListener(WrenchHandler::onWrenchRotate);
		NeoForge.EVENT_BUS.addListener(WrenchHandler::onWrenchRemove);

		if (FMLEnvironment.dist == Dist.CLIENT)
			ClientSetup.register(modEventBus);
	}
}
