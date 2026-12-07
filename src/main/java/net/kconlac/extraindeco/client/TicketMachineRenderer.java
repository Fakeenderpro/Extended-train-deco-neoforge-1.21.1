package net.kconlac.extraindeco.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.kconlac.extraindeco.blockentity.TicketMachineBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.model.data.ModelData;

public class TicketMachineRenderer implements BlockEntityRenderer<TicketMachineBlockEntity> {

	public TicketMachineRenderer(BlockEntityRendererProvider.Context context) {
	}

	@Override
	public void render(TicketMachineBlockEntity blockEntity, float partialTick, PoseStack poseStack,
			MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
		Level level = blockEntity.getLevel();
		if (level == null)
			return;
		BlockState state = blockEntity.getBlockState();
		BlockPos pos = blockEntity.getBlockPos();
		BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
		BakedModel model = dispatcher.getBlockModel(state);
		RandomSource random = RandomSource.create(42L);

		poseStack.pushPose();
		poseStack.translate(0.0, 1.0, 0.0);
		for (RenderType renderType : model.getRenderTypes(state, random, ModelData.EMPTY)) {
			VertexConsumer consumer = bufferSource.getBuffer(renderType);
			dispatcher.getModelRenderer().tesselateWithoutAO(level, model, state, pos,
					poseStack, consumer, false, random, pos.asLong(),
					packedOverlay, ModelData.EMPTY, renderType);
		}
		poseStack.popPose();
	}

	@Override
	public boolean shouldRenderOffScreen(TicketMachineBlockEntity blockEntity) {
		return true;
	}

	@Override
	public AABB getRenderBoundingBox(TicketMachineBlockEntity blockEntity) {
		return new AABB(blockEntity.getBlockPos()).inflate(0.5, 0.0, 0.5).expandTowards(0.0, 2.0, 0.0);
	}

	@Override
	public int getViewDistance() {
		return Minecraft.getInstance().options.getEffectiveRenderDistance() * 16;
	}
}
