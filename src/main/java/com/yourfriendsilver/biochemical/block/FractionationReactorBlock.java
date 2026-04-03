package com.yourfriendsilver.biochemical.block;

import com.yourfriendsilver.biochemical.composition.CompositionComponentTypes;
import com.yourfriendsilver.biochemical.composition.CompositionData;
import com.yourfriendsilver.biochemical.composition.CompositionManager;
import com.yourfriendsilver.biochemical.composition.CompositionTransformations;
import com.yourfriendsilver.biochemical.composition.CompositionTransformations.FractionationProducts;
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

public final class FractionationReactorBlock extends Block {
    public FractionationReactorBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!stack.is(BiochemicalItems.WOOD_FLOUR)) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            FractionationProducts products = CompositionTransformations.fractionate(CompositionManager.getComposition(stack));

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            popIfPresent(level, pos, BiochemicalItems.CELLULOSE_FIBER, products.celluloseFiber());
            popIfPresent(level, pos, BiochemicalItems.HEMICELLULOSE_PULP, products.hemicellulosePulp());
            popIfPresent(level, pos, BiochemicalItems.LIGNIN_RESIN, products.ligninResin());
            popIfPresent(level, pos, BiochemicalItems.BIOMASS_EXTRACTIVES, products.biomassExtractives());
            level.playSound(null, pos, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 0.8F, 1.0F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }

    private static void popIfPresent(Level level, BlockPos pos, net.minecraft.world.item.Item item, CompositionData composition) {
        if (composition == null) {
            return;
        }

        ItemStack output = new ItemStack(item);
        output.set(CompositionComponentTypes.COMPOSITION, composition);
        popResource(level, pos, output);
    }
}
