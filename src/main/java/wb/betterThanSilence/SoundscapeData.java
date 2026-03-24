package wb.betterThanSilence;

public final class SoundscapeData {
	public final int[] blockIds;
	public final PlaylistData playlist;
	public final AudioClip[] loops;
	public final float threshold;

	public SoundscapeData(int[] blockIds, PlaylistData playlist, AudioClip[] loops, float threshold) {
		if (playlist == null) {
			throw new IllegalArgumentException("playlist cannot be null.");
		}
		this.playlist = playlist;

		if (loops == null) {
			throw new IllegalArgumentException("loops cannot be null.");
		}
		this.loops = loops;

		if (blockIds == null) {
			throw new IllegalArgumentException("blockIds cannot be null.");
		}
		this.blockIds = blockIds;

		this.threshold = threshold;
	}
}
