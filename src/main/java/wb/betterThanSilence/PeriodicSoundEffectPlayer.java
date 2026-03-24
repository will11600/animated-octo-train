package wb.betterThanSilence;

import net.minecraft.core.util.helper.Time;
import paulscode.sound.SoundSystem;

import java.util.Optional;
import java.util.Random;

public final class PeriodicSoundEffectPlayer implements IUpdatable, AutoCloseable {
	private static final int ticksPerSecond = 20;

	private final ISoundEffectProvider provider;
	private final Random random;
	private final float minInterval;
	private final float maxInterval;
	private long nextPlayTime;

	public PeriodicSoundEffectPlayer(
		ISoundEffectProvider provider,
		Random random,
		float minInterval,
		float maxInterval) {
		if (provider == null) {
			throw new IllegalArgumentException("provider cannot be null.");
		}
		this.provider = provider;

		if (random == null) {
			throw new IllegalArgumentException("random cannot be null.");
		}
		this.random = random;

		if (minInterval < 0.0f || minInterval > maxInterval) {
			throw new IllegalArgumentException("minInterval must be a non-negative number, less than maxInterval.");
		}
		this.minInterval = minInterval;
		this.maxInterval = maxInterval;

		nextPlayTime = secondsToTicks(randomIntervalSeconds()) + Time.now();
	}

	public void update(long currentTicks) {
		if (currentTicks < nextPlayTime) {
			return;
		}

		AudioSource source = provider.getCurrent();
		source.play();

		float delaySeconds = randomIntervalSeconds() + source.durationSeconds;
		nextPlayTime = (secondsToTicks(delaySeconds) * ticksPerSecond) + currentTicks;
	}

	private float randomIntervalSeconds() {
		float r = Math.abs(random.nextFloat() - 0.5f);
		return minInterval + (maxInterval - minInterval) * ((r * r) * 2.0f);
	}

	@Override
	public void close() throws Exception {
		provider.close();
	}

	public static Optional<PeriodicSoundEffectPlayer> TryCreate(PlaylistData data, SoundSystem soundSystem) {
		if (data == null || data.clips == null || data.clips.length < 1) {
			return Optional.empty();
		}

		Random randomNumberGenerator = soundSystem.randomNumberGenerator;
		SoundEffectPlaylist playlist = new SoundEffectPlaylist(data.clips, randomNumberGenerator);
		PeriodicSoundEffectPlayer player = new PeriodicSoundEffectPlayer(
			playlist, randomNumberGenerator, data.minInterval, data.maxInterval);
		return Optional.of(player);
	}

	private static long secondsToTicks(float seconds) {
		return (long)(seconds + 0.5f) * ticksPerSecond;
	}
}
