package info.loenwind.middletorch;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

public class KeyInputHandler {

	public static final TagKey<Item> TORCH = ItemTags.create(Identifier.fromNamespaceAndPath("c", "torches"));
	public static final TagKey<Item> TORCH_PLACER = ItemTags.create(Identifier.fromNamespaceAndPath("c", "torchplacers"));

	public static KeyMapping keyBinding;
	private static int middleClickDelay = 0;

	static void registerBindings(final RegisterKeyMappingsEvent event) {
		keyBinding = new KeyMapping("key.placetorch", KeyConflictContext.IN_GAME, InputConstants.UNKNOWN, KeyMapping.Category.GAMEPLAY);
		event.register(keyBinding);
	}

	static void onKeyInput(final ClientTickEvent.Post event) {
		if (middleClickDelay > 0) {
			middleClickDelay--;
		}
		final Minecraft mc = Minecraft.getInstance();
		final LocalPlayer player = mc.player;
		if (player != null && mc.level != null && keyBinding.isDown() && middleClickDelay == 0 && !player.isUsingItem()) {
			middleClickDelay = 4;
			final Inventory inventory = player.getInventory();
			final int currentItem = inventory.getSelectedSlot();
			for (int slot = 0; slot < Inventory.getSelectionSize(); slot++) {
				final ItemStack stack = inventory.getNonEquipmentItems().get(slot);
				final Item item = stack.getItem();
				if (Block.byItem(item) instanceof BaseTorchBlock || stack.is(TORCH) || stack.is(TORCH_PLACER)) {
					inventory.setSelectedSlot(slot);
					mc.startUseItem();
					inventory.setSelectedSlot(currentItem);
					return;
				}
			}
		}
	}

}
