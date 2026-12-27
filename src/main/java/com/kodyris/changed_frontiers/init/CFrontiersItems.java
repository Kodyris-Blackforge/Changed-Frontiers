package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.item.RootBeerItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class CFrontiersItems {
	public static final DeferredRegister<Item> CFRONTIERS_ITEM_REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, ChangedFrontiers.MODID);

	public static final RegistryObject<RootBeerItem> ROOT_BEER = CFRONTIERS_ITEM_REGISTER.register(
		"root_beer",
		() -> new RootBeerItem(
			new Item.Properties()
			.stacksTo(64)
			.food(
				new FoodProperties.Builder()
				.nutrition(3)
				.saturationMod(0.5f)
				.build()
			)
		)
	);
}