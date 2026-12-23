package com.axanthic.icaria.data.model;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;
import com.axanthic.icaria.common.registry.IcariaIds;
import com.axanthic.icaria.common.registry.IcariaTextureSlots;
import com.axanthic.icaria.data.provider.model.IcariaModelProvider;

import com.mojang.math.Quadrant;

import net.minecraft.core.Direction;

import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplate;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public class BucketModel {

	public static ExtendedModelTemplate template() {
		return ExtendedModelTemplateBuilder.builder().parent(IcariaModelProvider.blockFile(IcariaIds.MC, "block"))
			.element(elementBuilder -> elementBuilder.from(2.0F, 6.0F, 7.0F).to(3.0F, 14.0F, 9.0F)
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(6.0F, 12.0F, 8.0F, 11.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R270))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(6.0F, 4.0F, 8.0F, 5.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R90))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(6.0F, 4.0F, 7.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(7.0F, 4.0F, 8.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(6.0F, 4.0F, 8.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(8.0F, 4.0F, 6.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 13.5F, 7.0F).to(13.0F, 14.5F, 9.0F)
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 9.0F, 13.0F, 7.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(3.0F, 7.0F, 13.0F, 9.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 7.0F, 13.0F, 8.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R180))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 8.0F, 13.0F, 9.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(3.0F, 7.0F, 4.0F, 9.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R270))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(12.0F, 7.0F, 13.0F, 9.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R90)))
			.element(elementBuilder -> elementBuilder.from(13.0F, 6.0F, 7.0F).to(14.0F, 14.0F, 9.0F)
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(8.0F, 12.0F, 10.0F, 11.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R90))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(8.0F, 4.0F, 10.0F, 5.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK).rotation(Quadrant.R270))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(9.0F, 4.0F, 10.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(8.0F, 4.0F, 9.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(10.0F, 4.0F, 8.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(8.0F, 4.0F, 10.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_SIDEROS_BLOCK)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 6.0F, 3.0F).to(12.0F, 9.0F, 4.0F)
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(13.0F, 11.0F, 5.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 11.0F, 5.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 6.0F, 14.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 3.0F, 3.0F).to(12.0F, 6.0F, 4.0F)
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(12.0F, 7.0F, 4.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(11.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 5.0F, 10.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 0.0F, 3.0F).to(12.0F, 3.0F, 4.0F)
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(11.0F, 6.0F, 3.0F, 5.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(11.0F, 3.0F, 3.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(10.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 4.0F, 6.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(-12.0F, 6.0F, 12.0F).to(-4.0F, 9.0F, 13.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 90.0F, 0.0F).origin(0.0F, 0.0F, 0.0F))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 13.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(13.0F, 11.0F, 5.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 6.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(-12.0F, 3.0F, 12.0F).to(-4.0F, 6.0F, 13.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 90.0F, 0.0F).origin(0.0F, 0.0F, 0.0F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(12.0F, 7.0F, 4.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 5.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(11.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(-12.0F, 0.0F, 12.0F).to(-4.0F, 3.0F, 13.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 90.0F, 0.0F).origin(0.0F, 0.0F, 0.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 6.0F, 11.0F, 5.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(11.0F, 3.0F, 3.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 4.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(10.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 6.0F, 12.0F).to(12.0F, 9.0F, 13.0F)
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 13.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(13.0F, 11.0F, 5.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 6.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 3.0F, 12.0F).to(12.0F, 6.0F, 13.0F)
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(12.0F, 7.0F, 4.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 5.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(11.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 0.0F, 12.0F).to(12.0F, 3.0F, 13.0F)
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 6.0F, 11.0F, 5.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(11.0F, 3.0F, 3.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 4.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(10.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(-12.0F, 6.0F, 3.0F).to(-4.0F, 9.0F, 4.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 90.0F, 0.0F).origin(0.0F, 0.0F, 0.0F))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(13.0F, 11.0F, 5.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 11.0F, 5.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(5.0F, 11.0F, 6.0F, 14.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(-12.0F, 3.0F, 3.0F).to(-4.0F, 6.0F, 4.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 90.0F, 0.0F).origin(0.0F, 0.0F, 0.0F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(12.0F, 7.0F, 4.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(11.0F, 7.0F, 12.0F, 10.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(4.0F, 7.0F, 5.0F, 10.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(-12.0F, 0.0F, 3.0F).to(-4.0F, 3.0F, 4.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 90.0F, 0.0F).origin(0.0F, 0.0F, 0.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(11.0F, 6.0F, 3.0F, 5.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(11.0F, 3.0F, 3.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(10.0F, 3.0F, 11.0F, 6.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(3.0F, 3.0F, 4.0F, 6.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(4.0F, 0.0F, 4.0F).to(12.0F, 1.0F, 12.0F)
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(4.0F, 12.0F, 12.0F, 4.0F).texture(IcariaTextureSlots.SMOOTH_LOG))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(4.0F, 4.0F, 12.0F, 12.0F).texture(IcariaTextureSlots.SMOOTH_LOG)))
			.build();
	}
}
