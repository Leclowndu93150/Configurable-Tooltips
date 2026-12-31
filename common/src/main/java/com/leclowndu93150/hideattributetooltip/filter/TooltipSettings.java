package com.leclowndu93150.hideattributetooltip.filter;

import java.util.List;
import java.util.Set;

public record TooltipSettings(
    boolean partsMode,
    boolean textMode,
    Set<TooltipPart> hiddenParts,
    boolean matchPartsByText,
    List<String> textFilters,
    boolean ignoreCase,
    List<String> itemFilters,
    List<String> excludedItems,
    boolean collapseBlankLines,
    RevealKey revealKey
) {
    public static final TooltipSettings DISABLED = new TooltipSettings(
        false, false, Set.of(), true, List.of(), false, List.of(), List.of(), false, RevealKey.NONE
    );
}
