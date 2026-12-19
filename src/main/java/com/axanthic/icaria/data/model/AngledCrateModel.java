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

public class AngledCrateModel {

	public static ExtendedModelTemplate template() {
		return ExtendedModelTemplateBuilder.builder().parent(IcariaModelProvider.blockFile(IcariaIds.MC, "block"))
			.element(elementBuilder -> elementBuilder.from(3.0F, 5.0F, 4.675F).to(13.0F, 6.0F, 5.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 0.0F, 13.0F, 1.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 0.0F, 13.0F, 1.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(3.0F, 0.0F, 13.0F, 1.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 0.0F, 13.0F, 1.0F).texture(IcariaTextureSlots.LOG)))
			.element(elementBuilder -> elementBuilder.from(13.0F, 5.0F, 4.675F).to(14.0F, 6.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 1.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R90))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 15.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R270))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 5.0F, 19.675F).to(13.0F, 6.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 15.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 15.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(3.0F, 15.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 15.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180)))
			.element(elementBuilder -> elementBuilder.from(2.0F, 5.0F, 4.675F).to(3.0F, 6.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 1.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R90))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(2.0F, 15.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R270))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 4.0F, 4.675F).to(6.0F, 5.0F, 5.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(10.0F, 8.0F, 13.0F, 9.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(10.0F, 8.0F, 11.0F, 9.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 8.0F, 10.0F, 9.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 1.0F, 4.675F).to(13.0F, 4.0F, 5.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 9.0F, 13.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 9.0F, 3.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(3.0F, 9.0F, 13.0F, 10.0F).texture(IcariaTextureSlots.PLANKS).rotation(Quadrant.R180)))
			.element(elementBuilder -> elementBuilder.from(10.0F, 4.0F, 4.675F).to(13.0F, 5.0F, 5.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 8.0F, 6.0F, 9.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(6.0F, 8.0F, 3.0F, 9.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(5.0F, 8.0F, 6.0F, 9.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(13.0F, 1.0F, 4.675F).to(14.0F, 5.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(15.0F, 8.0F, 16.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(0.0F, 8.0F, 16.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(0.0F, 8.0F, 1.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(16.0F, 8.0F, 0.0F, 12.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(10.0F, 4.0F, 19.675F).to(13.0F, 5.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(10.0F, 8.0F, 13.0F, 9.0F).texture(IcariaTextureSlots.PLANKS).rotation(Quadrant.R180))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(10.0F, 8.0F, 13.0F, 9.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(10.0F, 8.0F, 11.0F, 9.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 1.0F, 19.675F).to(13.0F, 4.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(13.0F, 9.0F, 3.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 9.0F, 13.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(3.0F, 9.0F, 13.0F, 10.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 4.0F, 19.675F).to(6.0F, 5.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 8.0F, 6.0F, 9.0F).texture(IcariaTextureSlots.PLANKS).rotation(Quadrant.R180))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(5.0F, 8.0F, 6.0F, 9.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 8.0F, 6.0F, 9.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(2.0F, 1.0F, 4.675F).to(3.0F, 5.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(0.0F, 8.0F, 1.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(16.0F, 8.0F, 0.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(15.0F, 8.0F, 16.0F, 12.0F).texture(IcariaTextureSlots.PLANKS))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(0.0F, 8.0F, 16.0F, 12.0F).texture(IcariaTextureSlots.PLANKS)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 0.0F, 4.675F).to(13.0F, 1.0F, 5.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 15.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 10.325F, 13.0F, 11.325F).texture(IcariaTextureSlots.LOG)))
			.element(elementBuilder -> elementBuilder.from(13.0F, 0.0F, 4.675F).to(14.0F, 1.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(13.0F, 15.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R270))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 1.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(13.0F, 0.0F, 14.0F, 16.0F).texture(IcariaTextureSlots.LOG)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 0.0F, 19.675F).to(13.0F, 1.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 15.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 0.0F, 13.0F, 1.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R180)))
			.element(elementBuilder -> elementBuilder.from(2.0F, 0.0F, 4.675F).to(3.0F, 1.0F, 20.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(2.0F, 15.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 1.0F).texture(IcariaTextureSlots.LOG))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG).rotation(Quadrant.R90))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(2.0F, 0.0F, 3.0F, 16.0F).texture(IcariaTextureSlots.LOG)))
			.element(elementBuilder -> elementBuilder.from(3.0F, 0.0F, 5.675F).to(13.0F, 1.0F, 19.675F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(-45.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 4.675F))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(3.0F, 0.0F, 13.0F, 14.0F).texture(IcariaTextureSlots.STRIPPED_LOG))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(3.0F, 2.0F, 13.0F, 16.0F).texture(IcariaTextureSlots.STRIPPED_LOG)))
			.build();
	}
}
