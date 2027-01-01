package com.kodyris.changed_frontiers.block;

import com.kodyris.changed_frontiers.init.CFrontiersBlocks;
import com.kodyris.changed_frontiers.init.CFrontiersItems;
import com.kodyris.changed_frontiers.item.RootBeerBlockItem;
import net.ltxprogrammer.changed.init.ChangedSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;


public class RootBeerBlock extends Block {

	public static final IntegerProperty CANS = IntegerProperty.create("cans", 1, 4);
	public static final VoxelShape ONE_AABB = Block.box(6.0, 0.0, 6.0, 10.0, 7.0, 10.0);
	public static final VoxelShape TWO_AABB = Block.box(3.0, 0.0, 3.0, 13.0, 7.0, 13.0);
	public static final VoxelShape THREE_AABB = Block.box(3.0, 0.0, 3.0, 13.0, 7.0, 13.0);
	public static final VoxelShape FOUR_AABB = Block.box(3.0, 0.0, 3.0, 13.0, 14.0, 13.0);
	public static final IntegerProperty AMOUNT_STACKED = IntegerProperty.create("amount_stacked", 1, 4);
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

	public RootBeerBlock(Properties pProperties) {
		super(pProperties);
		this.registerDefaultState(this.getStateDefinition().any().setValue(AMOUNT_STACKED, 1));
	}


	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
		pBuilder.add(AMOUNT_STACKED, WATERLOGGED);
	}

	@Override
	public @Nullable BlockState getStateForPlacement(BlockPlaceContext pContext) {
		return this.defaultBlockState().setValue(AMOUNT_STACKED, 1);
	}

	@Override
	public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
		return canSupportRigidBlock(pLevel, pPos.below());
	}

	@Override
	public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
		return switch(pState.getValue(AMOUNT_STACKED)) {
			case 1 -> ONE_AABB;
			case 2 -> TWO_AABB;
			case 3 -> THREE_AABB;
			case 4 -> FOUR_AABB;
			default -> ONE_AABB;
		};
	}

	@Override
	public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
		if( pLevel.isClientSide) {
			return InteractionResult.sidedSuccess(true);
		}
		Item item_instance = CFrontiersItems.CFRONTIERS_ITEM_REGISTER.getEntries().parallelStream().filter((obj) -> obj.get() instanceof RootBeerBlockItem).findFirst().get().get();
		ItemStack used_stack = pPlayer.getItemInHand(pHand);
		if(pState.getValue(AMOUNT_STACKED) < 4 && used_stack.is(item_instance) ) {

			pLevel.setBlockAndUpdate(
				pPos,
				CFrontiersBlocks.ROOT_BEER.get().defaultBlockState().setValue(AMOUNT_STACKED, pState.getValue(AMOUNT_STACKED) + 1)
			);
			if( !pPlayer.isCreative()) {
				used_stack.shrink(1);
			}
			return InteractionResult.sidedSuccess(false);
		}

		if( used_stack.isEmpty()) {
			if( pState.getValue(AMOUNT_STACKED) == 1) {
				pLevel.setBlockAndUpdate(pPos, Blocks.AIR.defaultBlockState());
			} else {
				pLevel.setBlockAndUpdate(
					pPos,
					CFrontiersBlocks.ROOT_BEER.get().defaultBlockState().setValue(AMOUNT_STACKED, pState.getValue(AMOUNT_STACKED) - 1)
				);
			}
			if( !pPlayer.isCreative()) {
				pPlayer.addItem(new ItemStack(item_instance, 1));
			}
			return InteractionResult.sidedSuccess(false);
		}
		return InteractionResult.PASS;
	}
}
