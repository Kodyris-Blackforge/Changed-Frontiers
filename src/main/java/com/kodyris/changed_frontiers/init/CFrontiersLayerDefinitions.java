package com.kodyris.changed_frontiers.init;

import net.kjentytek303.additional_transfurs.client.renderer.model.PhoenixFoxModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CFrontiersLayerDefinitions {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(PhoenixFoxModel.LAYER_LOCATION, PhoenixFoxModel::createBodyLayer);
	}
}
