package dev.flwn.karmotrinedreams.common.item;

import com.github.ysbbbbbb.kaleidoscopetavern.item.DrinkBlockItem;
import dev.flwn.karmotrinedreams.common.blockentity.KarmotrineDreamsBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class KarmotrineDreamsBlockItem extends DrinkBlockItem {
	public KarmotrineDreamsBlockItem(Block block) {
		super(block);
	}

	@Override
	protected boolean updateCustomBlockEntityTag(@NotNull BlockPos pos, Level level, @Nullable Player player, @NotNull ItemStack stack, @NotNull BlockState state) {
		BlockEntity be = level.getBlockEntity(pos);
		if (be instanceof KarmotrineDreamsBlockEntity bloodDrink) {
			if (bloodDrink.addItem(stack)) {
				bloodDrink.refresh();
			}
			// 调用 BlockItem 的 updateCustomBlockEntityTag（跳过 DrinkBlockItem 中对 DrinkBlockEntity 的重复检查）
			return super.updateCustomBlockEntityTag(pos, level, player, stack, state);
		}
		// 非血酒方块，回退到父类处理
		return super.updateCustomBlockEntityTag(pos, level, player, stack, state);
	}
}
