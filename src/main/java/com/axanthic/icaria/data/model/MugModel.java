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

public class MugModel {

	public static ExtendedModelTemplate template() {
		return ExtendedModelTemplateBuilder.builder().parent(IcariaModelProvider.blockFile(IcariaIds.MC, "block"))
			.element(elementBuilder -> elementBuilder.from(9.5F, 0.0F, 7.0F).to(10.5F, 5.5F, 9.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(10.5F, 0.0F, 8.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(2.0F, 11.0F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R90))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(2.0F, 6.0F, 4.0F, 7.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R270))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(3.0F, 6.5F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(2.0F, 6.5F, 3.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(4.0F, 6.5F, 2.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(2.0F, 6.5F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(8.75F, 0.0F, 8.75F).to(10.75F, 5.75F, 9.75F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 45.0F, 0.0F).origin(9.75F, 0.0F, 9.75F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(12.0F, 6.0F, 14.0F, 7.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(14.0F, 6.25F, 12.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(12.0F, 6.25F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(12.0F, 6.25F, 13.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(13.0F, 6.25F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(7.0F, 0.0F, 9.5F).to(9.0F, 5.5F, 10.5F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 10.5F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(2.0F, 11.0F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(2.0F, 6.0F, 4.0F, 7.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(4.0F, 6.5F, 2.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(2.0F, 6.5F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(2.0F, 6.5F, 3.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(3.0F, 6.5F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(6.25F, 0.0F, 8.75F).to(7.25F, 5.25F, 10.75F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 45.0F, 0.0F).origin(6.25F, 0.0F, 9.75F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R270))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(12.0F, 6.0F, 14.0F, 7.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R90))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(12.0F, 6.75F, 13.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(13.0F, 6.75F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(12.0F, 6.75F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(14.0F, 6.75F, 12.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(5.5F, 0.0F, 7.0F).to(6.5F, 5.75F, 9.0F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(5.5F, 0.0F, 8.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(2.0F, 11.0F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R270))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(2.0F, 6.0F, 4.0F, 7.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R90))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(2.0F, 6.25F, 3.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(3.0F, 6.25F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(2.0F, 6.25F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(4.0F, 6.25F, 2.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(5.25F, 0.0F, 6.25F).to(7.25F, 6.0F, 7.25F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 45.0F, 0.0F).origin(6.25F, 0.0F, 6.25F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R180))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(12.0F, 6.0F, 14.0F, 7.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R180))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(12.0F, 6.0F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(14.0F, 6.0F, 12.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(13.0F, 6.0F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(12.0F, 6.0F, 13.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(7.0F, 0.0F, 5.5F).to(9.0F, 5.75F, 6.5F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(8.0F, 0.0F, 5.5F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(2.0F, 11.0F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R180))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(2.0F, 6.0F, 4.0F, 7.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R180))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(2.0F, 6.25F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(4.0F, 6.25F, 2.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(3.0F, 6.25F, 4.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(2.0F, 6.25F, 3.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(8.75F, 0.0F, 5.25F).to(9.75F, 5.25F, 7.25F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 45.0F, 0.0F).origin(9.75F, 0.0F, 6.25F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(12.0F, 11.0F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R90))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(12.0F, 6.0F, 14.0F, 7.0F).texture(IcariaTextureSlots.LADDER).rotation(Quadrant.R270))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(13.0F, 6.75F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(12.0F, 6.75F, 13.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(14.0F, 6.75F, 12.0F, 12.0F).texture(IcariaTextureSlots.LADDER))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(12.0F, 6.75F, 14.0F, 12.0F).texture(IcariaTextureSlots.LADDER)))
			.element(elementBuilder -> elementBuilder.from(3.5F, 4.0F, 7.5F).to(5.5F, 5.0F, 8.5F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(16.0F, 0.0F, 0.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(0.0F, 4.0F, 1.0F, 6.0F).texture(IcariaTextureSlots.STRIPPED_LOG).rotation(Quadrant.R90))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(0.0F, 4.0F, 1.0F, 6.0F).texture(IcariaTextureSlots.STRIPPED_LOG).rotation(Quadrant.R90))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(0.0F, 4.0F, 1.0F, 6.0F).texture(IcariaTextureSlots.STRIPPED_LOG).rotation(Quadrant.R270))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(0.0F, 4.0F, 1.0F, 6.0F).texture(IcariaTextureSlots.STRIPPED_LOG).rotation(Quadrant.R90))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(0.0F, 5.0F, 1.0F, 6.0F).texture(IcariaTextureSlots.STRIPPED_LOG)))
			.element(elementBuilder -> elementBuilder.from(3.5F, 1.0F, 7.5F).to(4.5F, 4.0F, 8.5F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(16.0F, 0.0F, 0.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(14.0F, 11.0F, 15.0F, 12.0F).texture(IcariaTextureSlots.STRIPPED_LOG).rotation(Quadrant.R270))
				.face(Direction.NORTH, faceBuilder -> faceBuilder.uvs(14.0F, 9.0F, 15.0F, 12.0F).texture(IcariaTextureSlots.STRIPPED_LOG))
				.face(Direction.SOUTH, faceBuilder -> faceBuilder.uvs(14.0F, 9.0F, 15.0F, 12.0F).texture(IcariaTextureSlots.STRIPPED_LOG))
				.face(Direction.WEST, faceBuilder -> faceBuilder.uvs(14.0F, 9.0F, 15.0F, 12.0F).texture(IcariaTextureSlots.STRIPPED_LOG))
				.face(Direction.EAST, faceBuilder -> faceBuilder.uvs(14.0F, 9.0F, 15.0F, 12.0F).texture(IcariaTextureSlots.STRIPPED_LOG)))
			.element(elementBuilder -> elementBuilder.from(6.5F, 0.0F, 6.5F).to(9.5F, 1.0F, 9.5F)
				.rotation(rotationBuilder -> rotationBuilder.eulerXYZ(0.0F, 0.0F, 0.0F).origin(16.0F, 0.0F, 0.0F))
				.face(Direction.DOWN, faceBuilder -> faceBuilder.uvs(7.0F, 10.0F, 10.0F, 7.0F).texture(IcariaTextureSlots.STRIPPED_LOG_TOP).rotation(Quadrant.R270))
				.face(Direction.UP, faceBuilder -> faceBuilder.uvs(7.0F, 7.0F, 10.0F, 10.0F).texture(IcariaTextureSlots.STRIPPED_LOG_TOP).rotation(Quadrant.R90)))
			.build();
	}
}
