package com.yourfriendsilver.biochemical.composition;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;

public final class CompositionStacking {
    private CompositionStacking() {
    }

    public static boolean canStack(ItemStack first, ItemStack second) {
        if (first.isEmpty() || second.isEmpty()) {
            return false;
        }

        if (!ItemStack.isSameItem(first, second)) {
            return false;
        }

        Set<DataComponentType<?>> keys = new HashSet<>(first.getComponents().keySet());
        keys.addAll(second.getComponents().keySet());
        keys.remove(CompositionComponentTypes.COMPOSITION);

        for (DataComponentType<?> key : keys) {
            if (!Objects.equals(first.get(key), second.get(key))) {
                return false;
            }
        }

        return true;
    }

    public static void mergeIntoTarget(ItemStack target, ItemStack source, int movedCount) {
        if (target.isEmpty() || source.isEmpty() || movedCount <= 0) {
            return;
        }

        CompositionData targetComposition = CompositionManager.getComposition(target);
        CompositionData sourceComposition = CompositionManager.getComposition(source);
        CompositionData merged = CompositionTransformations.mergeStacks(
            targetComposition,
            target.getCount() - movedCount,
            sourceComposition,
            movedCount
        );

        if (merged != null) {
            target.set(CompositionComponentTypes.COMPOSITION, merged);
        }
    }
}
