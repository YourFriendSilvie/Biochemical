package com.yourfriendsilver.biochemical.block;

import com.yourfriendsilver.biochemical.composition.CompositionData;
import com.yourfriendsilver.biochemical.composition.CompositionComponentTypes;
import com.yourfriendsilver.biochemical.composition.CompositionManager;
import com.yourfriendsilver.biochemical.composition.CompositionTransformations;
import com.yourfriendsilver.biochemical.item.BiochemicalItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class MillerBlock extends Block {
    public MillerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!stack.is(BiochemicalItems.DRY_BIOMASS)) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            ItemStack output = new ItemStack(BiochemicalItems.WOOD_FLOUR);
            CompositionData milled = CompositionTransformations.mill(CompositionManager.getComposition(stack));
            if (milled != null) {
                output.set(CompositionComponentTypes.COMPOSITION, milled);
            }

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            popResource(level, pos, output);
            level.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 0.85F, 0.9F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }
}
