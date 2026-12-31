package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.ItemTarget;
import com.leclowndu93150.hideattributetooltip.filter.TooltipLine;
import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import com.leclowndu93150.hideattributetooltip.filter.TooltipRules;
import com.leclowndu93150.hideattributetooltip.filter.TooltipSettings;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class TooltipFilter {
    private static volatile TooltipRules rules = TooltipRules.DISABLED;

    private TooltipFilter() {
    }

    public static void load(TooltipSettings settings) {
        rules = new TooltipRules(settings);
    }

    public static boolean hides(ItemStack stack, Player viewer, TooltipPart part) {
        TooltipRules currentRules = rules;
        return currentRules.hides(part) && appliesTo(currentRules, viewer, describe(stack));
    }

    public static List<Component> filter(ItemStack stack, Player viewer, List<Component> lines) {
        TooltipRules currentRules = rules;
        if (lines.isEmpty() || !currentRules.isActive()) {
            return lines;
        }
        ItemTarget item = describe(stack);
        if (!appliesTo(currentRules, viewer, item)) {
            return lines;
        }
        BitSet hiddenLines = currentRules.hiddenLines(lines.stream().map(TooltipFilter::describe).toList(), item);
        if (hiddenLines.isEmpty()) {
            return lines;
        }
        List<Component> visibleLines = new ArrayList<>(lines.size());
        for (int index = 0; index < lines.size(); index++) {
            if (!hiddenLines.get(index)) {
                visibleLines.add(lines.get(index));
            }
        }
        return visibleLines;
    }

    private static boolean appliesTo(TooltipRules currentRules, Player viewer, ItemTarget item) {
        return viewer != null && !currentRules.excludes(item) && !ModifierKeys.isHeld(currentRules.revealKey());
    }

    private static ItemTarget describe(ItemStack stack) {
        return new ItemTarget(
            stack.getHoverName().getString(),
            BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(),
            stack.getItem().builtInRegistryHolder().tags().map(tag -> tag.location().toString()).collect(Collectors.toSet())
        );
    }

    private static TooltipLine describe(Component line) {
        List<String> translationKeys = new ArrayList<>();
        collectTranslationKeys(line, translationKeys);
        return new TooltipLine(line.getString(), translationKeys, namesAttribute(line));
    }

    private static void collectTranslationKeys(Component component, List<String> translationKeys) {
        if (component.getContents() instanceof TranslatableContents contents) {
            translationKeys.add(contents.getKey());
        }
        component.getSiblings().forEach(sibling -> collectTranslationKeys(sibling, translationKeys));
    }

    private static boolean namesAttribute(Component component) {
        if (component.getContents() instanceof TranslatableContents contents) {
            if (AttributeNames.KEYS.contains(contents.getKey())) {
                return true;
            }
            for (Object argument : contents.getArgs()) {
                if (argument instanceof Component nested && namesAttribute(nested)) {
                    return true;
                }
            }
        }
        return component.getSiblings().stream().anyMatch(TooltipFilter::namesAttribute);
    }

    private static final class AttributeNames {
        private static final Set<String> KEYS = BuiltInRegistries.ATTRIBUTE.stream()
            .map(Attribute::getDescriptionId)
            .collect(Collectors.toUnmodifiableSet());
    }
}
