package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.entity.PhoenixFox;
import com.mojang.datafixers.util.Pair;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CFrontiersEntityTypes {
	public static final DeferredRegister<EntityType<?>> CFRONTIERS_ENTITY_REGISTER = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ChangedFrontiers.MODID);
	public static final List<Pair<Supplier<EntityType<? extends ChangedEntity>>, Supplier<AttributeSupplier.Builder>>> ENTITY_ATTRIBUTES = new ArrayList<>();
	public static final HashMap<String, Pair<Integer, Integer>> ENTITY_COLORS = new HashMap<>();

	public static final RegistryObject<EntityType<PhoenixFox>> PHOENIX_FOX = PhoenixFox.ATInit.getEntityInitRObject();
	@SubscribeEvent
	public static void registerSpawns(SpawnPlacementRegisterEvent event) {
		PhoenixFox.ATInit.registerSpawns(event);

	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		ENTITY_ATTRIBUTES.forEach((pair) -> event.put(pair.getFirst().get(), pair.getSecond().get().build()));
	}

	public static <T extends ChangedEntity> RegistryObject<EntityType<T>> getEntityInitRObject(String name, int eggBack, int eggHighlight, EntityType.Builder<T> builder, Supplier<AttributeSupplier.Builder> attributes) {
		ENTITY_COLORS.put(name, new Pair<>(eggBack, eggHighlight));
		String regName = ChangedFrontiers.modResource(name).toString();
		RegistryObject<EntityType<T>> entityType = CFrontiersEntityTypes.CFRONTIERS_ENTITY_REGISTER.register(name, () -> builder.build(regName));
		ENTITY_ATTRIBUTES.add(new Pair<>(entityType::get, attributes));
		CFrontiersItems.CFRONTIERS_ITEM_REGISTER.register(name + "_spawn_egg", () -> new ForgeSpawnEggItem(entityType, eggBack, eggHighlight, new Item.Properties()));
		return entityType;
	}
}
