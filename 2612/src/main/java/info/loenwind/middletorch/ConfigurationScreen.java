package info.loenwind.middletorch;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList.KeyEntry;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;

public class ConfigurationScreen extends OptionsSubScreen {

	@SuppressWarnings("resource")
	public ConfigurationScreen(final ModContainer container, final Screen parent) {
		super(parent, Minecraft.getInstance().options, Component.translatable(MiddleTorchMod.MODID + ".configuration.title"));
	}

	@Override
	protected void addOptions() {
		list.addSmall(Button.builder(Component.translatable("controls.keybinds"), button -> minecraft.setScreen(new InjectKeybindScreen(this, options))).build(), null);
	}

	private static class InjectKeybindScreen extends KeyBindsScreen {

		public InjectKeybindScreen(final Screen parent, final Options options) {
			super(parent, options);
		}

		@Override
		protected void addContents() {
			super.addContents();
			final List<KeyBindsList.Entry> torchKeyEntries = new ArrayList<>();
			for (final KeyBindsList.Entry entry : keyBindsList.children()) {
				if (entry instanceof KeyEntry keyEntry && keyEntry.key == KeyInputHandler.keyBinding) {
					torchKeyEntries.add(entry);
				}
			}
			keyBindsList.replaceEntries(torchKeyEntries);
		}

		@Override
		protected void addFooter() {
			resetButton = Button.builder(Component.translatable("controls.resetAll"), button -> {}).build();
			layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, button -> onClose()).width(200).build());
		}

	}

}
