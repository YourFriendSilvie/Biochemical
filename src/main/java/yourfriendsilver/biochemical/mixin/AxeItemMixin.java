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

    @Inject(method = "useOn", at = @At("HEAD"))
    private void biochemical$captureClickedBlock(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        biochemical$clickedBlock.set(context.getLevel().getBlockState(context.getClickedPos()).getBlock());
    }

    @Inject(method = "useOn", at = @At("RETURN"))
    private void biochemical$dropOakBark(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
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

            if (biochemical$wasOakStripped(originalBlock, strippedBlock)) {
                Block.popResource(level, clickedPos, new ItemStack(BiochemicalItems.OAK_BARK));
            }
        } finally {
            biochemical$clickedBlock.remove();
        }
    }

    @Unique
    private static boolean biochemical$wasOakStripped(Block originalBlock, Block strippedBlock) {
        return (originalBlock == Blocks.OAK_LOG && strippedBlock == Blocks.STRIPPED_OAK_LOG)
            || (originalBlock == Blocks.OAK_WOOD && strippedBlock == Blocks.STRIPPED_OAK_WOOD);
    }
}