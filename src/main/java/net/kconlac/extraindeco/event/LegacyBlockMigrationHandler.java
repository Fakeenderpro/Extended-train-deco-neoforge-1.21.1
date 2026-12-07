package net.kconlac.extraindeco.event;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.kconlac.extraindeco.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.neoforged.neoforge.event.level.ChunkEvent;

public final class LegacyBlockMigrationHandler {

	private static final String DATA_NAME = "extraindeco_ticketmachine_migration";
	private static final String LEGACY_MOVED_KEY = "migrated_chunks";
	private static final String MOVED_MACHINE_KEY = "moved_machine_chunks";
	private static final String ROTATED_BIN_KEY = "rotated_bin_chunks";

	public static void onChunkLoad(ChunkEvent.Load event) {
		if (!(event.getLevel() instanceof ServerLevel level) || !(event.getChunk() instanceof LevelChunk chunk))
			return;
		MigrationData data = migrationData(level);
		long chunkKey = chunk.getPos().toLong();
		boolean moveMachine = !data.movedMachineChunks.contains(chunkKey);
		boolean rotateBin = !data.rotatedBinChunks.contains(chunkKey);
		if (moveMachine)
			data.movedMachineChunks.add(chunkKey);
		if (rotateBin)
			data.rotatedBinChunks.add(chunkKey);
		if (moveMachine || rotateBin)
			data.setDirty();

		LevelChunkSection[] sections = chunk.getSections();
		for (int i = 0; i < sections.length; i++) {
			LevelChunkSection section = sections[i];
			if (section.hasOnlyAir()
					|| !section.maybeHas(state -> state.is(ModBlocks.TICKETMACHINE.get()) || state.is(ModBlocks.TRAINBIN.get())))
				continue;
			int baseY = SectionPos.sectionToBlockCoord(chunk.getSectionYFromSectionIndex(i));
			for (int y = 0; y < 16; y++) {
				for (int z = 0; z < 16; z++) {
					for (int x = 0; x < 16; x++) {
						BlockState state = section.getBlockState(x, y, z);
						if (state.is(ModBlocks.TRAINBIN.get())) {
							if (rotateBin) {
								BlockPos pos = blockPos(chunk, baseY, x, y, z);
								level.setBlock(pos, state.rotate(Rotation.CLOCKWISE_180), Block.UPDATE_ALL);
							}
						} else if (state.is(ModBlocks.TICKETMACHINE.get())) {
							BlockPos pos = blockPos(chunk, baseY, x, y, z);
							if (moveMachine)
								pos = moveMachineDown(level, pos);
							level.getBlockEntity(pos);
							level.blockEntityChanged(pos);
						}
					}
				}
			}
		}
	}

	private static BlockPos blockPos(LevelChunk chunk, int baseY, int x, int y, int z) {
		return new BlockPos(chunk.getPos().getBlockX(x), baseY + y, chunk.getPos().getBlockZ(z));
	}

	private static BlockPos moveMachineDown(ServerLevel level, BlockPos pos) {
		BlockPos below = pos.below();
		BlockState belowState = level.getBlockState(below);
		if (!belowState.isAir() && !belowState.canBeReplaced())
			return pos;
		level.setBlock(below, level.getBlockState(pos), Block.UPDATE_ALL);
		level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
		return below;
	}

	private static MigrationData migrationData(ServerLevel level) {
		DimensionDataStorage storage = level.getDataStorage();
		return storage.computeIfAbsent(new SavedData.Factory<>(MigrationData::new, MigrationData::load), DATA_NAME);
	}

	private static final class MigrationData extends SavedData {
		private final LongSet movedMachineChunks = new LongOpenHashSet();
		private final LongSet rotatedBinChunks = new LongOpenHashSet();

		private static MigrationData load(CompoundTag tag, HolderLookup.Provider registries) {
			MigrationData data = new MigrationData();
			for (long chunk : tag.getLongArray(LEGACY_MOVED_KEY))
				data.movedMachineChunks.add(chunk);
			for (long chunk : tag.getLongArray(MOVED_MACHINE_KEY))
				data.movedMachineChunks.add(chunk);
			for (long chunk : tag.getLongArray(ROTATED_BIN_KEY))
				data.rotatedBinChunks.add(chunk);
			return data;
		}

		@Override
		public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
			tag.putLongArray(MOVED_MACHINE_KEY, movedMachineChunks.toLongArray());
			tag.putLongArray(ROTATED_BIN_KEY, rotatedBinChunks.toLongArray());
			return tag;
		}
	}

	private LegacyBlockMigrationHandler() {
	}
}
