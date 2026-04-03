package yourfriendsilver.biochemical.mixin;

import com.yourfriendsilver.biochemical.composition.CompositionStacking;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(Inventory.class)
public abstract class InventoryMixin {
    @Redirect(
        method = "hasRemainingSpaceForItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;isSameItemSameComponents(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z"
        )
    )
    private boolean biochemical$allowCompositionAwareStacking(ItemStack first, ItemStack second) {
        return CompositionStacking.canStack(first, second);
    }

    @Inject(
        method = "addResource(ILnet/minecraft/world/item/ItemStack;)I",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;grow(I)V",
            shift = At.Shift.AFTER
        ),
        locals = LocalCapture.CAPTURE_FAILHARD
    )
    private void biochemical$mergeCompositionAfterInventoryStacking(int slot, ItemStack incoming, CallbackInfoReturnable<Integer> cir, int originalCount, ItemStack target, int freeSpace, int movedCount) {
        CompositionStacking.mergeIntoTarget(target, incoming, movedCount);
    }
}
