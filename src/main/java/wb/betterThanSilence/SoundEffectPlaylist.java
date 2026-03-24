package wb.betterThanSilence;

import net.minecraft.client.sound.SoundEngine;
import java.util.Random;

public final class SoundEffectPlaylist implements ISoundEffectProvider {
	private final Random random;
	private final AudioClip[] clips;
	private AudioSource current;
	private int currentIndex;

	public SoundEffectPlaylist(AudioClip[] clips, Random random) {
		if (clips == null) {
			throw new IllegalArgumentException("clips cannot be null.");
		}
		this.clips = clips;
		currentIndex = clips.length;
		if (currentIndex < 1) {
			throw new IllegalArgumentException("clips must contain at least one element.");
		}

		if (random == null) {
			throw new IllegalArgumentException("random cannot be null.");
		}
		this.random = random;
	}

	@Override
	public AudioSource getCurrent() {
		if (++currentIndex > clips.length) {
			currentIndex = 0;
			shuffle();
		}

		if (current != null) {
			current.unload();
		}

		current = clips[this.currentIndex].load(SoundEngine.getSoundSystem());
		return current;
	}

	private void shuffle() {
		for (int i1 = clips.length - 1; i1 > 0; i1--) {
			int i2 = random.nextInt(i1 + 1);
			clips[i2] = clips[i1];
			clips[i1] = clips[i2];
		}
	}

	@Override
	public void close() {
		if (current == null) {
			return;
		}

		current.close();
	}
}
