package maxwag9.intriguing_adjustments;

import maxwag9.intriguing_adjustments.block.ModBlocks;
import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IntriguingAdjustments implements ModInitializer {
	public static final String MOD_ID = "intriguing-adjustments";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello, loading Intriguing Assjustments by maxwag9!");
        IntriguingAdjustmentsConfig.load();
        ModBlocks.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
