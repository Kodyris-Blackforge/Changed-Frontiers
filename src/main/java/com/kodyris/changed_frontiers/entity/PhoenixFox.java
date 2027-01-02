package com.kodyris.changed_frontiers.entity;

import com.kodyris.changed_frontiers.init.CFrontiersEntityTypes;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.ltxprogrammer.changed.entity.TransfurCause;
import net.ltxprogrammer.changed.entity.TransfurMode;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.ltxprogrammer.changed.util.Color3;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.registries.RegistryObject;

import static com.kodyris.changed_frontiers.init.CFrontiersEntityTypes.PHOENIX_FOX;


public class PhoenixFox extends ChangedEntity {

	public PhoenixFox(EntityType<? extends ChangedEntity> type, Level level) {
		super(type, level);
	}

	@Override
	public TransfurMode getTransfurMode() {
		return TransfurMode.NONE;
	}

	@Override
	public Color3 getTransfurColor(TransfurCause cause) {
		return Color3.fromInt(0x660f0f);
	}

	public static class ATInit {
		public static RegistryObject<EntityType<PhoenixFox>> getEntityInitRObject() {
			return CFrontiersEntityTypes.getEntityInitRObject(
				"phoenix_fox",
				0xec5e1e,
				0x660f0f,
				EntityType.Builder
					.of(PhoenixFox::new, MobCategory.CREATURE)
					.clientTrackingRange(16)
					.sized(0.7f, 1.93f),
				ChangedEntity::createLatexAttributes
			);
		}

		public static TransfurVariant<?> getTFInitBuilder() {
			var builder = TransfurVariant.Builder.of(PHOENIX_FOX);
			return builder.build();
		}

		public static void registerSpawns(SpawnPlacementRegisterEvent event) {
			event.register(PHOENIX_FOX.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhoenixFox::checkEntitySpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
		}
	}
}
