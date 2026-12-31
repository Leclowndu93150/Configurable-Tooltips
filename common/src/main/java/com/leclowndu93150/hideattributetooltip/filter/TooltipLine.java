package com.leclowndu93150.hideattributetooltip.filter;

import java.util.List;

public record TooltipLine(String text, List<String> translationKeys, boolean namesAttribute) {
    public boolean isBlank() {
        return text.isBlank();
    }

    public boolean hasKey(String key) {
        return translationKeys.contains(key);
    }

    public boolean hasKeyStartingWith(String prefix) {
        return translationKeys.stream().anyMatch(key -> key.startsWith(prefix));
    }
}
