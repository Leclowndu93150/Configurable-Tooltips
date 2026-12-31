package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.RevealKey;
import net.minecraft.client.Minecraft;

final class ModifierKeys {
    private ModifierKeys() {
    }

    static boolean isHeld(RevealKey key) {
        Minecraft minecraft = Minecraft.getInstance();
        return key != RevealKey.NONE && minecraft.isSameThread() && switch (key) {
            case NONE -> false;
            case SHIFT -> minecraft.hasShiftDown();
            case CONTROL -> minecraft.hasControlDown();
            case ALT -> minecraft.hasAltDown();
        };
    }
}
