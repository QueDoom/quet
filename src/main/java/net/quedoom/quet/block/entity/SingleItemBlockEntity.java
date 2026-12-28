package net.quedoom.quet.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.ticks.ContainerSingleItem;
import org.jspecify.annotations.Nullable;

public class SingleItemBlockEntity extends BlockEntityWithSync implements ContainerSingleItem.BlockContainerSingleItem {
    protected final NonNullList<ItemStack> containerList = NonNullList.withSize(1, ItemStack.EMPTY);

    public SingleItemBlockEntity(BlockEntityType<?> type, BlockPos worldPosition, BlockState blockState) {
        super(type, worldPosition, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, containerList);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        containerList.clear();
        ContainerHelper.loadAllItems(input, containerList);
    }

    @Override
    public BlockEntity getContainerBlockEntity() {
        return this;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public ItemStack getTheItem() {
        return containerList.getFirst();
    }

    @Override
    public void setTheItem(ItemStack itemStack) {
        containerList.set(0, itemStack.copyWithCount(1));
        setChanged();
    }

    @Override
    public void clearContent() {
        containerList.set(0, ItemStack.EMPTY);
        setChanged();
    }
}
