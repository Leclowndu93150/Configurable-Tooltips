package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.RevealKey;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

final class ModifierKeys {
    private ModifierKeys() {
    }

    static boolean isHeld(RevealKey key) {
        return key != RevealKey.NONE && Minecraft.getInstance().isSameThread() && switch (key) {
            case NONE -> false;
            case SHIFT -> Screen.hasShiftDown();
            case CONTROL -> Screen.hasControlDown();
            case ALT -> Screen.hasAltDown();
        };
    }
}
