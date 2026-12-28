package com.controlparticles.screen;

import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MaceScreen extends BaseScreen {
	public MaceScreen(Screen last, Options options) {
		super(last, options, "Mace");
	}

	@Override
	protected void addOptions() {
		list.addHeader(Component.literal("Slam"));
		list.addBig(visibility("Slam particles", "The dust ring and the landing burst of a mace smash attack.",
			settings().maceSlam, v -> settings().maceSlam = v));
		list.addBig(visibility("Fall landing particles", "Plain fall dust (also affects non-mace falls).",
			settings().fallParticles, v -> settings().fallParticles = v));
		list.addHeader(Component.literal("Wind burst"));
		list.addBig(visibility("Wind burst gusts", "The gust blast from the Wind Burst enchantment. Wind charges and breezes use the same particles.",
			settings().maceWindBurst, v -> settings().maceWindBurst = v));
	}
}
