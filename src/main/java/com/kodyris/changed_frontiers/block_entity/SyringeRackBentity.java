package com.kodyris.changed_frontiers.block_entity;

import com.kodyris.changed_frontiers.client.menu.SyringeRackMenu;
import com.kodyris.changed_frontiers.init.CFrontiersBlockEntities;
import com.kodyris.changed_frontiers.tag.CFrontiersItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import static com.kodyris.changed_frontiers.block.SyringeRackBlock.HALF;


public class SyringeRackBentity extends BaseContainerBlockEntity {

	public static final int AMOUNT_OF_SLOTS = 48;
	/** {@code @Author} KJEntytek303
	 * Do not touch item_handler directly, only via getCapability, because it's a multiblock item handler.
	 */
	private final ItemStackHandler item_handler = new ItemStackHandler(AMOUNT_OF_SLOTS) {
		@Override
		protected void onContentsChanged( int slot ) {
			setChanged();
			if( level != null && !level.isClientSide ) {
				level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
			}
		}
		@Override
		public boolean isItemValid(int slot, ItemStack stack) {
			return slot >= 0 && slot < AMOUNT_OF_SLOTS && stack.is(CFrontiersItemTags.SYRINGE_RACK_COMPATIBLE);
		}
	};
	private LazyOptional<IItemHandler> l_item_handler = LazyOptional.empty();


	public SyringeRackBentity(BlockPos pPos, BlockState pBlockState) {
		super(CFrontiersBlockEntities.SYRINGE_RACK_BENTITY.get(), pPos, pBlockState);
	}
	@Override
	protected Component getDefaultName() {
		return Component.translatable("block.changed_frontiers.syringe_rack");
	}
	@Override
	public AbstractContainerMenu createMenu(int pContainerId, Inventory pInventory) {
		return new SyringeRackMenu(pContainerId, pInventory, this);
	}

	@Override
	public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
		if( getBlockState().getValue(HALF) == DoubleBlockHalf.UPPER && level.getBlockEntity(getBlockPos().below()) instanceof SyringeRackBentity syringe_rack) {
			return syringe_rack.getCapability(cap, side);
		}

		if( cap == ForgeCapabilities.ITEM_HANDLER) {
			return l_item_handler.cast();
		}
		return LazyOptional.empty();
	}

	@Override
	public int getContainerSize() {
		return AMOUNT_OF_SLOTS;
	}
	@Override
	public boolean isEmpty() {
		//Ignore warnings, Intellij is wrong here
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler == null) {
			return true;
		}

		for( int i=0; i<handler.getSlots(); i++) {
			if( !handler.getStackInSlot(i).equals(ItemStack.EMPTY)) {
				return false;
			}
		}

		return true;
	}

	@Override
	public ItemStack getItem(int pSlot) {
		//Ignore warnings, Intellij is wrong here
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler == null) {
			return ItemStack.EMPTY;
		}

		return handler.getStackInSlot(pSlot);
	}

	@Override
	public ItemStack removeItem(int pSlot, int pAmount) {
		//Ignore warnings, Intellij is wrong here
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler == null) {
			return ItemStack.EMPTY;
		}
		return handler.extractItem(pSlot, pAmount, false);
	}

	@Override
	public ItemStack removeItemNoUpdate(int pSlot) {
		//Ignore warnings, Intellij is wrong here
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler == null) {
			return ItemStack.EMPTY;
		}
		return handler.getStackInSlot(pSlot).copyAndClear();
	}

	@Override
	public void setItem(int pSlot, ItemStack pStack) {
		//Ignore warnings, Intellij is wrong here
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler != null) {
			handler.getStackInSlot(pSlot).setCount(0);
			handler.insertItem(pSlot, pStack, false);
		}
	}

	@Override
	public boolean stillValid(Player pPlayer) {
		return Container.stillValidBlockEntity(this, pPlayer);
	}
	@Override
	public void clearContent() {
		//Ignore warnings, Intellij is wrong here
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler == null) {
			return;
		}
		for( int i=0; i<AMOUNT_OF_SLOTS; i++) {
			handler.getStackInSlot(i).setCount(0);
		}
	}

	@Override
	public void saveAdditional( CompoundTag nbt) {
		if( getBlockState().getValue(HALF) == DoubleBlockHalf.LOWER) {
			// item_handler must be touched directly ~KJEntytek303
			nbt.put("inventory", item_handler.serializeNBT());
		}
	}

	@Override
	public void onLoad() {
		super.onLoad();
		if( getBlockState().getValue(HALF) == DoubleBlockHalf.LOWER) {
			// item_handler must be touched directly ~KJEntytek303
			l_item_handler = LazyOptional.of(() -> item_handler);
		}
	}

	@Override
	public void load(CompoundTag pTag) {
		super.load(pTag);
		if( getBlockState().getValue(HALF) == DoubleBlockHalf.LOWER) {
			// item_handler must be touched directly ~KJEntytek303
			item_handler.deserializeNBT(pTag.getCompound("inventory"));
		}
	}

	@Override
	public void invalidateCaps() {
		super.invalidateCaps();
		l_item_handler.invalidate();
	}

	@Override
	public boolean canPlaceItem(int pIndex, ItemStack pStack) {
		var handler = getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
		if( handler == null) {
			return false;
		}
		return handler.isItemValid(pIndex, pStack);
	}
}
