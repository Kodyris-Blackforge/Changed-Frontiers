package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.client.renderer.PhoenixFoxRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static net.ltxprogrammer.changed.init.ChangedEntityRenderers.registerHumanoid;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CFrontiersRenderers {

	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		registerHumanoid(event, CFrontiersEntityTypes.PHOENIX_FOX.get(), PhoenixFoxRenderer::new);
	}

}
