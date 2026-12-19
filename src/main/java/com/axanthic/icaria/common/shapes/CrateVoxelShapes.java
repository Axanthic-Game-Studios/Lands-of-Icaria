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

public class CrateVoxelShapes {
	public static final VoxelShape NORTH = Stream.of(Block.box(3.0D, 5.0D, 0.0D, 13.0D, 6.0D, 1.0D), Block.box(13.0D, 5.0D, 0.0D, 14.0D, 6.0D, 16.0D), Block.box(3.0D, 5.0D, 15.0D, 13.0D, 6.0D, 16.0D), Block.box(2.0D, 5.0D, 0.0D, 3.0D, 6.0D, 16.0D), Block.box(3.0D, 4.0D, 0.0D, 6.0D, 5.0D, 1.0D), Block.box(3.0D, 1.0D, 0.0D, 13.0D, 4.0D, 1.0D), Block.box(10.0D, 4.0D, 0.0D, 13.0D, 5.0D, 1.0D), Block.box(13.0D, 1.0D, 0.0D, 14.0D, 5.0D, 16.0D), Block.box(10.0D, 4.0D, 15.0D, 13.0D, 5.0D, 16.0D), Block.box(3.0D, 1.0D, 15.0D, 13.0D, 4.0D, 16.0D), Block.box(3.0D, 4.0D, 15.0D, 6.0D, 5.0D, 16.0D), Block.box(2.0D, 1.0D, 0.0D, 3.0D, 5.0D, 16.0D), Block.box(3.0D, 0.0D, 0.0D, 13.0D, 1.0D, 1.0D), Block.box(13.0D, 0.0D, 0.0D, 14.0D, 1.0D, 16.0D), Block.box(3.0D, 0.0D, 15.0D, 13.0D, 1.0D, 16.0D), Block.box(2.0D, 0.0D, 0.0D, 3.0D, 1.0D, 16.0D), Block.box(3.0D, 0.0D, 1.0D, 13.0D, 1.0D, 15.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
	public static final VoxelShape EAST = Stream.of(Block.box(15.0D, 5.0D, 3.0D, 16.0D, 6.0D, 13.0D), Block.box(0.0D, 5.0D, 13.0D, 16.0D, 6.0D, 14.0D), Block.box(0.0D, 5.0D, 3.0D, 1.0D, 6.0D, 13.0D), Block.box(0.0D, 5.0D, 2.0D, 16.0D, 6.0D, 3.0D), Block.box(15.0D, 4.0D, 3.0D, 16.0D, 5.0D, 6.0D), Block.box(15.0D, 1.0D, 3.0D, 16.0D, 4.0D, 13.0D), Block.box(15.0D, 4.0D, 10.0D, 16.0D, 5.0D, 13.0D), Block.box(0.0D, 1.0D, 13.0D, 16.0D, 5.0D, 14.0D), Block.box(0.0D, 4.0D, 10.0D, 1.0D, 5.0D, 13.0D), Block.box(0.0D, 1.0D, 3.0D, 1.0D, 4.0D, 13.0D), Block.box(0.0D, 4.0D, 3.0D, 1.0D, 5.0D, 6.0D), Block.box(0.0D, 1.0D, 2.0D, 16.0D, 5.0D, 3.0D), Block.box(15.0D, 0.0D, 3.0D, 16.0D, 1.0D, 13.0D), Block.box(0.0D, 0.0D, 13.0D, 16.0D, 1.0D, 14.0D), Block.box(0.0D, 0.0D, 3.0D, 1.0D, 1.0D, 13.0D), Block.box(0.0D, 0.0D, 2.0D, 16.0D, 1.0D, 3.0D), Block.box(1.0D, 0.0D, 3.0D, 15.0D, 1.0D, 13.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
	public static final VoxelShape SOUTH = Stream.of(Block.box(3.0D, 5.0D, 15.0D, 13.0D, 6.0D, 16.0D), Block.box(2.0D, 5.0D, 0.0D, 3.0D, 6.0D, 16.0D), Block.box(3.0D, 5.0D, 0.0D, 13.0D, 6.0D, 1.0D), Block.box(13.0D, 5.0D, 0.0D, 14.0D, 6.0D, 16.0D), Block.box(10.0D, 4.0D, 15.0D, 13.0D, 5.0D, 16.0D), Block.box(3.0D, 1.0D, 15.0D, 13.0D, 4.0D, 16.0D), Block.box(3.0D, 4.0D, 15.0D, 6.0D, 5.0D, 16.0D), Block.box(2.0D, 1.0D, 0.0D, 3.0D, 5.0D, 16.0D), Block.box(3.0D, 4.0D, 0.0D, 6.0D, 5.0D, 1.0D), Block.box(3.0D, 1.0D, 0.0D, 13.0D, 4.0D, 1.0D), Block.box(10.0D, 4.0D, 0.0D, 13.0D, 5.0D, 1.0D), Block.box(13.0D, 1.0D, 0.0D, 14.0D, 5.0D, 16.0D), Block.box(3.0D, 0.0D, 15.0D, 13.0D, 1.0D, 16.0D), Block.box(2.0D, 0.0D, 0.0D, 3.0D, 1.0D, 16.0D), Block.box(3.0D, 0.0D, 0.0D, 13.0D, 1.0D, 1.0D), Block.box(13.0D, 0.0D, 0.0D, 14.0D, 1.0D, 16.0D), Block.box(3.0D, 0.0D, 1.0D, 13.0D, 1.0D, 15.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();
	public static final VoxelShape WEST = Stream.of(Block.box(0.0D, 5.0D, 3.0D, 1.0D, 6.0D, 13.0D), Block.box(0.0D, 5.0D, 2.0D, 16.0D, 6.0D, 3.0D), Block.box(15.0D, 5.0D, 3.0D, 16.0D, 6.0D, 13.0D), Block.box(0.0D, 5.0D, 13.0D, 16.0D, 6.0D, 14.0D), Block.box(0.0D, 4.0D, 10.0D, 1.0D, 5.0D, 13.0D), Block.box(0.0D, 1.0D, 3.0D, 1.0D, 4.0D, 13.0D), Block.box(0.0D, 4.0D, 3.0D, 1.0D, 5.0D, 6.0D), Block.box(0.0D, 1.0D, 2.0D, 16.0D, 5.0D, 3.0D), Block.box(15.0D, 4.0D, 3.0D, 16.0D, 5.0D, 6.0D), Block.box(15.0D, 1.0D, 3.0D, 16.0D, 4.0D, 13.0D), Block.box(15.0D, 4.0D, 10.0D, 16.0D, 5.0D, 13.0D), Block.box(0.0D, 1.0D, 13.0D, 16.0D, 5.0D, 14.0D), Block.box(0.0D, 0.0D, 3.0D, 1.0D, 1.0D, 13.0D), Block.box(0.0D, 0.0D, 2.0D, 16.0D, 1.0D, 3.0D), Block.box(15.0D, 0.0D, 3.0D, 16.0D, 1.0D, 13.0D), Block.box(0.0D, 0.0D, 13.0D, 16.0D, 1.0D, 14.0D), Block.box(1.0D, 0.0D, 3.0D, 15.0D, 1.0D, 13.0D)).reduce((a, b) -> Shapes.join(a, b, BooleanOp.OR)).get();

	public static final VoxelShape NORTH_COLLISION = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 6.0D, 16.0D);
	public static final VoxelShape EAST_COLLISION = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 6.0D, 14.0D);
	public static final VoxelShape SOUTH_COLLISION = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 6, 16.0D);
	public static final VoxelShape WEST_COLLISION = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 6.0D, 14.0D);
}
