package net.quedoom.quet.init;

import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.quedoom.quet.misc.GetPath;
import org.jspecify.annotations.NonNull;

public class QueTFluid extends ModRegistrator {
    public QueTFluid(@NonNull String namespace) {
        super(namespace);
    }

    public FlowingFluid register(String name, FlowingFluid fluid) {
        return Registry.register(BuiltInRegistries.FLUID, of(name), fluid);
    }

    public static void render(FlowingFluid still, FlowingFluid flowing, FluidModel.Unbaked unbakedModel) {
        FluidRenderingRegistry.register(still, flowing, unbakedModel);
    }
    public static void render(FlowingFluid still, FlowingFluid flowing, String name, BlockTintSource blockTintSource) {
        render(still, flowing,
                new FluidModel.Unbaked(
                        new Material(Identifier.withDefaultNamespace("block/" + name + "_still")),
                        new Material(Identifier.withDefaultNamespace("block/" + name + "_flow")),
                        new Material(Identifier.withDefaultNamespace("block/" + name + "_overlay")),
                        blockTintSource
                )
        );
    }
    public static void render(FlowingFluid still, FlowingFluid flowing, Block name, int color) {
        render(still, flowing, GetPath.get(name), color);
    }
    public static void render(FlowingFluid still, FlowingFluid flowing, String  name, int color) {
        render(still, flowing, name, BlockTintSources.constant(color));
    }
}
