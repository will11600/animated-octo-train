package wb.betterThanSilence;

public interface ISoundEffectProvider extends AutoCloseable {
	public AudioSource getCurrent();
}
