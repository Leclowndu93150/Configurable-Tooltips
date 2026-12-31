package com.leclowndu93150.hideattributetooltip.filter;

import java.util.Optional;

public record ItemFilter(ItemSelector selector, TextFilter textFilter) {
    private static final String SEPARATOR = "->";

    public static Optional<ItemFilter> parse(String filter, boolean ignoreCase) {
        int separatorIndex = filter.indexOf(SEPARATOR);
        if (separatorIndex < 0) {
            return Optional.empty();
        }
        ItemSelector selector = ItemSelector.parse(filter.substring(0, separatorIndex));
        String text = filter.substring(separatorIndex + SEPARATOR.length()).trim();
        return TextFilter.parse(text, ignoreCase).map(textFilter -> new ItemFilter(selector, textFilter));
    }
}
