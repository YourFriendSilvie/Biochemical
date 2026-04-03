package com.yourfriendsilver.biochemical.block;

import com.yourfriendsilver.biochemical.BiochemicalTags;
import com.yourfriendsilver.biochemical.composition.CompositionData;
import com.yourfriendsilver.biochemical.composition.CompositionComponentTypes;
import com.yourfriendsilver.biochemical.composition.CompositionManager;
import com.yourfriendsilver.biochemical.composition.CompositionTransformations;
import com.yourfriendsilver.biochemical.item.BiochemicalItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class ShredderBlock extends Block {
    public ShredderBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int shreddedCount = getShreddedCount(stack);
        if (shreddedCount <= 0) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            ItemStack output = new ItemStack(BiochemicalItems.COARSE_BIOMASS, shreddedCount);
            CompositionData inputComposition = CompositionManager.getComposition(stack);
            CompositionData outputComposition = CompositionTransformations.splitEvenly(inputComposition, shreddedCount);
            if (outputComposition != null) {
                output.set(CompositionComponentTypes.COMPOSITION, outputComposition);
            }

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            popResource(level, pos, output);
            level.playSound(null, pos, SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 0.85F, 1.1F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }

    private static int getShreddedCount(ItemStack stack) {
        if (stack.is(ItemTags.LOGS) || stack.is(BiochemicalTags.BARK_ITEMS)) {
            return 2;
        }

        if (stack.is(BiochemicalTags.SHREDDER_LOW_YIELD_INPUTS)) {
            return 1;
        }

        return 0;
    }
}
