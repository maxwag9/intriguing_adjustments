package maxwag9.intriguing_adjustments.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class IntriguingAdjustmentsConfig {
    public static final int DEFAULT_ENDERMAN_GAZE_RANGE = 0;
    public static final int DEFAULT_ENDERMAN_ACTIVATION_TICKS = 5;

    private static final int MAX_GAZE_RANGE = 2048;
    private static final int MAX_ACTIVATION_TICKS = 200;

    private static final Logger LOGGER =
            LoggerFactory.getLogger("Intriguing Adjustments");

    private static final Gson GSON =
            new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

    private static final Path CONFIG_PATH =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve("intriguing_adjustments.json");

    private static volatile int endermanGazeRange =
            DEFAULT_ENDERMAN_GAZE_RANGE;

    private static volatile int endermanActivationTicks =
            DEFAULT_ENDERMAN_ACTIVATION_TICKS;

    private IntriguingAdjustmentsConfig() {
    }

    public static void load() {
        if (Files.notExists(CONFIG_PATH)) {
            save();
            return;
        }

        try (Reader reader = Files.newBufferedReader(
                CONFIG_PATH,
                StandardCharsets.UTF_8
        )) {
            Settings settings = GSON.fromJson(reader, Settings.class);

            if (settings != null) {
                endermanGazeRange = clamp(
                        settings.endermanGazeRange,
                        0,
                        MAX_GAZE_RANGE
                );

                endermanActivationTicks = clamp(
                        settings.endermanActivationTicks,
                        0,
                        MAX_ACTIVATION_TICKS
                );
            }
        } catch (IOException | JsonParseException exception) {
            LOGGER.error(
                    "Failed to load Intriguing Adjustments configuration",
                    exception
            );
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());

            Settings settings = new Settings();
            settings.endermanGazeRange = endermanGazeRange;
            settings.endermanActivationTicks = endermanActivationTicks;

            try (Writer writer = Files.newBufferedWriter(
                    CONFIG_PATH,
                    StandardCharsets.UTF_8
            )) {
                GSON.toJson(settings, writer);
            }
        } catch (IOException exception) {
            LOGGER.error(
                    "Failed to save Intriguing Adjustments configuration",
                    exception
            );
        }
    }

    public static int getEndermanGazeRange() {
        return endermanGazeRange;
    }

    public static void setEndermanGazeRange(int value) {
        endermanGazeRange = clamp(value, 0, MAX_GAZE_RANGE);
    }

    public static int getEndermanActivationTicks() {
        return endermanActivationTicks;
    }

    public static void setEndermanActivationTicks(int value) {
        endermanActivationTicks = clamp(
                value,
                0,
                MAX_ACTIVATION_TICKS
        );
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static final class Settings {
        private int endermanGazeRange =
                DEFAULT_ENDERMAN_GAZE_RANGE;

        private int endermanActivationTicks =
                DEFAULT_ENDERMAN_ACTIVATION_TICKS;
    }
}