package com.kodyris.changed_frontiers.util;

import com.kodyris.changed_frontiers.forgecaps.PlayerVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;


public class PlayerMixinUtil {
	public static void handlePreTick(Player player) {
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
