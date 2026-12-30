package dev.flwn.karmotrinedreams.common.tabs;

import dev.flwn.karmotrinedreams.KarmotrineDreamsMod;
import dev.flwn.karmotrinedreams.common.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

//? forge {
/*import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.eventbus.api.IEventBus;
*///?}

//? neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
//?}

@EventBusSubscriber(modid = KarmotrineDreamsMod.MOD_ID, value = Dist.CLIENT)
public class ModTabs {
	public static final ResourceKey<CreativeModeTab> TAVERN_MAIN_TAB_KEY = ResourceKey.create(
			Registries.CREATIVE_MODE_TAB,
			KarmotrineDreamsMod.id("kaleidoscope_tavern", "tavern_main")
	);

	@SubscribeEvent
	public static void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey().equals(TAVERN_MAIN_TAB_KEY)) {
			for (var item : ModItems.ITEMS.getEntries()) {
				event.accept(item.get());
			}
		}
	}
}
