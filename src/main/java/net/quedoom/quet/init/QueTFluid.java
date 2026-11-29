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
import net.quedoom.quet.fluid.CompleteFluid;
import net.quedoom.quet.misc.GetPath;
import org.jspecify.annotations.NonNull;

public class QueTFluid extends ModRegistrator {
    public QueTFluid(@NonNull String namespace) {
        super(namespace);
    }

    public FlowingFluid register(String name, FlowingFluid fluid) {
        return Registry.register(BuiltInRegistries.FLUID, of(name), fluid);
    }

    public CompleteFluid register(String name, FlowingFluid flowing, FlowingFluid still) {
        FlowingFluid stilll = Registry.register(BuiltInRegistries.FLUID, of(name), still);
        FlowingFluid flowingg = Registry.register(BuiltInRegistries.FLUID, of("flowing_" + name), flowing);
        return new CompleteFluid(namespace(), name, stilll, flowingg);
    }

    public static void render(FlowingFluid still, FlowingFluid flowing, FluidModel.Unbaked unbakedModel) {
        FluidRenderingRegistry.register(still, flowing, unbakedModel);
    }
    public static void render(FlowingFluid still, FlowingFluid flowing, String name, BlockTintSource blockTintSource, String namespace) {
        ModRegistrator registrator = new ModRegistrator(namespace);
        render(still, flowing,
                new FluidModel.Unbaked(
                        new Material(registrator.of("block/" + name + "_still")),
                        new Material(registrator.of("block/" + name + "_flow")),
                        new Material(registrator.of("block/" + name + "_overlay")),
                        blockTintSource
                )
        );
    }
    public static void render(FlowingFluid still, FlowingFluid flowing, Block name, String namespace, int color) {
        render(still, flowing, GetPath.get(name), namespace, color);
    }
    public static void render(FlowingFluid still, FlowingFluid flowing, String name, String namespace, int color) {
        render(still, flowing, name, BlockTintSources.constant(color), namespace);
    }

    public static void render(CompleteFluid complete, FluidModel.Unbaked unbakedModel) {
        FluidRenderingRegistry.register(complete.still, complete.flowing, unbakedModel);
    }
    public static void render(CompleteFluid complete, BlockTintSource blockTintSource) {
        render(complete.still, complete.flowing, complete.name(), blockTintSource, complete.namespace());
    }
    public static void render(CompleteFluid complete, int color) {
        render(complete.still, complete.flowing, complete.name(), complete.namespace(), color);
    }
    public static void render(CompleteFluid complete) {
        render(complete.still, complete.flowing, complete.name(), complete.namespace(), ARGB.opaque(0x075800));
    }

}
