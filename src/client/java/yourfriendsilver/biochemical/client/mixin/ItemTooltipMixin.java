package yourfriendsilver.biochemical.client.mixin;

import com.yourfriendsilver.biochemical.composition.CompositionData;
import com.yourfriendsilver.biochemical.composition.CompositionManager;
import com.mojang.blaze3d.platform.InputConstants;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.lwjgl.glfw.GLFW;

import java.util.function.Consumer;

@Mixin(Item.class)
public abstract class ItemTooltipMixin {
    @Inject(
        method = "appendHoverText(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V",
        at = @At("TAIL"),
        remap = false
    )
    @SuppressWarnings("unused")
    private void biochemical$appendCompositionTooltip(ItemStack stack, Item.TooltipContext tooltipContext, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag tooltipFlag, CallbackInfo callbackInfo) {
        if (!biochemical$isShiftDown()) {
            return;
        }

        CompositionData composition = CompositionManager.getComposition(stack);
        if (composition == null) {
            return;
        }

        tooltipAdder.accept(Component.literal("Composition").withStyle(ChatFormatting.GRAY));
        if (composition.weightKg() > 0.0F) {
            tooltipAdder.accept(Component.literal("Weight: " + formatWeightKg(composition.weightKg()))
                .withStyle(ChatFormatting.DARK_GRAY));

            if (stack.getCount() > 1) {
                float totalWeightKg = composition.weightKg() * stack.getCount();
                tooltipAdder.accept(Component.literal("Stack Weight: " + formatWeightKg(totalWeightKg))
                    .withStyle(ChatFormatting.DARK_GRAY));
            }
        }

        composition.components().entrySet().stream()
            .sorted(Map.Entry.comparingByKey(Comparator.naturalOrder()))
            .forEach(entry -> tooltipAdder.accept(
                Component.literal(formatComponentName(entry.getKey()) + ": " + formatPercentage(entry.getValue()))
                    .withStyle(ChatFormatting.DARK_GRAY)
            ));
    }

    private static boolean biochemical$isShiftDown() {
        return InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), GLFW.GLFW_KEY_LEFT_SHIFT)
            || InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT);
    }

    private static String formatComponentName(String key) {
        String[] parts = key.split("_");
        StringBuilder builder = new StringBuilder();

        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }

            if (!builder.isEmpty()) {
                builder.append(' ');
            }

            builder.append(Character.toUpperCase(part.charAt(0)));
            if (part.length() > 1) {
                builder.append(part.substring(1).toLowerCase(Locale.ROOT));
            }
        }

        return builder.toString();
    }

    private static String formatPercentage(float value) {
        float percentage = value * 100.0F;
        if (Math.abs(percentage - Math.round(percentage)) < 0.05F) {
            return Math.round(percentage) + "%";
        }

        return String.format(Locale.ROOT, "%.1f%%", percentage);
    }

    private static String formatWeightKg(float value) {
        if (Math.abs(value - Math.round(value)) < 0.005F) {
            return Math.round(value) + " kg";
        }

        return String.format(Locale.ROOT, "%.2f kg", value);
    }
}
