package wb.betterThanSilence;

import paulscode.sound.SoundSystem;

public final class AudioClip {
	public final String id;
	public final String path;
	public final float durationSeconds;

	public AudioClip(String id, String path, float durationSeconds) {
		this.id = id;
		this.path = path;
		this.durationSeconds = durationSeconds;
	}

	public AudioSource load(SoundSystem soundSystem) {
		AudioSource source = new AudioSource(id, path, soundSystem, durationSeconds);
		source.load();
		return source;
	}
}
