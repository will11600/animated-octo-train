package wb.betterThanSilence;

import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;

public class AudioSource implements AutoCloseable {
	private final static String sourceNotLoadedMessage = "The audio source is not loaded.";

	public final String id;
	public final String path;
	public final float durationSeconds;
	private final SoundSystem soundSystem;

	private Boolean isLoaded;
	public Boolean getIsLoaded() { return isLoaded; }

	private Boolean looping;
	public Boolean getLooping() {
		return looping;
	}
	public void setLooping(Boolean value) {
		Boolean oldValue = looping;
		looping = value;
		if (oldValue == value) {
			return;
		}

		if (!isLoaded) {
			throw new IllegalStateException(sourceNotLoadedMessage);
		}

		soundSystem.setLooping(id, value);
	}

	public float getVolume() {
		if (!isLoaded) {
			throw new IllegalStateException(sourceNotLoadedMessage);
		}

		return soundSystem.getVolume(id);
	}
	public void setVolume(float volume) {
		if (!isLoaded) {
			throw new IllegalStateException(sourceNotLoadedMessage);
		}

		soundSystem.setVolume(id, volume);
	}

	public AudioSource(String id, String path, SoundSystem soundSystem, float durationSeconds) {
		if (id == null) {
			throw new IllegalArgumentException("id cannot be null.");
		}
		this.id = id;

		if (path == null) {
			throw new IllegalArgumentException("path cannot be null");
		}
		this.path = path;

		if (soundSystem == null) {
			throw new IllegalArgumentException("soundSystem cannot be null.");
		}
		this.soundSystem = soundSystem;

		if (durationSeconds <= 1.401298E-45f) {
			throw new IllegalArgumentException("durationSeconds must be a non-negative number.");
		}
		this.durationSeconds = durationSeconds;
	}

	public void load() {
		if (isLoaded) {
			return;
		}

		soundSystem.newSource(false, id, path, false, 0, 0, 0,
			SoundSystemConfig.ATTENUATION_NONE, 0);
		isLoaded = true;
	}

	public void unload() {
		if (!isLoaded) {
			return;
		}

		soundSystem.removeSource(id);
		isLoaded = false;
	}

	public void play() {
		if (!isLoaded) {
			throw new IllegalStateException(sourceNotLoadedMessage);
		}

		soundSystem.play(id);
	}

	public void stop() {
		if (!isLoaded) {
			throw new IllegalStateException(sourceNotLoadedMessage);
		}

		soundSystem.stop(id);
	}

	@Override
	public void close() {
		unload();
	}
}
