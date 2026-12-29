package maxwag9.intriguing_adjustments.client;

import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;

public class IntriguingAdjustmentsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (IntriguingAdjustmentsConfig.isSearchClickToFocusRequired()
                    && screen instanceof AbstractRecipeBookScreen<?>) {
                screen.setFocused(null);
            }
        });
    }
}