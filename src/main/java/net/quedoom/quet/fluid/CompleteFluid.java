package net.quedoom.quet.fluid;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.quedoom.quet.init.ModRegistrator;
import net.quedoom.quet.init.QueTBlock;
import net.quedoom.quet.init.QueTItem;

import java.util.Optional;

public class CompleteFluid {
    private final String name, namespace;
    public final FlowingFluid still, flowing;
    protected Optional<Item> bucket;
    protected Optional<Block> fluidBlock;


    public CompleteFluid(String namespace, String name, FlowingFluid still, FlowingFluid flowing) {
        this.name = name;
        this.namespace = namespace;
        this.flowing = flowing;
        this.still = still;
    }

    public String name() {
        return this.name;
    }
    public String namespace() {
        return this.namespace;
    }

    public Item registerBucket() {
        Item bucket = new QueTItem(namespace).registerBucket(name + "_bucket", still);
        this.bucket = Optional.of(bucket);
        return bucket;
    }

    public Block registerFluidBlock() {
        Block fluidBlock = new QueTBlock(namespace).registerFluid(name, still);
        this.fluidBlock = Optional.of(fluidBlock);
        return fluidBlock;
    }

    public Block getFluidBlock() {
        if (fluidBlock.isPresent()) {
            return fluidBlock.get();
        }
        new ModRegistrator(namespace).LOGGER.error("The fluid block hasn't been registered yet for " + name + ", please do!", new Exception("ZAMN"));
        return null;
    }

    public Item getBucket() {
        if (bucket.isPresent()) {
            return bucket.get();
        }
        new ModRegistrator(namespace).LOGGER.error("The bucket hasn't been registered yet for " + name + ", please do!", new Exception("ZAMN"));
        return null;
    }

}
