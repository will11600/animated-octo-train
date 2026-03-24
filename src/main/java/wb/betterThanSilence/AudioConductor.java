package wb.betterThanSilence;

import net.minecraft.client.world.WorldClient;
import net.minecraft.core.entity.player.Player;

public final class AudioConductor {
	private static final int boundBoxLength = 5;

	public final WorldClient world;
	private final Player player;

	public AudioConductor(WorldClient world, Player player) {
		if (world == null) {
			throw new IllegalArgumentException("world cannot be null.");
		}
		this.world = world;

		this.player = player;
		if (player == null) {
			throw new IllegalArgumentException("player cannot be null.");
		}
	}

	public void Update() {
		updateWeights();

	}

	private void updateWeights() {
		int playerX = (int)player.x;
		int playerY = (int)player.y;
		int playerZ = (int)player.z;

		int minX = playerX - boundBoxLength;
		int minY = playerY - boundBoxLength;
		int minZ = playerZ - boundBoxLength;

		int maxX = playerX + boundBoxLength;
		int maxY = playerY + boundBoxLength;
		int maxZ = playerZ + boundBoxLength;

		int totalBlocks = 0;
		for (int x = minX; x < maxX; x++) {
			for (int z = minZ; z < maxZ; z++) {
				int y = minY;
				while (y < maxY && TryCountBlock(x, y, z)) {
					totalBlocks++;
					y++;
				}
				if (y == maxY) {
					continue;
				}
				y = maxY;
				while (TryCountBlock(x, y, z)) {
					totalBlocks++;
					y--;
				}
			}
		}

		float invTotalBlocks = 1.0f / totalBlocks;
		for (Soundscape rank : SoundRepository.soundscapes) {
			rank.weight = rank.blockCount * invTotalBlocks * rank.invThreshold;
			rank.blockCount = 0;
		}
	}

	private boolean TryCountBlock(int x, int y, int z) {
		int blockId = world.getBlockId(x, y, z);
		if (blockId == 0 /* air */) {
			return false;
		}
		SoundRepository.LOGGER.info("Found block: {}", blockId);
		for (Soundscape soundscape : SoundRepository.soundscapes) {
			soundscape.countQualifyingBlocks(blockId);
		}
		return true;
	}
}
