package net.kconlac.extraindeco.client;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.decoration.copycat.CopycatModel;
import com.simibubi.create.foundation.model.BakedModelHelper;
import com.simibubi.create.foundation.model.BakedQuadHelper;
import net.kconlac.extraindeco.block.CopycatScharfenbergCouplerBlock;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.model.data.ModelData;

public class CopycatScharfenbergCouplerModel extends CopycatModel {
	private static final AABB PLATE_NORTH = new AABB(0, 4 / 16.0, 13 / 16.0, 1, 1, 1);
	private static final AABB PLATE_EAST = new AABB(0, 4 / 16.0, 0, 3 / 16.0, 1, 1);
	private static final AABB PLATE_SOUTH = new AABB(0, 4 / 16.0, 0, 1, 1, 3 / 16.0);
	private static final AABB PLATE_WEST = new AABB(13 / 16.0, 4 / 16.0, 0, 1, 1, 1);

	private static final double TOLERANCE = 1 / 64.0;

	public CopycatScharfenbergCouplerModel(BakedModel originalModel) {
		super(originalModel);
	}

	@Override
	public ChunkRenderTypeSet getRenderTypes(BlockState state, RandomSource rand, ModelData data) {
		BlockState material = getMaterial(data);
		if (AllBlocks.COPYCAT_BASE.has(material))
			return originalModel.getRenderTypes(state, rand, ModelData.EMPTY);
		return getModelOf(material).getRenderTypes(material, rand, ModelData.EMPTY);
	}

	@Override
	protected List<BakedQuad> getCroppedQuads(BlockState state, Direction side, RandomSource rand,
			BlockState material, ModelData wrappedData, RenderType renderType) {
		List<BakedQuad> originalQuads = originalModel.getQuads(state, side, rand, wrappedData, renderType);
		if (originalQuads.isEmpty())
			return originalQuads;

		AABB plate = plateFor(state);
		BakedModel materialModel = getModelOf(material);
		List<BakedQuad> result = new ArrayList<>(originalQuads.size());
		Set<Direction> handled = new HashSet<>();

		for (BakedQuad quad : originalQuads) {
			if (!isPlateQuad(quad, plate)) {
				result.add(quad);
				continue;
			}

			Direction direction = quad.getDirection();
			if (!handled.add(direction))
				continue;

			for (BakedQuad materialQuad : materialModel.getQuads(material, direction, rand, wrappedData, renderType)) {
				result.add(BakedQuadHelper.cloneWithCustomGeometry(materialQuad,
						BakedModelHelper.cropAndMove(materialQuad.getVertices(), materialQuad.getSprite(), plate, Vec3.ZERO)));
			}
		}

		return result;
	}

	private static AABB plateFor(BlockState state) {
		Direction facing = state.getOptionalValue(CopycatScharfenbergCouplerBlock.FACING).orElse(Direction.NORTH);
		return switch (facing) {
			case EAST -> PLATE_EAST;
			case SOUTH -> PLATE_SOUTH;
			case WEST -> PLATE_WEST;
			default -> PLATE_NORTH;
		};
	}

	private static boolean isPlateQuad(BakedQuad quad, AABB plate) {
		int[] vertices = quad.getVertices();
		Vec3 center = BakedQuadHelper.getXYZ(vertices, 0)
				.add(BakedQuadHelper.getXYZ(vertices, 1))
				.add(BakedQuadHelper.getXYZ(vertices, 2))
				.add(BakedQuadHelper.getXYZ(vertices, 3))
				.scale(0.25);
		return plate.inflate(TOLERANCE).contains(center);
	}
}
