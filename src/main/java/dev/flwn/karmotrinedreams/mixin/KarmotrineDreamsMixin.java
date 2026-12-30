package dev.flwn.karmotrinedreams.mixin;

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MinecraftServer.class)
@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
public class KarmotrineDreamsMixin {

//	@Inject(method = "loadLevel", at = @At("RETURN"))
//	private void afterLoadLevel(CallbackInfo ci) {
//		KarmotrineDreamsMod.LOGGER.info("Level Loaded!");
//	}

}
