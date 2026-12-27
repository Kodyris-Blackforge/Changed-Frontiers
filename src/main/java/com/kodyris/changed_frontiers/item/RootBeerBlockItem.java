package com.kodyris.changed_frontiers.item;

import com.kodyris.changed_frontiers.forgecaps.PlayerVariables;
import com.kodyris.changed_frontiers.init.CFrontiersBlocks;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;


public class RootBeerBlockItem extends BlockItem {


	public RootBeerBlockItem(Properties pProperties) {
		super(CFrontiersBlocks.ROOT_BEER.get(), pProperties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack pStack, Level pLevel, LivingEntity pLivingEntity) {
		if(!( pLivingEntity instanceof ServerPlayer player)) {
			return pStack;
		}
		var vars = PlayerVariables.ofOrDefault(player);

		if( vars.getAmount_drank() < 3) {
			player.addEffect(
				new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20*30, 1 ),
				player
			);
		}

		vars.setCooldown_ticks(vars.getCooldown_ticks() + 20 * (60 * 2 + 30)); //2 mins 30s, maybe turn into a cfg? ~KJEntytek303
		vars.setAmount_drank(vars.getAmount_drank()+1);

		return super.finishUsingItem(pStack, pLevel, pLivingEntity);
	}
}
