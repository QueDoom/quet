package net.quedoom.quet.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public abstract class SingleItemBlockEntityRenderer<E extends SingleItemBlockEntity, S extends SingleItemBlockEntityRenderState> implements BlockEntityRenderer<E, S> {
    protected final ItemModelResolver itemModelResolver;

    public SingleItemBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.itemModelResolver = context.itemModelResolver();
    }

    @Override
    public void extractRenderState(E blockEntity, S state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);

        this.itemModelResolver.updateForTopItem(
                state.item, blockEntity.getTheItem(), ItemDisplayContext.FIXED,
                blockEntity.getLevel(), null, (int) blockEntity.getBlockPos().asLong()
        );
    }

    @Override
    public void submit(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.item.isEmpty()) return;
        poseStack.pushPose();
        translateItem(state, poseStack, submitNodeCollector, camera);
        state.item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
        poseStack.pushPose();
        render(state, poseStack, submitNodeCollector, camera);
        poseStack.popPose();
    }

    protected abstract void translateItem(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera);
    protected abstract void render(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera);
}
