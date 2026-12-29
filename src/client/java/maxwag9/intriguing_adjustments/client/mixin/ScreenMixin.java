package maxwag9.intriguing_adjustments.client.mixin;

import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenMixin {

    @Inject(
            method = "setInitialFocus()V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void intriguingAdjustments$preventCreativeInitialFocus(
            CallbackInfo ci
    ) {
        Screen screen = (Screen) (Object) this;

        if (!(screen instanceof CreativeModeInventoryScreen creativeScreen)) {
            return;
        }

        if (!IntriguingAdjustmentsConfig.isSearchClickToFocusRequired()) {
            return;
        }

        ((CreativeModeInventoryScreenAccessor) creativeScreen)
                .intriguingAdjustments$getSearchBox()
                .setFocused(false);

        ((Screen) (Object) this).setFocused(null);

        ci.cancel();
    }

    @Inject(
            method = "init(II)V",
            at = @At("TAIL")
    )
    private void intriguingAdjustments$clearCreativeInitialFocus(
            int width,
            int height,
            CallbackInfo ci
    ) {
        Screen screen = (Screen) (Object) this;

        if (!(screen instanceof CreativeModeInventoryScreen creativeScreen)) {
            return;
        }

        if (!IntriguingAdjustmentsConfig.isSearchClickToFocusRequired()) {
            return;
        }

        ((CreativeModeInventoryScreenAccessor) creativeScreen)
                .intriguingAdjustments$getSearchBox()
                .setFocused(false);

        screen.setFocused(null);
    }
}