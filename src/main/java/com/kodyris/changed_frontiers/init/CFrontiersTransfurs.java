package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.entity.PhoenixFox;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.ltxprogrammer.changed.init.ChangedRegistry;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;


public class CFrontiersTransfurs {
	public static final DeferredRegister<TransfurVariant<?>> CFRONTIERS_TF_REGISTER = ChangedRegistry.TRANSFUR_VARIANT.createDeferred(ChangedFrontiers.MODID);

	public static final RegistryObject<TransfurVariant<?>> PHOENIX_FOX_TF = CFRONTIERS_TF_REGISTER.register("phoenix_fox", PhoenixFox.ATInit::getTFInitBuilder);
}
