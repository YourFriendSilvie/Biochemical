package com.yourfriendsilver.biochemical.block.entity;

import com.yourfriendsilver.biochemical.composition.CompositionData;
import com.yourfriendsilver.biochemical.composition.CompositionTransformations;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public final class PyrolysisRetortBlockEntity extends BlockEntity {
    private CompositionData feedstockComposition;

    public PyrolysisRetortBlockEntity(BlockPos pos, BlockState blockState) {
        super(BiochemicalBlockEntities.PYROLYSIS_RETORT, pos, blockState);
    }

    public void addFeedstock(CompositionData addition) {
        feedstockComposition = CompositionTransformations.merge(feedstockComposition, addition);
        setChanged();
    }

    public CompositionData getFeedstockComposition() {
        return feedstockComposition;
    }

    public void clearFeedstock() {
        feedstockComposition = null;
        setChanged();
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        feedstockComposition = input.read("feedstock_composition", CompositionData.CODEC).orElse(null);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.storeNullable("feedstock_composition", CompositionData.CODEC, feedstockComposition);
    }
}
