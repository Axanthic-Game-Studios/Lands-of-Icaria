package com.axanthic.icaria.common.shapes;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;

import java.util.stream.Stream;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public class BucketVoxelShapes {
	public static final VoxelShape NORTH = Stream.of(Block.box(2.0D, 6.0D, 7.0D, 3.0D, 14.0D, 9.0D), Block.box(3.0D, 13.5D, 7.0D, 13.0D, 14.5D, 9.0D), Block.box(13.0D, 6.0D, 7.0D, 14.0D, 14.0D, 9.0D), Block.box(4.0D, 6.0D, 3.0D, 12.0D, 9.0D, 4.0D), Block.box(4.0D, 3.0D, 3.0D, 12.0D, 6.0D, 4.0D), Block.box(4.0D, 0.0D, 3.0D, 12.0D, 3.0D, 4.0D), Block.box(12.0D, 6.0D, 4.0D, 13.0D, 9.0D, 12.0D), Block.box(12.0D, 3.0D, 4.0D, 13.0D, 6.0D, 12.0D), Block.box(12.0D, 0.0D, 4.0D, 13.0D, 3.0D, 12.0D), Block.box(4.0D, 6.0D, 12.0D, 12.0D, 9.0D, 13.0D), Block.box(4.0D, 3.0D, 12.0D, 12.0D, 6.0D, 13.0D), Block.box(4.0D, 0.0D, 12.0D, 12.0D, 3.0D, 13.0D), Block.box(3.0D, 6.0D, 4.0D, 4.0D, 9.0D, 12.0D), Block.box(3.0D, 3.0D, 4.0D, 4.0D, 6.0D, 12.0D), Block.box(3.0D, 0.0D, 4.0D, 4.0D, 3.0D, 12.0D), Block.box(4.0D, 0.0D, 4.0D, 12.0D, 1.0D, 12.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
	public static final VoxelShape EAST = Stream.of(Block.box(7.0D, 6.0D, 2.0D, 9.0D, 14.0D, 3.0D), Block.box(7.0D, 13.5D, 3.0D, 9.0D, 14.5D, 13.0D), Block.box(7.0D, 6.0D, 13.0D, 9.0D, 14.0D, 14.0D), Block.box(12.0D, 6.0D, 4.0D, 13.0D, 9.0D, 12.0D), Block.box(12.0D, 3.0D, 4.0D, 13.0D, 6.0D, 12.0D), Block.box(12.0D, 0.0D, 4.0D, 13.0D, 3.0D, 12.0D), Block.box(4.0D, 6.0D, 12.0D, 12.0D, 9.0D, 13.0D), Block.box(4.0D, 3.0D, 12.0D, 12.0D, 6.0D, 13.0D), Block.box(4.0D, 0.0D, 12.0D, 12.0D, 3.0D, 13.0D), Block.box(3.0D, 6.0D, 4.0D, 4.0D, 9.0D, 12.0D), Block.box(3.0D, 3.0D, 4.0D, 4.0D, 6.0D, 12.0D), Block.box(3.0D, 0.0D, 4.0D, 4.0D, 3.0D, 12.0D), Block.box(4.0D, 6.0D, 3.0D, 12.0D, 9.0D, 4.0D), Block.box(4.0D, 3.0D, 3.0D, 12.0D, 6.0D, 4.0D), Block.box(4.0D, 0.0D, 3.0D, 12.0D, 3.0D, 4.0D), Block.box(4.0D, 0.0D, 4.0D, 12.0D, 1.0D, 12.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
	public static final VoxelShape SOUTH = Stream.of(Block.box(13.0D, 6.0D, 7.0D, 14.0D, 14.0D, 9.0D), Block.box(3.0D, 13.5D, 7.0D, 13.0D, 14.5D, 9.0D), Block.box(2.0D, 6.0D, 7.0D, 3.0D, 14.0D, 9.0D), Block.box(4.0D, 6.0D, 12.0D, 12.0D, 9.0D, 13.0D), Block.box(4.0D, 3.0D, 12.0D, 12.0D, 6.0D, 13.0D), Block.box(4.0D, 0.0D, 12.0D, 12.0D, 3.0D, 13.0D), Block.box(3.0D, 6.0D, 4.0D, 4.0D, 9.0D, 12.0D), Block.box(3.0D, 3.0D, 4.0D, 4.0D, 6.0D, 12.0D), Block.box(3.0D, 0.0D, 4.0D, 4.0D, 3.0D, 12.0D), Block.box(4.0D, 6.0D, 3.0D, 12.0D, 9.0D, 4.0D), Block.box(4.0D, 3.0D, 3.0D, 12.0D, 6.0D, 4.0D), Block.box(4.0D, 0.0D, 3.0D, 12.0D, 3.0D, 4.0D), Block.box(12.0D, 6.0D, 4.0D, 13.0D, 9.0D, 12.0D), Block.box(12.0D, 3.0D, 4.0D, 13.0D, 6.0D, 12.0D), Block.box(12.0D, 0.0D, 4.0D, 13.0D, 3.0D, 12.0D), Block.box(4.0D, 0.0D, 4.0D, 12.0D, 1.0D, 12.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
	public static final VoxelShape WEST = Stream.of(Block.box(7.0D, 6.0D, 13.0D, 9.0D, 14.0D, 14.0D), Block.box(7.0D, 13.5D, 3.0D, 9.0D, 14.5D, 13.0D), Block.box(7.0D, 6.0D, 2.0D, 9.0D, 14.0D, 3.0D), Block.box(3.0D, 6.0D, 4.0D, 4.0D, 9.0D, 12.0D), Block.box(3.0D, 3.0D, 4.0D, 4.0D, 6.0D, 12.0D), Block.box(3.0D, 0.0D, 4.0D, 4.0D, 3.0D, 12.0D), Block.box(4.0D, 6.0D, 3.0D, 12.0D, 9.0D, 4.0D), Block.box(4.0D, 3.0D, 3.0D, 12.0D, 6.0D, 4.0D), Block.box(4.0D, 0.0D, 3.0D, 12.0D, 3.0D, 4.0D), Block.box(12.0D, 6.0D, 4.0D, 13.0D, 9.0D, 12.0D), Block.box(12.0D, 3.0D, 4.0D, 13.0D, 6.0D, 12.0D), Block.box(12.0D, 0.0D, 4.0D, 13.0D, 3.0D, 12.0D), Block.box(4.0D, 6.0D, 12.0D, 12.0D, 9.0D, 13.0D), Block.box(4.0D, 3.0D, 12.0D, 12.0D, 6.0D, 13.0D), Block.box(4.0D, 0.0D, 12.0D, 12.0D, 3.0D, 13.0D), Block.box(4.0D, 0.0D, 4.0D, 12.0D, 1.0D, 12.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
}
