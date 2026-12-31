package com.leclowndu93150.hideattributetooltip.filter;

import java.util.BitSet;
import java.util.List;
import java.util.Optional;

public final class TooltipRules {
    public static final TooltipRules DISABLED = new TooltipRules(TooltipSettings.DISABLED);

    private final TooltipSettings settings;
    private final PartMatcher partMatcher;
    private final List<TextFilter> textFilters;
    private final List<ItemFilter> itemFilters;
    private final List<ItemSelector> excludedItems;

    public TooltipRules(TooltipSettings settings) {
        this.settings = settings;
        this.partMatcher = new PartMatcher(settings.hiddenParts(), settings.matchPartsByText());
        this.textFilters = settings.textFilters().stream()
            .map(filter -> TextFilter.parse(filter, settings.ignoreCase()))
            .flatMap(Optional::stream)
            .toList();
        this.itemFilters = settings.itemFilters().stream()
            .map(filter -> ItemFilter.parse(filter, settings.ignoreCase()))
            .flatMap(Optional::stream)
            .toList();
        this.excludedItems = settings.excludedItems().stream().map(ItemSelector::parse).toList();
    }

    public boolean isActive() {
        return settings.partsMode() && !settings.hiddenParts().isEmpty()
            || settings.textMode() && !(textFilters.isEmpty() && itemFilters.isEmpty())
            || settings.collapseBlankLines();
    }

    public boolean hides(TooltipPart part) {
        return settings.partsMode() && settings.hiddenParts().contains(part);
    }

    public boolean excludes(ItemTarget item) {
        return excludedItems.stream().anyMatch(selector -> selector.matches(item));
    }

    public RevealKey revealKey() {
        return settings.revealKey();
    }

    public BitSet hiddenLines(List<TooltipLine> lines, ItemTarget item) {
        BitSet hidden = new BitSet(lines.size());
        if (settings.partsMode()) {
            hidden.or(partMatcher.match(lines, item));
        }
        if (settings.textMode()) {
            textFilters.forEach(filter -> hidden.or(filter.match(lines, item.name())));
            itemFilters.stream()
                .filter(filter -> filter.selector().matches(item))
                .forEach(filter -> hidden.or(filter.textFilter().match(lines, item.name())));
        }
        for (int index = 0; index < lines.size(); index++) {
            if (lines.get(index).text().equals(item.name())) {
                hidden.clear(index);
            }
        }
        if (settings.collapseBlankLines()) {
            hideRedundantBlankLines(lines, hidden);
        }
        return hidden;
    }

    private static void hideRedundantBlankLines(List<TooltipLine> lines, BitSet hidden) {
        boolean nextVisibleLineHasText = false;
        for (int index = lines.size() - 1; index >= 0; index--) {
            if (hidden.get(index)) {
                continue;
            }
            boolean hasText = !lines.get(index).isBlank();
            if (!hasText && !nextVisibleLineHasText) {
                hidden.set(index);
            }
            nextVisibleLineHasText = hasText;
        }
    }
}
