package com.kodyris.changed_frontiers.block;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.block_entity.SyringeRackBentity;
import com.kodyris.changed_frontiers.init.CFrontiersBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

import java.util.List;


public class SyringeRackBlock extends BaseEntityBlock {

	public SyringeRackBlock(Properties pProperties) {
		super(pProperties);
		this.registerDefaultState( this.getStateDefinition().any()
			.setValue(FACING, Direction.NORTH)
			.setValue(HALF, DoubleBlockHalf.LOWER)
		);
	}

	/*
	public static final VoxelShape SHAPE_SOUTH = Shapes.or(
		Shapes.or(
			Shapes.box(0,0,0,1.0,1,1 - 1.0/16),
			Shapes.box(0,0,1 - 1.0/16, 1.0/16, 1, 1)),
		Shapes.box(1 - 1.0/16, 0, 1 - 1.0/16, 1, 1, 1)
	);


	@Override
	public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
		return SHAPE_SOUTH;
	}
	 */

	public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
		return new SyringeRackBentity(pPos, pState);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER).setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
		pBuilder.add(HALF, FACING);
	}

	@Override
	public RenderShape getRenderShape(BlockState pState) {
		return RenderShape.MODEL;
	}

	@Override
	public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
		if(pLevel.isClientSide) {
			return InteractionResult.sidedSuccess(true);
		}

		if( isLocked() ) {
			return InteractionResult.FAIL;
		}

		if( pLevel.getBlockEntity(pPos) instanceof SyringeRackBentity bentity ) {
			NetworkHooks.openScreen((ServerPlayer) pPlayer, bentity, pPos);
			return InteractionResult.sidedSuccess(false);
		}

		ChangedFrontiers.LOGGER.error("Assertion failed: Missing container provider in SyringeRackBlock");
		for( var str : Thread.currentThread().getStackTrace()) {
			ChangedFrontiers.LOGGER.error(str.toString());
		}
		return InteractionResult.FAIL;
	}

	@Override
	public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
		return pState.getValue(HALF) != DoubleBlockHalf.UPPER || pLevel.getBlockState(pPos.below()).is(CFrontiersBlocks.SYRINGE_RACK.get());
	}

	@Override
	public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
		if( pState.getValue(HALF) == DoubleBlockHalf.UPPER) {
			pLevel.destroyBlock(pPos.below(), true);
		} else {
			if( pLevel.getBlockEntity(pPos) instanceof SyringeRackBentity bentity) {
				Containers.dropContents(pLevel, pPos, bentity);
			}
		}

		super.onRemove(pState, pLevel, pPos, pNewState, pMovedByPiston);

	}

	@Override
	public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
		if( state.getValue(HALF) == DoubleBlockHalf.UPPER && player.isCreative()) {
			level.removeBlock(pos.below(), false);
		}
		return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
	}

	@Override
	public void neighborChanged(BlockState pState, Level pLevel, BlockPos pPos, Block pNeighborBlock, BlockPos pNeighborPos, boolean pMovedByPiston) {
		super.neighborChanged(pState, pLevel, pPos, pNeighborBlock, pNeighborPos, pMovedByPiston);
		if( !canSurvive(pState, pLevel, pPos)) {
			pLevel.destroyBlock(pPos, pMovedByPiston);
		}
	}

	@Override
	public List<ItemStack> getDrops(BlockState pState, LootParams.Builder pParams) {
		if( pState.getValue(HALF) == DoubleBlockHalf.UPPER) {
			return List.of();
		}
		return super.getDrops(pState, pParams);
	}
	public boolean isLocked() {
		return false;
	}
}
