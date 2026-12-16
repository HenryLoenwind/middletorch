package info.loenwind.middletorch;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = MiddleTorchMod.MODID, dist = Dist.CLIENT)
public class MiddleTorchMod {
	public static final String MODID = "middletorch";

	public MiddleTorchMod(final IEventBus modBus, final ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
		modBus.addListener(RegisterKeyMappingsEvent.class, KeyInputHandler::registerBindings);
		NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, KeyInputHandler::onKeyInput);
	}

}
