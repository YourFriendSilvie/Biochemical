package com.yourfriendsilver.biochemical.block;

import com.yourfriendsilver.biochemical.block.entity.BiochemicalBlockEntities;
import com.yourfriendsilver.biochemical.block.entity.PyrolysisRetortBlockEntity;
import com.yourfriendsilver.biochemical.composition.CompositionData;
import com.yourfriendsilver.biochemical.composition.CompositionComponentTypes;
import com.yourfriendsilver.biochemical.composition.CompositionManager;
import com.yourfriendsilver.biochemical.composition.CompositionTransformations;
import com.yourfriendsilver.biochemical.item.BiochemicalItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public final class PyrolysisRetortBlock extends BaseEntityBlock {
    public static final MapCodec<PyrolysisRetortBlock> CODEC = simpleCodec(PyrolysisRetortBlock::new);
    public static final IntegerProperty CHARGE = IntegerProperty.create("charge", 0, 8);
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty READY = BooleanProperty.create("ready");
    private static final int PROCESS_TIME_TICKS = 100;

    public PyrolysisRetortBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
            .setValue(CHARGE, 0)
            .setValue(LIT, false)
            .setValue(READY, false));
    }

    @Override
    public MapCodec<PyrolysisRetortBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PyrolysisRetortBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (state.getValue(READY)) {
            return InteractionResult.PASS;
        }

        if (stack.is(BiochemicalItems.BIOMASS_EXTRACTIVES)) {
            return insertFeedstock(stack, state, level, pos, player);
        }

        if (stack.is(Items.FLINT_AND_STEEL)) {
            return ignite(state, level, pos, player, stack, hand);
        }

        return InteractionResult.PASS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!state.getValue(READY)) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            int biocharCount = state.getValue(CHARGE);
            popResource(level, pos, createBiocharStack(level, pos, biocharCount));
            level.setBlock(pos, defaultBlockState(), UPDATE_ALL);
            clearStoredComposition(level, pos);
            level.playSound(null, pos, SoundEvents.BARREL_CLOSE, SoundSource.BLOCKS, 0.8F, 0.9F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT) || state.getValue(CHARGE) <= 0) {
            return;
        }

        level.setBlock(pos, state.setValue(LIT, false).setValue(READY, true), UPDATE_ALL);
        level.playSound(null, pos, SoundEvents.CAMPFIRE_CRACKLE, SoundSource.BLOCKS, 0.6F, 0.7F);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) {
            return;
        }

        double x = pos.getX() + 0.5D;
        double y = pos.getY() + 1.0D;
        double z = pos.getZ() + 0.5D;
        level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 0.03D, 0.0D);
        if (random.nextFloat() < 0.2F) {
            level.playLocalSound(x, y, z, SoundEvents.CAMPFIRE_CRACKLE, SoundSource.BLOCKS, 0.5F, 1.0F, false);
        }
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide() && state.getValue(CHARGE) > 0) {
            ItemStack dropped = state.getValue(READY)
                ? createBiocharStack(level, pos, state.getValue(CHARGE))
                : createStoredFeedstockStack(level, pos, state.getValue(CHARGE));
            popResource(level, pos, dropped);
            clearStoredComposition(level, pos);
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CHARGE, LIT, READY);
    }

    private InteractionResult insertFeedstock(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player) {
        if (state.getValue(LIT) || state.getValue(CHARGE) >= 8) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            CompositionData feedstockComposition = CompositionManager.getComposition(stack);
            PyrolysisRetortBlockEntity blockEntity = getRetortBlockEntity(level, pos);
            if (blockEntity != null && feedstockComposition != null) {
                blockEntity.addFeedstock(feedstockComposition);
            }

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            level.setBlock(pos, state.setValue(CHARGE, state.getValue(CHARGE) + 1), UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS, 0.8F, 1.0F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }

    private InteractionResult ignite(BlockState state, Level level, BlockPos pos, Player player, ItemStack stack, InteractionHand hand) {
        if (state.getValue(LIT) || state.getValue(CHARGE) <= 0) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            level.setBlock(pos, state.setValue(LIT, true).setValue(READY, false), UPDATE_ALL);
            level.scheduleTick(pos, this, PROCESS_TIME_TICKS);
            stack.hurtAndBreak(1, player, hand);
            level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        return InteractionResult.SUCCESS_SERVER;
    }

    private static ItemStack createStoredFeedstockStack(Level level, BlockPos pos, int itemCount) {
        ItemStack stack = new ItemStack(BiochemicalItems.BIOMASS_EXTRACTIVES, itemCount);
        PyrolysisRetortBlockEntity blockEntity = getRetortBlockEntity(level, pos);
        if (blockEntity != null) {
            CompositionData splitComposition = CompositionTransformations.splitEvenly(blockEntity.getFeedstockComposition(), itemCount);
            if (splitComposition != null) {
                stack.set(CompositionComponentTypes.COMPOSITION, splitComposition);
            }
        }

        return stack;
    }

    private static ItemStack createBiocharStack(Level level, BlockPos pos, int itemCount) {
        ItemStack stack = new ItemStack(BiochemicalItems.BIOCHAR, itemCount);
        PyrolysisRetortBlockEntity blockEntity = getRetortBlockEntity(level, pos);
        if (blockEntity != null) {
            CompositionData composition = CompositionTransformations.pyrolyze(blockEntity.getFeedstockComposition(), itemCount);
            if (composition != null) {
                stack.set(CompositionComponentTypes.COMPOSITION, composition);
            }
        }

        return stack;
    }

    private static void clearStoredComposition(Level level, BlockPos pos) {
        PyrolysisRetortBlockEntity blockEntity = getRetortBlockEntity(level, pos);
        if (blockEntity != null) {
            blockEntity.clearFeedstock();
        }
    }

    private static @Nullable PyrolysisRetortBlockEntity getRetortBlockEntity(Level level, BlockPos pos) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof PyrolysisRetortBlockEntity pyrolysisRetortBlockEntity) {
            return pyrolysisRetortBlockEntity;
        }

        return null;
    }
}
