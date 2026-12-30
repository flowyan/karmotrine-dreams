package dev.flwn.karmotrinedreams.common.item;

import dev.flwn.karmotrinedreams.KarmotrineDreamsMod;
import dev.flwn.karmotrinedreams.common.block.ModBlocks;
import net.minecraft.world.item.Item;

//? forge {
/*import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;
*///?}

//? neoforge {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
//?}

import java.util.function.Supplier;

public class ModItems {
	//? if >1.20.1 {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KarmotrineDreamsMod.MOD_ID);
	//?} else {
	/*public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MaxwellMod.MOD_ID);
	*///?}

	public static final DeferredItem<Item> BLEEDING_JANE = ITEMS.register("bleeding_jane",
			() -> new KarmotrineDreamsBlockItem(ModBlocks.BLEEDING_JANE.get()));

	public static void register(IEventBus bus) {
		ITEMS.register(bus);
	}
}
