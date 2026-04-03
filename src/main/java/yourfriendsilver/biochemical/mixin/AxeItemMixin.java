package yourfriendsilver.biochemical.mixin;

import com.yourfriendsilver.biochemical.item.BiochemicalItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AxeItem.class)
public class AxeItemMixin {
    @Unique
    private static final ThreadLocal<Block> biochemical$clickedBlock = new ThreadLocal<>();

    @Inject(method = "useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;", at = @At("HEAD"), remap = false)
    @SuppressWarnings("unused")
    private void biochemical$captureClickedBlock(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        biochemical$clickedBlock.set(context.getLevel().getBlockState(context.getClickedPos()).getBlock());
    }

    @Inject(method = "useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;", at = @At("RETURN"), remap = false)
    @SuppressWarnings("unused")
    private void biochemical$dropBark(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        try {
            if (!cir.getReturnValue().consumesAction()) {
                return;
            }

            Level level = context.getLevel();
            if (level.isClientSide()) {
                return;
            }

            Block originalBlock = biochemical$clickedBlock.get();
            if (originalBlock == null) {
                return;
            }

            BlockPos clickedPos = context.getClickedPos();
            Block strippedBlock = level.getBlockState(clickedPos).getBlock();

            ItemStack barkDrop = biochemical$getBarkDrop(originalBlock, strippedBlock);
            if (!barkDrop.isEmpty()) {
                Block.popResource(level, clickedPos, barkDrop);
            }
        } finally {
            biochemical$clickedBlock.remove();
        }
    }

    @Unique
    private static ItemStack biochemical$getBarkDrop(Block originalBlock, Block strippedBlock) {
        if ((originalBlock == Blocks.OAK_LOG && strippedBlock == Blocks.STRIPPED_OAK_LOG)
            || (originalBlock == Blocks.OAK_WOOD && strippedBlock == Blocks.STRIPPED_OAK_WOOD)) {
            return new ItemStack(BiochemicalItems.OAK_BARK);
        }

        if ((originalBlock == Blocks.BIRCH_LOG && strippedBlock == Blocks.STRIPPED_BIRCH_LOG)
            || (originalBlock == Blocks.BIRCH_WOOD && strippedBlock == Blocks.STRIPPED_BIRCH_WOOD)) {
            return new ItemStack(BiochemicalItems.BIRCH_BARK);
        }

        if ((originalBlock == Blocks.SPRUCE_LOG && strippedBlock == Blocks.STRIPPED_SPRUCE_LOG)
            || (originalBlock == Blocks.SPRUCE_WOOD && strippedBlock == Blocks.STRIPPED_SPRUCE_WOOD)) {
            return new ItemStack(BiochemicalItems.SPRUCE_BARK);
        }

        if ((originalBlock == Blocks.JUNGLE_LOG && strippedBlock == Blocks.STRIPPED_JUNGLE_LOG)
            || (originalBlock == Blocks.JUNGLE_WOOD && strippedBlock == Blocks.STRIPPED_JUNGLE_WOOD)) {
            return new ItemStack(BiochemicalItems.JUNGLE_BARK);
        }

        if ((originalBlock == Blocks.DARK_OAK_LOG && strippedBlock == Blocks.STRIPPED_DARK_OAK_LOG)
            || (originalBlock == Blocks.DARK_OAK_WOOD && strippedBlock == Blocks.STRIPPED_DARK_OAK_WOOD)) {
            return new ItemStack(BiochemicalItems.DARK_OAK_BARK);
        }

        if ((originalBlock == Blocks.ACACIA_LOG && strippedBlock == Blocks.STRIPPED_ACACIA_LOG)
            || (originalBlock == Blocks.ACACIA_WOOD && strippedBlock == Blocks.STRIPPED_ACACIA_WOOD)) {
            return new ItemStack(BiochemicalItems.ACACIA_BARK);
        }

        if ((originalBlock == Blocks.CHERRY_LOG && strippedBlock == Blocks.STRIPPED_CHERRY_LOG)
            || (originalBlock == Blocks.CHERRY_WOOD && strippedBlock == Blocks.STRIPPED_CHERRY_WOOD)) {
            return new ItemStack(BiochemicalItems.CHERRY_BARK);
        }

        if ((originalBlock == Blocks.MANGROVE_LOG && strippedBlock == Blocks.STRIPPED_MANGROVE_LOG)
            || (originalBlock == Blocks.MANGROVE_WOOD && strippedBlock == Blocks.STRIPPED_MANGROVE_WOOD)) {
            return new ItemStack(BiochemicalItems.MANGROVE_BARK);
        }

        if ((originalBlock == Blocks.PALE_OAK_LOG && strippedBlock == Blocks.STRIPPED_PALE_OAK_LOG)
            || (originalBlock == Blocks.PALE_OAK_WOOD && strippedBlock == Blocks.STRIPPED_PALE_OAK_WOOD)) {
            return new ItemStack(BiochemicalItems.PALE_OAK_BARK);
        }

        return ItemStack.EMPTY;
    }
}