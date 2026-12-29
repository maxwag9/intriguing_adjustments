package maxwag9.intriguing_adjustments.client.mixin;

import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EditBox.class)
public abstract class EditBoxMixin {

    @Inject(
            method = "setFocused(Z)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void intriguingAdjustments$blockAutomaticCreativeSearchFocus(
            boolean focused,
            CallbackInfo ci
    ) {
        if (!focused
                || !IntriguingAdjustmentsConfig.isSearchClickToFocusRequired()) {
            return;
        }

        Screen currentScreen = Minecraft.getInstance().gui.screen();

        if (!(currentScreen instanceof CreativeModeInventoryScreen creativeScreen)) {
            return;
        }

        EditBox creativeSearchBox =
                ((CreativeModeInventoryScreenAccessor) creativeScreen)
                        .intriguingAdjustments$getSearchBox();

        if (creativeSearchBox != (Object) this) {
            return;
        }

        if (!CreativeSearchFocusGuard.mayFocus(creativeScreen)) {
            ci.cancel();
        }
    }
}