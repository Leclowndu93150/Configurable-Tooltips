package com.leclowndu93150.hideattributetooltip.filter;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class ItemSelector {
    private static final String DEFAULT_NAMESPACE = "minecraft:";
    private static final String WILDCARD = "*";

    private final boolean matchesTags;
    private final Pattern idPattern;

    private ItemSelector(boolean matchesTags, String idGlob) {
        this.matchesTags = matchesTags;
        this.idPattern = compileGlob(idGlob);
    }

    public static ItemSelector parse(String selector) {
        String trimmed = selector.trim();
        if (trimmed.startsWith("@")) {
            return new ItemSelector(false, trimmed.substring(1) + ":" + WILDCARD);
        }
        if (trimmed.startsWith("#")) {
            return new ItemSelector(true, withNamespace(trimmed.substring(1)));
        }
        return new ItemSelector(false, withNamespace(trimmed));
    }

    public boolean matches(ItemTarget item) {
        if (matchesTags) {
            return item.tags().stream().anyMatch(tag -> idPattern.matcher(tag).matches());
        }
        return idPattern.matcher(item.id()).matches();
    }

    private static String withNamespace(String id) {
        return id.contains(":") || id.equals(WILDCARD) ? id : DEFAULT_NAMESPACE + id;
    }

    private static Pattern compileGlob(String glob) {
        return Pattern.compile(Arrays.stream(glob.split("\\*", -1)).map(Pattern::quote).collect(Collectors.joining(".*")));
    }
}
