package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.block.RootBeerBlock;
import com.kodyris.changed_frontiers.block.SyringeRackBlock;
import com.kodyris.changed_frontiers.item.RootBeerBlockItem;
import com.kodyris.changed_frontiers.item.SyringeRackBlockItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CFrontiersBlocks {
	public static final DeferredRegister<Block> CFRONTIERS_BLOCK_REGISTER = DeferredRegister.create(ForgeRegistries.BLOCKS, ChangedFrontiers.MODID);

	public static final RegistryObject<SyringeRackBlock> SYRINGE_RACK;
	public static final RegistryObject<Block> ROOT_BEER;

	static {
		SYRINGE_RACK = CFRONTIERS_BLOCK_REGISTER.register("syringe_rack", () -> new SyringeRackBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));
		CFrontiersItems.CFRONTIERS_ITEM_REGISTER.register("syringe_rack", () -> new SyringeRackBlockItem(SYRINGE_RACK.get(), new Item.Properties().stacksTo(64)));
		ROOT_BEER = CFRONTIERS_BLOCK_REGISTER.register("root_beer", () -> new RootBeerBlock(BlockBehaviour.Properties.of().sound(SoundType.COPPER).strength(0.5F).dynamicShape()));
		CFrontiersItems.CFRONTIERS_ITEM_REGISTER.register("root_beer",
			() -> new RootBeerBlockItem(
				new Item.Properties()
					.stacksTo(64)
					.food(
						new FoodProperties.Builder()
							.nutrition(3)
							.saturationMod(0.75f)
							.build()
					)
			)
		);
	}
}
