package wb.betterThanSilence;

public final class PlaylistData {
	public final float minInterval;
	public final float maxInterval;
	public final AudioClip[] clips;

	public PlaylistData(float minInterval, float maxInterval, AudioClip[] clips) {
		this.minInterval = minInterval;
		this.maxInterval = maxInterval;
		this.clips = clips;
	}
}
