package com.kodyris.changed_frontiers;

import com.kodyris.changed_frontiers.client.screen.SyringeRackScreen;
import com.kodyris.changed_frontiers.init.CFrontiersBlockEntities;
import com.kodyris.changed_frontiers.init.CFrontiersBlocks;
import com.kodyris.changed_frontiers.init.CFrontiersCTTabs;
import com.kodyris.changed_frontiers.init.CFrontiersEntityTypes;
import com.kodyris.changed_frontiers.init.CFrontiersItems;
import com.kodyris.changed_frontiers.init.CFrontiersMenus;
import com.kodyris.changed_frontiers.init.CFrontiersTransfurs;
import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(ChangedFrontiers.MODID)
public class ChangedFrontiers
{
    public static final String MODID = "changed_frontiers";
    public static final Logger LOGGER = LogUtils.getLogger();


    public ChangedFrontiers(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);
        CFrontiersItems.CFRONTIERS_ITEM_REGISTER.register(modEventBus);
        CFrontiersBlocks.CFRONTIERS_BLOCK_REGISTER.register(modEventBus);
        CFrontiersEntityTypes.CFRONTIERS_ENTITY_REGISTER.register(modEventBus);
        CFrontiersBlockEntities.CFRONTIERS_BLOCK_ENTITY_REGISTER.register(modEventBus);
        CFrontiersCTTabs.CFRONTIERS_CT_TAB_REGISTER.register(modEventBus);
        CFrontiersMenus.CFRONTIERS_MENUS_REGISTER.register(modEventBus);
        CFrontiersTransfurs.CFRONTIERS_TF_REGISTER.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
    
    private void commonSetup(final FMLCommonSetupEvent event) { }
    
    
    public static ResourceLocation modResource(String path) {
        return ResourceLocation.tryBuild( MODID, path );
    }
    
    public static String modResourceStr(String path) {
        return MODID + ":" + path;
    }

    @Mod.EventBusSubscriber( modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            MenuScreens.register(CFrontiersMenus.SYRINGE_RACK_MENU.get(), SyringeRackScreen::new);
        }
    }
}
