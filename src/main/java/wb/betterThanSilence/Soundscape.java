package wb.betterThanSilence;

import net.minecraft.client.sound.SoundEngine;
import paulscode.sound.SoundSystem;
import java.util.HashSet;
import java.util.Optional;

public final class Soundscape implements AutoCloseable {
	public final SoundscapeData data;
	public final float invThreshold;
	public int blockCount;
	public float weight;
	private final HashSet<AutoCloseable> sounds;

	public Soundscape(SoundscapeData data) {
		if (data == null) {
			throw new IllegalArgumentException("data cannot be null.");
		}
		this.data = data;
		this.invThreshold = 1.0f / data.threshold;

		SoundSystem soundSystem = SoundEngine.getSoundSystem();
		if (soundSystem == null) {
			throw new IllegalStateException("SoundSystem was null.");
		}

		sounds = new HashSet<>();
		for (AudioClip clip : data.loops) {
			AudioSource source = clip.load(soundSystem);
			sounds.add(source);
		}

		Optional<PeriodicSoundEffectPlayer> player = PeriodicSoundEffectPlayer.TryCreate(
			data.playlist, soundSystem);
		player.ifPresent(sounds::add);
	}

	public void countQualifyingBlocks(int blockId) {
		for (int id : data.blockIds) {
			if (id != blockId) {
				continue;
			}
			blockCount++;
			break;
		}
	}

	@Override
	public void close() throws Exception {
		for (AutoCloseable closable : sounds) {
			closable.close();
		}
	}
}
