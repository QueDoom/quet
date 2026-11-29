package net.quedoom.quet.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

public abstract class QTFlowingFluid extends FlowingFluid {
    @Override
    public Fluid getFlowing() {
        return getComplete().flowing;
    }
    @Override
    public Fluid getSource() {
        return getComplete().still;
    }
    @Override
    public Item getBucket() {
        return getComplete().getBucket();
    }
    @Override
    protected BlockState createLegacyBlock(FluidState fluidState) {
        return getComplete().getFluidBlock().defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(fluidState));
    }

    @Override
    public boolean isSame(Fluid other) {
        return other == getComplete().flowing || other == getComplete().still;
    }

    public abstract CompleteFluid getComplete();

    @Override
    protected float getExplosionResistance() {
        return 100F;
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor world, BlockPos pos, BlockState state) {
        BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
        Block.dropResources(state, world, pos, blockEntity);
    }

    @Override
    protected int getDropOff(LevelReader level) {
        return 1;
    }
}
