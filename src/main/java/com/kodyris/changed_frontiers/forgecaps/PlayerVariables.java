package com.kodyris.changed_frontiers.forgecaps;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;



public class PlayerVariables {

	public static final Capability<PlayerVariables.Vars> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(new CapabilityToken<>() {});

	public static @Nullable PlayerVariables.Vars of(@NotNull Player entity ) {
		return entity.getCapability(PLAYER_VARIABLES_CAPABILITY).resolve().orElse(null);
	}

	public static @NotNull PlayerVariables.Vars ofOrDefault(@NotNull Player entity ) {
		return entity.getCapability(PLAYER_VARIABLES_CAPABILITY).resolve().orElseGet(PlayerVariables.Vars::new);
	}

	@Mod.EventBusSubscriber
	public static class CapProvider implements ICapabilitySerializable<CompoundTag> {

		@SubscribeEvent
		public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
			if( event.getObject() instanceof Player) {
				event.addCapability(ChangedFrontiers.modResource("player_variables"), new PlayerVariables.CapProvider());
			}
		}

		final PlayerVariables.Vars PLAYER_VARIABLES = new PlayerVariables.Vars();
		final LazyOptional<PlayerVariables.Vars> INSTANCE = LazyOptional.of(() -> PLAYER_VARIABLES);

		@Override
		public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
			return cap == PLAYER_VARIABLES_CAPABILITY ? INSTANCE.cast() : LazyOptional.empty();
		}
		@Override
		public CompoundTag serializeNBT() {
			return PLAYER_VARIABLES.serializeNBT();
		}
		@Override
		public void deserializeNBT(CompoundTag nbt) {
			PLAYER_VARIABLES.deserializeNBT(nbt);
		}

	}

	public static class Vars {
		private int cooldown_ticks = 0;
		private int amount_drank = 0;

		public int getCooldown_ticks() {
			return cooldown_ticks;
		}
		public void setCooldown_ticks(int cooldown_ticks) {
			this.cooldown_ticks = cooldown_ticks;
		}
		public int getAmount_drank() {
			return amount_drank;
		}
		public void setAmount_drank(int amount_drank) {
			this.amount_drank = amount_drank;
		}

		public CompoundTag serializeNBT() {
			CompoundTag tag = new CompoundTag();
			tag.putInt("cooldown_ticks", cooldown_ticks);
			tag.putInt("amount_drank", amount_drank);
			return tag;
		}

		public void deserializeNBT(CompoundTag nbt) {
			cooldown_ticks = nbt.contains("cooldown_ticks") ? nbt.getInt("cooldown_ticks") : 0;
			amount_drank = nbt.contains("amount_drank") ? nbt.getInt("amount_drank") : 0;
		}
	}
}
