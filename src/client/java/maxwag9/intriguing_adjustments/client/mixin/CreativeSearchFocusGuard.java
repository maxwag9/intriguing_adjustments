package maxwag9.intriguing_adjustments.client.mixin;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;

import java.util.Map;
import java.util.WeakHashMap;

public final class CreativeSearchFocusGuard {

    private static final Map<CreativeModeInventoryScreen, Boolean> UNLOCKED =
            new WeakHashMap<>();

    private static final ThreadLocal<CreativeModeInventoryScreen> CLICKING_SCREEN =
            new ThreadLocal<>();

    private static final ThreadLocal<Boolean> CLICKING_SEARCH_BOX =
            new ThreadLocal<>();

    private CreativeSearchFocusGuard() {
    }

    public static void reset(CreativeModeInventoryScreen screen) {
        UNLOCKED.put(screen, false);
    }

    public static void beginMouseClick(
            CreativeModeInventoryScreen screen,
            boolean clickedSearchBox
    ) {
        CLICKING_SCREEN.set(screen);
        CLICKING_SEARCH_BOX.set(clickedSearchBox);

        if (!clickedSearchBox) {
            UNLOCKED.put(screen, false);
        }
    }

    public static void finishMouseClick(
            CreativeModeInventoryScreen screen,
            boolean searchBoxFocused
    ) {
        if (CLICKING_SCREEN.get() != screen) {
            return;
        }

        if (Boolean.TRUE.equals(CLICKING_SEARCH_BOX.get())
                && searchBoxFocused) {
            UNLOCKED.put(screen, true);
        } else {
            UNLOCKED.put(screen, false);
        }

        CLICKING_SCREEN.remove();
        CLICKING_SEARCH_BOX.remove();
    }

    public static boolean mayFocus(CreativeModeInventoryScreen screen) {
        boolean clickedSearchBox =
                CLICKING_SCREEN.get() == screen
                        && Boolean.TRUE.equals(CLICKING_SEARCH_BOX.get());

        return clickedSearchBox || Boolean.TRUE.equals(UNLOCKED.get(screen));
    }

    public static boolean isUnlocked(CreativeModeInventoryScreen screen) {
        return Boolean.TRUE.equals(UNLOCKED.get(screen));
    }

    public static void forget(CreativeModeInventoryScreen screen) {
        UNLOCKED.remove(screen);
    }
}