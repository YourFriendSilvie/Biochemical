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

public final class DryerBlock extends Block {
    public DryerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!stack.is(BiochemicalItems.COARSE_BIOMASS)) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            ItemStack output = new ItemStack(BiochemicalItems.DRY_BIOMASS);
            CompositionData dried = CompositionTransformations.dry(CompositionManager.getComposition(stack));
            if (dried != null) {
                output.set(CompositionComponentTypes.COMPOSITION, dried);
            }

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            popResource(level, pos, output);
            level.playSound(null, pos, SoundEvents.FURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 0.7F, 1.1F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }
}
