package dev.keyboardlook.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Tiny settings holder, saved as config/keyboardlook.properties.
 * No external library needed, so the mod still works if Cloth Config is not installed.
 */
public final class KeyboardLookConfig {
	public static final int MIN_SPEED = 10;
	public static final int MAX_SPEED = 360;
	public static final int DEFAULT_SPEED = 120;

	/** Turn speed in degrees per second. */
	public static int speed = DEFAULT_SPEED;
	/** Swap the up and down keys. */
	public static boolean invertY = false;

	private static Path file() {
		return FabricLoader.getInstance().getConfigDir().resolve("keyboardlook.properties");
	}

	public static void load() {
		Path path = file();
		if (!Files.exists(path)) {
			save();
			return;
		}
		Properties props = new Properties();
		try (InputStream in = Files.newInputStream(path)) {
			props.load(in);
			speed = clampSpeed(Integer.parseInt(props.getProperty("speed", String.valueOf(DEFAULT_SPEED)).trim()));
			invertY = Boolean.parseBoolean(props.getProperty("invertY", "false").trim());
		} catch (IOException | NumberFormatException e) {
			KeyboardLookClient.LOGGER.warn("Could not read {}, using defaults", path, e);
			speed = DEFAULT_SPEED;
			invertY = false;
		}
	}

	public static void save() {
		Properties props = new Properties();
		props.setProperty("speed", String.valueOf(clampSpeed(speed)));
		props.setProperty("invertY", String.valueOf(invertY));
		try (OutputStream out = Files.newOutputStream(file())) {
			props.store(out, "Keyboard Look settings (speed = degrees per second)");
		} catch (IOException e) {
			KeyboardLookClient.LOGGER.warn("Could not save {}", file(), e);
		}
	}

	private static int clampSpeed(int value) {
		return Math.max(MIN_SPEED, Math.min(MAX_SPEED, value));
	}

	private KeyboardLookConfig() {
	}
}
