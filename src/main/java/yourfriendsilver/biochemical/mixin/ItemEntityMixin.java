package yourfriendsilver.biochemical.mixin;

import com.yourfriendsilver.biochemical.composition.CompositionStacking;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Redirect(
        method = "areMergable",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;isSameItemSameComponents(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z"
        )
    )
    private static boolean biochemical$allowWorldItemCompositionMerging(ItemStack first, ItemStack second) {
        return CompositionStacking.canStack(first, second);
    }

    @Inject(
        method = "merge",
        at = @At("RETURN"),
        cancellable = true,
        locals = LocalCapture.CAPTURE_FAILHARD
    )
    private static void biochemical$mergeCompositionAfterWorldItemMerge(ItemStack first, ItemStack second, int maxSize, CallbackInfoReturnable<ItemStack> cir, int movedCount, ItemStack merged) {
        CompositionStacking.mergeIntoTarget(merged, second, movedCount);
        cir.setReturnValue(merged);
    }
}
