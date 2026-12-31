package com.leclowndu93150.hideattributetooltip.filter;

import java.util.BitSet;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public final class TextFilter {
    private static final String REGEX_PREFIX = "regex:";
    private static final Pattern NUMBERED_REGEX = Pattern.compile("(.*):(\\d{1,9})", Pattern.DOTALL);
    private static final int CASE_INSENSITIVE = Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
    private static final int EVERY_MATCH = -1;

    private final Predicate<String> matcher;
    private final int matchNumber;

    private TextFilter(Predicate<String> matcher, int matchNumber) {
        this.matcher = matcher;
        this.matchNumber = matchNumber;
    }

    public static Optional<TextFilter> parse(String filter, boolean ignoreCase) {
        if (!filter.startsWith(REGEX_PREFIX)) {
            return Optional.of(new TextFilter(containing(filter, ignoreCase), EVERY_MATCH));
        }
        String regex = filter.substring(REGEX_PREFIX.length());
        int matchNumber = EVERY_MATCH;
        Matcher numbered = NUMBERED_REGEX.matcher(regex);
        if (numbered.matches()) {
            regex = numbered.group(1);
            matchNumber = Integer.parseInt(numbered.group(2));
        }
        try {
            Pattern pattern = Pattern.compile(regex, ignoreCase ? CASE_INSENSITIVE : 0);
            return Optional.of(new TextFilter(pattern.asPredicate(), matchNumber));
        } catch (PatternSyntaxException invalidRegex) {
            return Optional.empty();
        }
    }

    public BitSet match(List<TooltipLine> lines, String protectedText) {
        BitSet matches = new BitSet(lines.size());
        int matchCount = 0;
        for (int index = 0; index < lines.size(); index++) {
            String text = lines.get(index).text();
            if (text.equals(protectedText) || !matcher.test(text)) {
                continue;
            }
            matchCount++;
            if (matchNumber == EVERY_MATCH || matchNumber == matchCount) {
                matches.set(index);
            }
        }
        return matches;
    }

    private static Predicate<String> containing(String filter, boolean ignoreCase) {
        if (ignoreCase) {
            return Pattern.compile(filter, Pattern.LITERAL | CASE_INSENSITIVE).asPredicate();
        }
        return text -> text.contains(filter);
    }
}
