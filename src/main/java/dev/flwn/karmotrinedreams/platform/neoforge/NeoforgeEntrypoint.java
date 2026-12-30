package dev.flwn.karmotrinedreams.platform.neoforge;

//? neoforge {

import dev.flwn.karmotrinedreams.KarmotrineDreamsMod;
import dev.flwn.karmotrinedreams.common.Config;
import dev.flwn.karmotrinedreams.common.block.ModBlocks;
import dev.flwn.karmotrinedreams.common.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(KarmotrineDreamsMod.MOD_ID)
public class NeoforgeEntrypoint {

	public NeoforgeEntrypoint(IEventBus modEventBus, ModContainer modContainer) {
		ModBlocks.register(modEventBus);
		ModItems.register(modEventBus);

		//? if <26.3 {
		modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
		 //? else {
		/*modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC);
		*///? }

		KarmotrineDreamsMod.onInitialize();
	}
}
//?}
