package net.kconlac.extraindeco.client;

import java.util.Map;

import net.kconlac.extraindeco.registry.ModBlocks;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.event.ModelEvent;

public final class CopycatScharfenbergCouplerModelHook {

	public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
		Map<ModelResourceLocation, BakedModel> models = event.getModels();
		Block block = ModBlocks.COPYCATSCHARFENBERGCOUPLER.get();

		for (BlockState state : block.getStateDefinition().getPossibleStates()) {
			ModelResourceLocation key = BlockModelShaper.stateToModelLocation(state);
			BakedModel original = models.get(key);
			if (original == null || original instanceof CopycatScharfenbergCouplerModel)
				continue;
			models.put(key, new CopycatScharfenbergCouplerModel(original));
		}
	}

	private CopycatScharfenbergCouplerModelHook() {
	}
}
