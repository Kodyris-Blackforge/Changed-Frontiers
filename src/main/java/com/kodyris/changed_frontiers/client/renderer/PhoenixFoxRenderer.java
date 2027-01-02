package com.kodyris.changed_frontiers.client.renderer;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.entity.PhoenixFox;
import net.kjentytek303.additional_transfurs.client.renderer.model.PhoenixFoxModel;
import net.ltxprogrammer.changed.client.renderer.AdvancedHumanoidRenderer;
import net.ltxprogrammer.changed.client.renderer.layers.CustomEyesLayer;
import net.ltxprogrammer.changed.client.renderer.layers.EmissiveBodyLayer;
import net.ltxprogrammer.changed.client.renderer.layers.GasMaskLayer;
import net.ltxprogrammer.changed.client.renderer.layers.TransfurCapeLayer;
import net.ltxprogrammer.changed.client.renderer.model.armor.ArmorLatexMaleDragonModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;


public class PhoenixFoxRenderer extends AdvancedHumanoidRenderer<PhoenixFox, PhoenixFoxModel> {
	public static final ResourceLocation DEFAULT_SKIN_LOCATION = ChangedFrontiers.modResource("textures/entity/phoenix_fox.png");

	public PhoenixFoxRenderer(EntityRendererProvider.Context context) {
		super(context, new PhoenixFoxModel(context.bakeLayer(PhoenixFoxModel.LAYER_LOCATION)), ArmorLatexMaleDragonModel.MODEL_SET, 0.5f);
		this.addLayer(new EmissiveBodyLayer<>(this, ChangedFrontiers.modResource("textures/entity/phoenix_fox_emissive.png")));
		this.addLayer(TransfurCapeLayer.normalCape(this, context.getModelSet()));
		this.addLayer(GasMaskLayer.forSnouted(this, context.getModelSet()));
		this.addLayer(CustomEyesLayer.builder(this, context.getModelSet()).build());
	}

	@Override
	public ResourceLocation getTextureLocation(PhoenixFox phoenixFox) {
		return DEFAULT_SKIN_LOCATION;
	}
}
