package com.kodyris.changed_frontiers.mixin;

import com.kodyris.changed_frontiers.forgecaps.PlayerVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(Player.class)
public class PlayerMixin {
	@Inject(method="tick", at=@At("HEAD"), remap=true)
	private void changed_frontiers$playerPreTick(CallbackInfo ci) {
		Player player = (Player)(Object)this;
		if(!( player instanceof ServerPlayer player1 )) {
			return;
		}

		var vars = PlayerVariables.of(player1);
		if( vars == null) { return; }
		if( vars.getCooldown_ticks() == -1 ) {
			return;
		}
		vars.setCooldown_ticks( vars.getCooldown_ticks() - 1);
		if( vars.getCooldown_ticks() == 0) {
			vars.setAmount_drank(0);
			vars.setCooldown_ticks(-1);
		}

	}
}