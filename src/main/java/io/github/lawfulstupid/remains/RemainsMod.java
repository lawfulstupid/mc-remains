package io.github.lawfulstupid.remains;

import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.Logger;

@Mod(modid = RemainsMod.MODID, name = RemainsMod.NAME, version = RemainsMod.VERSION)
@Mod.EventBusSubscriber(modid = RemainsMod.MODID)
public class RemainsMod
{

    public static final String MODID = "remains";
    public static final String NAME = "Remains";
    public static final String VERSION = "1.12.2-1.0.0";

    private static Logger logger;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        logger = event.getModLog();
    }

    @SubscribeEvent
    public static void onPlayerDrops(PlayerDropsEvent event) {
        logger.info("{} died", event.getEntityPlayer().getName());
        event.getDrops().forEach(EntityItem::setNoDespawn);
        logger.info("{} entity items set to no-despawn", event.getDrops().size());
    }

}
