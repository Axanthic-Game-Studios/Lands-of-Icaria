package com.axanthic.icaria.common.block;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;
import com.axanthic.icaria.common.entity.BucketBlockEntity;
import com.axanthic.icaria.common.enums.BucketHandle;
import com.axanthic.icaria.common.enums.Fill;
import com.axanthic.icaria.common.helper.IcariaCommonHelper;
import com.axanthic.icaria.common.registry.IcariaBlockStateProperties;
import com.axanthic.icaria.common.registry.IcariaFluids;
import com.axanthic.icaria.common.registry.IcariaItems;
import com.axanthic.icaria.common.registry.IcariaSoundEvents;
import com.axanthic.icaria.common.shapes.BucketVoxelShapes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public class BucketBlock extends Block implements EntityBlock, MediterraneanWaterloggedBlock {
	public BucketBlock(Properties pProperties) {
		super(pProperties);
		this.registerDefaultState(this.getStateDefinition().any().setValue(IcariaBlockStateProperties.BUCKET_FILL, 0).setValue(IcariaBlockStateProperties.BUCKET_HANDLE, BucketHandle.DOWN).setValue(IcariaBlockStateProperties.FILL, Fill.NONE).setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH).setValue(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, false).setValue(BlockStateProperties.WATERLOGGED, false));
	}

	@Override
	public boolean canSurvive(BlockState pBlockState, LevelReader pLevelReader, BlockPos pBlockPos) {
		return IcariaCommonHelper.hasRigidBlockBelow(pBlockPos, pLevelReader);
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState pBlockState) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState pBlockState, Level pLevel, BlockPos pBlockPos, Direction pDirection) {
		return pBlockState.getValue(IcariaBlockStateProperties.BUCKET_FILL) * 5;
	}

	@Override
	public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
		pBuilder.add(IcariaBlockStateProperties.BUCKET_FILL, IcariaBlockStateProperties.BUCKET_HANDLE, IcariaBlockStateProperties.FILL, BlockStateProperties.HORIZONTAL_FACING, IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, BlockStateProperties.WATERLOGGED);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pBlockPos, BlockState pBlockState) {
		return new BucketBlockEntity(pBlockPos, pBlockState);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext pBlockPlaceContext) {
		var fluid = pBlockPlaceContext.getLevel().getFluidState(pBlockPlaceContext.getClickedPos()).getType();
		return this.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, pBlockPlaceContext.getHorizontalDirection().getOpposite()).setValue(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, fluid == IcariaFluids.MEDITERRANEAN_WATER.get()).setValue(BlockStateProperties.WATERLOGGED, fluid == Fluids.WATER);
	}

	@Override
	public BlockState mirror(BlockState pBlockState, Mirror pMirror) {
		return pBlockState.setValue(BlockStateProperties.HORIZONTAL_FACING, pMirror.mirror(pBlockState.getValue(BlockStateProperties.HORIZONTAL_FACING)));
	}

	@Override
	public BlockState rotate(BlockState pBlockState, Rotation pRotation) {
		return pBlockState.setValue(BlockStateProperties.HORIZONTAL_FACING, pRotation.rotate(pBlockState.getValue(BlockStateProperties.HORIZONTAL_FACING)));
	}

	@Override
	public BlockState updateShape(BlockState pBlockState, LevelReader pLevelReader, ScheduledTickAccess pScheduledTickAccess, BlockPos pBlockPos, Direction pDirection, BlockPos pBlockPosFaced, BlockState pBlockStateFaced, RandomSource pRandomSource) {
		IcariaCommonHelper.scheduleTick(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, pBlockPos, pBlockState, IcariaFluids.MEDITERRANEAN_WATER.get(), pLevelReader, pScheduledTickAccess);
		IcariaCommonHelper.scheduleTick(BlockStateProperties.WATERLOGGED, pBlockPos, pBlockState, Fluids.WATER, pLevelReader, pScheduledTickAccess);
		return pBlockState.canSurvive(pLevelReader, pBlockPos) ? super.updateShape(pBlockState, pLevelReader, pScheduledTickAccess, pBlockPos, pDirection, pBlockPosFaced, pBlockStateFaced, pRandomSource) : Blocks.AIR.defaultBlockState();
	}

	@Override
	public FluidState getFluidState(BlockState pBlockState) {
		return pBlockState.getValue(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED) ? IcariaFluids.MEDITERRANEAN_WATER.get().getSource(false) : pBlockState.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(pBlockState);
	}

	@Override
	public InteractionResult useItemOn(ItemStack pItemStack, BlockState pBlockState, Level pLevel, BlockPos pBlockPos, Player pPlayer, InteractionHand pInteractionHand, BlockHitResult pBlockHitResult) {
		var fill = pBlockState.getValue(IcariaBlockStateProperties.BUCKET_FILL);
		if (pBlockState.getValue(IcariaBlockStateProperties.FILL) == Fill.NONE) {
			return this.fill(pBlockPos, pBlockState, pInteractionHand, pItemStack, pLevel, pPlayer);
		} else if (pBlockState.getValue(IcariaBlockStateProperties.FILL) == Fill.POWDER_SNOW) {
			return this.powderSnow(pBlockPos, pBlockState, pInteractionHand, pItemStack, pLevel, pPlayer);
		} else if (pBlockState.getValue(IcariaBlockStateProperties.FILL) == Fill.WATER) {
			return this.water(pBlockPos, pBlockState, pInteractionHand, pItemStack, pLevel, pPlayer, fill);
		} else if (pBlockState.getValue(IcariaBlockStateProperties.FILL) == Fill.MEDITERRANEAN_WATER) {
			return this.mediterraneanWater(pBlockPos, pBlockState, pInteractionHand, pItemStack, pLevel, pPlayer);
		} else {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
	}

	public InteractionResult fill(BlockPos pBlockPos, BlockState pBlockState, InteractionHand pInteractionHand, ItemStack pItemStack, Level pLevel, Player pPlayer) {
		if (pItemStack.is(Items.POWDER_SNOW_BUCKET)) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.BUCKET), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BUCKET_EMPTY_POWDER_SNOW, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.POWDER_SNOW).setValue(IcariaBlockStateProperties.BUCKET_FILL, 3));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.POWDER_SNOW_BUCKET));
			return InteractionResult.SUCCESS;
		} else if (pItemStack.is(Items.WATER_BUCKET)) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.BUCKET), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.WATER).setValue(IcariaBlockStateProperties.BUCKET_FILL, 3));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.WATER_BUCKET));
			return InteractionResult.SUCCESS;
		} else if (pItemStack.is(IcariaItems.MEDITERRANEAN_WATER_BUCKET.get())) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.BUCKET), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.MEDITERRANEAN_WATER).setValue(IcariaBlockStateProperties.BUCKET_FILL, 3));
			pPlayer.awardStat(Stats.ITEM_USED.get(IcariaItems.MEDITERRANEAN_WATER_BUCKET.get()));
			return InteractionResult.SUCCESS;
		} else if (pItemStack.is(Items.POTION) && pItemStack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER)) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.GLASS_BOTTLE), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.WATER).setValue(IcariaBlockStateProperties.BUCKET_FILL, 1));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.POTION));
			return InteractionResult.SUCCESS;
		} else {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
	}

	public InteractionResult powderSnow(BlockPos pBlockPos, BlockState pBlockState, InteractionHand pInteractionHand, ItemStack pItemStack, Level pLevel, Player pPlayer) {
		if (pItemStack.is(Items.BUCKET)) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.POWDER_SNOW_BUCKET), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BUCKET_FILL_POWDER_SNOW, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.NONE).setValue(IcariaBlockStateProperties.BUCKET_FILL, 0));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.BUCKET));
			return InteractionResult.SUCCESS;
		} else {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
	}

	public InteractionResult water(BlockPos pBlockPos, BlockState pBlockState, InteractionHand pInteractionHand, ItemStack pItemStack, Level pLevel, Player pPlayer, int pFill) {
		if (pItemStack.is(Items.BUCKET) && pFill == 3) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.WATER_BUCKET), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.NONE).setValue(IcariaBlockStateProperties.BUCKET_FILL, 0));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.BUCKET));
			return InteractionResult.SUCCESS;
		} else if (pItemStack.is(Items.POTION) && pItemStack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER) && pFill < 3) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(Items.GLASS_BOTTLE), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.WATER).setValue(IcariaBlockStateProperties.BUCKET_FILL, pFill + 1));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.POTION));
			return InteractionResult.SUCCESS;
		} else if (pItemStack.is(Items.GLASS_BOTTLE) && pFill > 1) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, PotionContents.createItemStack(Items.POTION, Potions.WATER), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.WATER).setValue(IcariaBlockStateProperties.BUCKET_FILL, pFill - 1));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.GLASS_BOTTLE));
			return InteractionResult.SUCCESS;
		} else if (pItemStack.is(Items.GLASS_BOTTLE) && pFill > 0) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, PotionContents.createItemStack(Items.POTION, Potions.WATER), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.NONE).setValue(IcariaBlockStateProperties.BUCKET_FILL, 0));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.GLASS_BOTTLE));
			return InteractionResult.SUCCESS;
		} else {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
	}

	public InteractionResult mediterraneanWater(BlockPos pBlockPos, BlockState pBlockState, InteractionHand pInteractionHand, ItemStack pItemStack, Level pLevel, Player pPlayer) {
		if (pItemStack.is(Items.BUCKET)) {
			IcariaCommonHelper.setItemInHand(pInteractionHand, new ItemStack(IcariaItems.MEDITERRANEAN_WATER_BUCKET.get()), pPlayer);
			pLevel.playSound(null, pBlockPos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.FILL, Fill.NONE).setValue(IcariaBlockStateProperties.BUCKET_FILL, 0));
			pPlayer.awardStat(Stats.ITEM_USED.get(Items.BUCKET));
			return InteractionResult.SUCCESS;
		} else {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
	}

	@Override
	public InteractionResult useWithoutItem(BlockState pBlockState, Level pLevel, BlockPos pBlockPos, Player pPlayer, BlockHitResult pBlockHitResult) {
		if (pBlockState.getValue(IcariaBlockStateProperties.BUCKET_HANDLE) == BucketHandle.DOWN) {
			pLevel.playSound(null, pBlockPos, IcariaSoundEvents.BUCKET_HANDLE, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.BUCKET_HANDLE, BucketHandle.UP));
			return InteractionResult.SUCCESS;
		} else if (pBlockState.getValue(IcariaBlockStateProperties.BUCKET_HANDLE) == BucketHandle.UP) {
			pLevel.playSound(null, pBlockPos, IcariaSoundEvents.BUCKET_HANDLE, SoundSource.BLOCKS);
			pLevel.setBlockAndUpdate(pBlockPos, pBlockState.setValue(IcariaBlockStateProperties.BUCKET_HANDLE, BucketHandle.DOWN));
			return InteractionResult.SUCCESS;
		} else {
			return InteractionResult.PASS;
		}
	}

	@Override
	public VoxelShape getShape(BlockState pBlockState, BlockGetter pBlockGetter, BlockPos pBlockPos, CollisionContext pCollisionContext) {
		return switch (pBlockState.getValue(BlockStateProperties.HORIZONTAL_FACING)) {
			case NORTH -> this.getNorth(pBlockState);
			case EAST -> this.getEast(pBlockState);
			case SOUTH -> this.getSouth(pBlockState);
			case WEST -> this.getWest(pBlockState);
			default -> Shapes.block();
		};
	}

	public VoxelShape getNorth(BlockState pBlockState) {
		return switch (pBlockState.getValue(IcariaBlockStateProperties.BUCKET_HANDLE)) {
			case DOWN -> BucketVoxelShapes.HANDLE_DOWN_NORTH;
			case UP -> BucketVoxelShapes.HANDLE_UP_NORTH;
		};
	}

	public VoxelShape getEast(BlockState pBlockState) {
		return switch (pBlockState.getValue(IcariaBlockStateProperties.BUCKET_HANDLE)) {
			case DOWN -> BucketVoxelShapes.HANDLE_DOWN_EAST;
			case UP -> BucketVoxelShapes.HANDLE_UP_EAST;
		};
	}

	public VoxelShape getSouth(BlockState pBlockState) {
		return switch (pBlockState.getValue(IcariaBlockStateProperties.BUCKET_HANDLE)) {
			case DOWN -> BucketVoxelShapes.HANDLE_DOWN_SOUTH;
			case UP -> BucketVoxelShapes.HANDLE_UP_SOUTH;
		};
	}

	public VoxelShape getWest(BlockState pBlockState) {
		return switch (pBlockState.getValue(IcariaBlockStateProperties.BUCKET_HANDLE)) {
			case DOWN -> BucketVoxelShapes.HANDLE_DOWN_WEST;
			case UP -> BucketVoxelShapes.HANDLE_UP_WEST;
		};
	}
}
