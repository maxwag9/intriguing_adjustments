package maxwag9.intriguing_adjustments.client.config;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Locale;

public final class IntriguingAdjustmentsConfigScreen {
    private IntriguingAdjustmentsConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return YetAnotherConfigLib.createBuilder()
                .title(Component.literal("Intriguing Adjustments"))
                .category(
                        ConfigCategory.createBuilder()
                                .name(Component.literal("Enderman"))
                                .option(
                                        Option.<Integer>createBuilder()
                                                .name(Component.literal(
                                                        "Gaze Detection Range"
                                                ))
                                                .description(
                                                        OptionDescription.of(
                                                                Component.literal(
                                                                        "Maximum distance at which an Enderman can detect your gaze. Set to 0 for unlimited range."
                                                                )
                                                        )
                                                )
                                                .binding(
                                                        IntriguingAdjustmentsConfig.DEFAULT_ENDERMAN_GAZE_RANGE,
                                                        IntriguingAdjustmentsConfig::getEndermanGazeRange,
                                                        IntriguingAdjustmentsConfig::setEndermanGazeRange
                                                )
                                                .controller(opt ->
                                                        IntegerSliderControllerBuilder.create(opt)
                                                                .range(0, 2048)
                                                                .step(1)
                                                                .formatValue(value ->
                                                                        Component.literal(
                                                                                value == 0
                                                                                        ? "Unlimited"
                                                                                        : value + " blocks"
                                                                        )
                                                                )
                                                )
                                                .build()
                                )
                                .option(
                                        Option.<Integer>createBuilder()
                                                .name(Component.literal(
                                                        "Gaze Activation Time"
                                                ))
                                                .description(
                                                        OptionDescription.of(
                                                                Component.literal(
                                                                        "How long you must stare at an Enderman before it becomes aggressive. 20 ticks equal one second."
                                                                )
                                                        )
                                                )
                                                .binding(
                                                        IntriguingAdjustmentsConfig.DEFAULT_ENDERMAN_ACTIVATION_TICKS,
                                                        IntriguingAdjustmentsConfig::getEndermanActivationTicks,
                                                        IntriguingAdjustmentsConfig::setEndermanActivationTicks
                                                )
                                                .controller(opt ->
                                                        IntegerSliderControllerBuilder.create(opt)
                                                                .range(0, 200)
                                                                .step(1)
                                                                .formatValue(value ->
                                                                        Component.literal(
                                                                                String.format(
                                                                                        Locale.ROOT,
                                                                                        "%.2f seconds",
                                                                                        value / 20.0
                                                                                )
                                                                        )
                                                                )
                                                )
                                                .build()
                                )
                                .build()
                )
                .category(
                        ConfigCategory.createBuilder()
                                .name(Component.literal("Inventory"))
                                .option(
                                        Option.<Boolean>createBuilder()
                                                .name(Component.literal("Require Click to Focus Search"))
                                                .description(
                                                        OptionDescription.of(
                                                                Component.literal(
                                                                        "Search fields in recipe books and creative inventory require a mouse click before they accept keyboard input."
                                                                )
                                                        )
                                                )
                                                .binding(
                                                        IntriguingAdjustmentsConfig.DEFAULT_SEARCH_CLICK_TO_FOCUS_REQUIRED,
                                                        IntriguingAdjustmentsConfig::isSearchClickToFocusRequired,
                                                        IntriguingAdjustmentsConfig::setSearchClickToFocusRequired
                                                )
                                                .controller(TickBoxControllerBuilder::create)
                                                .build()
                                )
                                .build()
                )
                .save(IntriguingAdjustmentsConfig::save)
                .build()
                .generateScreen(parent);
    }
}