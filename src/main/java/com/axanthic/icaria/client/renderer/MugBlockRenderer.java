package com.axanthic.icaria.client.renderer;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;
import com.axanthic.icaria.client.helper.IcariaClientHelper;
import com.axanthic.icaria.client.state.MugBlockRenderState;
import com.axanthic.icaria.common.entity.MugBlockEntity;
import com.axanthic.icaria.common.enums.Fill;
import com.axanthic.icaria.common.registry.IcariaBlockStateProperties;
import com.axanthic.icaria.common.registry.IcariaIdentifiers;

import com.mojang.blaze3d.vertex.PoseStack;

import javax.annotation.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public record MugBlockRenderer(BlockEntityRendererProvider.Context context) implements BlockEntityRenderer<MugBlockEntity, MugBlockRenderState> {

	@Override
	public void extractRenderState(MugBlockEntity pBlockEntity, MugBlockRenderState pRenderState, float pPartialTicks, Vec3 pVec3, @Nullable ModelFeatureRenderer.CrumblingOverlay pCrumblingOverlay) {
		BlockEntityRenderer.super.extractRenderState(pBlockEntity, pRenderState, pPartialTicks, pVec3, pCrumblingOverlay);
		pRenderState.blockPos = pBlockEntity.getBlockPos();
		pRenderState.blockState = pBlockEntity.getBlockState();
		pRenderState.level = pBlockEntity.getLevel();
	}

	@Override
	public void submit(MugBlockRenderState pRenderState, PoseStack pPoseStack, SubmitNodeCollector pSubmitNodeCollector, CameraRenderState pCameraRenderState) {
		var blockPos = pRenderState.blockPos;
		var blockState = pRenderState.blockState;
		var level = pRenderState.level;

		var direction = blockState.getValue(BlockStateProperties.HORIZONTAL_FACING);
		var fill = blockState.getValue(IcariaBlockStateProperties.FILL);
		var mugFill = blockState.getValue(IcariaBlockStateProperties.MUG_FILL);

		var textureAtlas = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS);

		if (level instanceof BlockAndTintGetter blockAndTintGetter && fill != Fill.NONE) {
			var color = BiomeColors.getAverageWaterColor(blockAndTintGetter, blockPos);

			var sprite = this.getSprite(fill, textureAtlas);

			var r = this.getColor(fill, color, 16);
			var g = this.getColor(fill, color, 8);
			var b = this.getColor(fill, color, 0);

			var y = mugFill * 0.0625F + 0.0625F;

			pSubmitNodeCollector.submitCustomGeometry(pPoseStack, RenderTypes.translucentMovingBlock(), (pose, vertexConsumer) -> IcariaClientHelper.submitSprite(vertexConsumer, sprite, pose.pose(), direction, pRenderState.lightCoords, 0, 0.0F, 0.1875F, 0.0F, 0.1875F, 0.40625F, 0.59375F, 0.40625F, 0.59375F, y, r, g, b, 1.0F));
		}
	}

	public float getColor(Fill pFill, int pColor, int pShift) {
		if (pFill == Fill.WATER || pFill == Fill.MEDITERRANEAN_WATER) {
			return (pColor >> pShift & 255) / 255.0F;
		} else {
			return 1.0F;
		}
	}

	public TextureAtlasSprite getSprite(Fill pFill, TextureAtlas pTextureAtlas) {
		if (pFill == Fill.POWDER_SNOW) {
			return pTextureAtlas.getSprite(IcariaIdentifiers.POWDER_SNOW);
		} else if (pFill == Fill.WATER) {
			return pTextureAtlas.getSprite(IcariaIdentifiers.WATER);
		} else {
			return pTextureAtlas.getSprite(IcariaIdentifiers.MEDITERRANEAN_WATER);
		}
	}

	@Override
	public MugBlockRenderState createRenderState() {
		return new MugBlockRenderState();
	}
}
