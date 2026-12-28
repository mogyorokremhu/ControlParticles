package com.controlparticles.mixin;

import com.controlparticles.ConfigManager;
import com.controlparticles.ParticleFilter;
import com.controlparticles.Visibility;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import org.spongepowered.asm.mixin.Mixin;

/**
 * The server sends landing dust as block particles in a particle packet. A plain fall has no spread, the mace slam
 * burst has a 0.3 spread, so the two can be told apart and treated separately.
 */
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
	@WrapMethod(method = "handleParticleEvent")
	private void controlparticles$landing(ClientboundLevelParticlesPacket packet, Operation<Void> original) {
		Visibility context = Visibility.SHOW;
		if (packet.particle().getType() == ParticleTypes.BLOCK) {
			context = packet.xDist() > 0.0F
				? ConfigManager.settings().maceSlam
				: ConfigManager.settings().fallParticles;
		}
		ParticleFilter.PACKET_CONTEXT.set(context);
		try {
			original.call(packet);
		} finally {
			ParticleFilter.PACKET_CONTEXT.set(Visibility.SHOW);
		}
	}
}
