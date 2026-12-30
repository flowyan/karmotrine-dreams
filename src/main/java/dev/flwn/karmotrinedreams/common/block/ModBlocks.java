package dev.flwn.karmotrinedreams.common.block;

import dev.flwn.karmotrinedreams.KarmotrineDreamsMod;
import dev.flwn.karmotrinedreams.common.blockentity.KarmotrineDreamsBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
//? if <1.21.10
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

//? forge {
/*import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
*///?}

//? neoforge {
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;
//?}

public class ModBlocks {
	//? if >1.20.1 {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(KarmotrineDreamsMod.MOD_ID);
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, KarmotrineDreamsMod.MOD_ID);
	//?} else {
	/*public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, KarmotrineDreamsMod.MOD_ID);
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, KarmotrineDreamsMod.MOD_ID);
	*///?}

	// Voxel Shapes
	private static final VoxelShape[] WINE_SHAPES = new VoxelShape[]{
			Block.box(6, 0, 6, 10, 16, 10),
			Block.box(2, 0, 6, 14, 16, 10),
			Shapes.or(
					Block.box(2, 0, 10, 14, 16, 14),
					Block.box(6, 0, 2, 10, 16, 14)
			),
			Block.box(2, 0, 2, 14, 16, 14)
	};

	public static final DeferredBlock<Block> BLEEDING_JANE = BLOCKS.register("bleeding_jane",
			() -> new KarmotrineDreamsBlock(4, WINE_SHAPES));

	public static final Supplier<BlockEntityType<KarmotrineDreamsBlockEntity>> DRINK_BE = BLOCK_ENTITIES.register(
			"drink", () -> BlockEntityType.Builder
					.of(KarmotrineDreamsBlockEntity::new,
							BLEEDING_JANE.get()
					).build(null));

	public static void register(IEventBus bus) {
		BLOCKS.register(bus);
		BLOCK_ENTITIES.register(bus);
	}
}
