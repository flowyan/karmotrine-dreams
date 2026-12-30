package dev.flwn.karmotrinedreams.platform.neoforge;

//? neoforge {

import dev.flwn.karmotrinedreams.KarmotrineDreamsMod;
import net.neoforged.fml.common.Mod;

@Mod(KarmotrineDreamsMod.MOD_ID)
public class NeoforgeEntrypoint {

	public NeoforgeEntrypoint() {
		KarmotrineDreamsMod.onInitialize();
	}
}
//?}
