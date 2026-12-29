package maxwag9.intriguing_adjustments.client.mixin;

import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin {

    @Shadow
    private EditBox searchBox;

    @Inject(method = "init()V", at = @At("TAIL"))
    private void intriguingAdjustments$initializeSearchFocus(CallbackInfo ci) {
        boolean enabled =
                IntriguingAdjustmentsConfig.isSearchClickToFocusRequired();

        this.searchBox.setCanLoseFocus(enabled);

        if (!enabled) {
            return;
        }

        CreativeModeInventoryScreen screen =
                (CreativeModeInventoryScreen) (Object) this;

        CreativeSearchFocusGuard.reset(screen);
        intriguingAdjustments$unfocusSearchBox();
    }

    @Inject(method = "containerTick()V", at = @At("TAIL"))
    private void intriguingAdjustments$enforceSearchFocus(CallbackInfo ci) {
        boolean enabled =
                IntriguingAdjustmentsConfig.isSearchClickToFocusRequired();

        this.searchBox.setCanLoseFocus(enabled);

        if (!enabled) {
            return;
        }

        CreativeModeInventoryScreen screen =
                (CreativeModeInventoryScreen) (Object) this;

        if (!CreativeSearchFocusGuard.isUnlocked(screen)) {
            intriguingAdjustments$unfocusSearchBox();
        }
    }

    @Inject(
            method = "mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z",
            at = @At("HEAD")
    )
    private void intriguingAdjustments$beginMouseClick(
            MouseButtonEvent event,
            boolean doubleClick,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!IntriguingAdjustmentsConfig.isSearchClickToFocusRequired()) {
            return;
        }

        CreativeModeInventoryScreen screen =
                (CreativeModeInventoryScreen) (Object) this;

        boolean clickedSearchBox =
                this.searchBox.isMouseOver(event.x(), event.y());

        CreativeSearchFocusGuard.beginMouseClick(
                screen,
                clickedSearchBox
        );

        if (!clickedSearchBox) {
            intriguingAdjustments$unfocusSearchBox();
        }
    }

    @Inject(
            method = "mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z",
            at = @At("RETURN")
    )
    private void intriguingAdjustments$finishMouseClick(
            MouseButtonEvent event,
            boolean doubleClick,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!IntriguingAdjustmentsConfig.isSearchClickToFocusRequired()) {
            return;
        }

        CreativeModeInventoryScreen screen =
                (CreativeModeInventoryScreen) (Object) this;

        boolean clickedSearchBox =
                this.searchBox.isMouseOver(event.x(), event.y());

        CreativeSearchFocusGuard.finishMouseClick(
                screen,
                this.searchBox.isFocused()
        );

        if (!clickedSearchBox) {
            intriguingAdjustments$unfocusSearchBox();
        }
    }

    @Inject(method = "removed()V", at = @At("TAIL"))
    private void intriguingAdjustments$cleanup(CallbackInfo ci) {
        CreativeSearchFocusGuard.forget(
                (CreativeModeInventoryScreen) (Object) this
        );
    }

    @Unique
    private void intriguingAdjustments$unfocusSearchBox() {
        this.searchBox.setFocused(false);

        Screen screen = (Screen) (Object) this;

        if (screen.getFocused() == this.searchBox) {
            screen.setFocused(null);
        }
    }
}