package com.axanthic.icaria.common.block;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;
import com.axanthic.icaria.common.entity.LootVaseEntity;
import com.axanthic.icaria.common.helper.IcariaCommonHelper;
import com.axanthic.icaria.common.ids.IcariaLootTableIds;
import com.axanthic.icaria.common.payload.LootVasePayload;
import com.axanthic.icaria.common.registry.*;
import com.axanthic.icaria.common.shapes.LootVaseVoxelShapes;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.neoforged.neoforge.network.PacketDistributor;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public class LootVaseBlock extends Block implements MediterraneanWaterloggedBlock {
	public LootVaseBlock(Properties pProperties) {
		super(pProperties);
		this.registerDefaultState(this.getStateDefinition().any().setValue(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, false).setValue(IcariaBlockStateProperties.LOOT_VASE_VARIANT, 0).setValue(BlockStateProperties.WATERLOGGED, false));
	}

	@Override
	public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
		pBuilder.add(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, IcariaBlockStateProperties.LOOT_VASE_VARIANT, BlockStateProperties.WATERLOGGED);
	}

	@Override
	public void onPlace(BlockState pBlockStateNew, Level pLevel, BlockPos pBlockPos, BlockState pBlockStateOld, boolean pMovedByPiston) {
		pLevel.scheduleTick(pBlockPos, this, 0);
	}

	@Override
	public void onProjectileHit(Level pLevel, BlockState pBlockState, BlockHitResult pBlockHitResult, Projectile pProjectile) {
		var blockPos = pBlockHitResult.getBlockPos();
		if (pLevel instanceof ServerLevel serverLevel && pProjectile.mayBreak(serverLevel, blockPos) && pProjectile.mayInteract(serverLevel, blockPos)) {
			pLevel.destroyBlock(blockPos, true, pProjectile);
		}
	}

	@Override
	public void tick(BlockState pBlockState, ServerLevel pServerLevel, BlockPos pBlockPos, RandomSource pRandomSource) {
		var entity = new LootVaseEntity(IcariaEntityTypes.LOOT_VASE.get(), pServerLevel, pBlockState);
		if (pServerLevel.getBlockState(pBlockPos.below()).canBeReplaced()) {
			entity.snapTo(pBlockPos, 0, 0);
			pServerLevel.addFreshEntity(entity);
			pServerLevel.removeBlock(pBlockPos, false);
		}
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext pBlockPlaceContext) {
		var blockPos = pBlockPlaceContext.getClickedPos();
		var fluid = pBlockPlaceContext.getLevel().getFluidState(blockPos).getType();
		var randomSource = IcariaCommonHelper.getRandomSource(blockPos);
		return this.defaultBlockState().setValue(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, fluid == IcariaFluids.MEDITERRANEAN_WATER.get()).setValue(IcariaBlockStateProperties.LOOT_VASE_VARIANT, randomSource.nextInt(10)).setValue(BlockStateProperties.WATERLOGGED, fluid == Fluids.WATER);
	}

	@Override
	public BlockState updateShape(BlockState pBlockState, LevelReader pLevelReader, ScheduledTickAccess pScheduledTickAccess, BlockPos pBlockPos, Direction pDirection, BlockPos pBlockPosFaced, BlockState pBlockStateFaced, RandomSource pRandomSource) {
		IcariaCommonHelper.scheduleTick(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED, pBlockPos, pBlockState, IcariaFluids.MEDITERRANEAN_WATER.get(), pLevelReader, pScheduledTickAccess);
		IcariaCommonHelper.scheduleTick(BlockStateProperties.WATERLOGGED, pBlockPos, pBlockState, Fluids.WATER, pLevelReader, pScheduledTickAccess);
		pScheduledTickAccess.scheduleTick(pBlockPos, this, 0);
		return super.updateShape(pBlockState, pLevelReader, pScheduledTickAccess, pBlockPos, pDirection, pBlockPosFaced, pBlockStateFaced, pRandomSource);
	}

	@Override
	public FluidState getFluidState(BlockState pBlockState) {
		return pBlockState.getValue(IcariaBlockStateProperties.MEDITERRANEAN_WATERLOGGED) ? IcariaFluids.MEDITERRANEAN_WATER.get().getSource(false) : pBlockState.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(pBlockState);
	}

	@Override
	public InteractionResult useWithoutItem(BlockState pBlockState, Level pLevel, BlockPos pBlockPos, Player pPlayer, BlockHitResult pBlockHitResult) {
		if (pLevel.isClientSide() || pPlayer.getData(IcariaAttachmentTypes.BARREL) || pPlayer.getData(IcariaAttachmentTypes.LOOT_VASE) || !pPlayer.getMainHandItem().isEmpty() || !pPlayer.getOffhandItem().isEmpty() || IcariaCommonHelper.hasWrongCarrySetup(pPlayer)) {
			return InteractionResult.FAIL;
		} else {
			pLevel.removeBlock(pBlockPos, false);
			pPlayer.sendOverlayMessage(Component.translatable("message" + "." + IcariaIds.ID + "." + "loot_vase"));
			pPlayer.setData(IcariaAttachmentTypes.LOOT_VASE, true);
			pPlayer.setData(IcariaAttachmentTypes.LOOT_VASE_BLOCK_STATE, pBlockState);
			PacketDistributor.sendToAllPlayers(new LootVasePayload(true, pPlayer.getId(), pBlockState));
			return InteractionResult.PASS;
		}
	}

	@Override
	public List<ItemStack> getDrops(BlockState pBlockState, LootParams.Builder pBuilder) {
		var lootParams = pBuilder.withParameter(LootContextParams.BLOCK_STATE, pBlockState).create(LootContextParamSets.BLOCK);
		var lootTable = pBlockState.is(IcariaBlocks.COMMON_LOOT_VASE.get()) ? IcariaLootTableIds.COMMON_LOOT_VASE : pBlockState.is(IcariaBlocks.UNCOMMON_LOOT_VASE.get()) ? IcariaLootTableIds.UNCOMMON_LOOT_VASE : IcariaLootTableIds.LOST_LOOT_VASE;
		return lootParams.getLevel().getServer().reloadableRegistries().getLootTable(lootTable).getRandomItems(lootParams);
	}

	@Override
	public VoxelShape getShape(BlockState pBlockState, BlockGetter pBlockGetter, BlockPos pBlockPos, CollisionContext pCollisionContext) {
		return switch (pBlockState.getValue(IcariaBlockStateProperties.LOOT_VASE_VARIANT)) {
			case 0 -> LootVaseVoxelShapes.V0;
			case 1 -> LootVaseVoxelShapes.V1;
			case 2 -> LootVaseVoxelShapes.V2;
			case 3 -> LootVaseVoxelShapes.V3;
			case 4 -> LootVaseVoxelShapes.V4;
			case 5 -> LootVaseVoxelShapes.V5;
			case 6 -> LootVaseVoxelShapes.V6;
			case 7 -> LootVaseVoxelShapes.V7;
			case 8 -> LootVaseVoxelShapes.V8;
			case 9 -> LootVaseVoxelShapes.V9;
			default -> Shapes.block();
		};
	}
}
