package wb.betterThanSilence;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.util.GameStartEntrypoint;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class SoundRepository implements ClientModInitializer, GameStartEntrypoint {
	public static final String MOD_ID = "Better_than_silence";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final ArrayList<Soundscape> soundscapes = new ArrayList<>();

	@Override
	public void onInitializeClient() {
		LOGGER.info("Better Than Silence initialized.");
	}

	@Override
	public void beforeGameStart() {
		Path path = Paths.get("test.txt");
		try {
			Files.createFile(path);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public void afterGameStart() {
		LOGGER.info("STARTED");
	}
}
