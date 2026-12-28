package com.controlparticles;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;

/** Decides what happens to each particle the client is asked to create. */
public final class ParticleFilter {
	/** True while the game is spawning a sprint/walk particle on this thread. */
	public static final ThreadLocal<Boolean> WALKING = ThreadLocal.withInitial(() -> Boolean.FALSE);

	/** Extra restriction applied to every particle created while a server particle packet is being handled (fall / slam dust). */
	public static final ThreadLocal<Visibility> PACKET_CONTEXT = ThreadLocal.withInitial(() -> Visibility.SHOW);

	public static Visibility visibilityOf(ParticleOptions options) {
		Settings s = ConfigManager.settings();
		String type = Catalog.typeId(options);
		Visibility v = Settings.get(s.particles, type);
		for (String category : Catalog.categoriesOfType(type)) {
			v = v.or(s.categories.get(category));
		}
		if (!s.effects.isEmpty() || !s.effectGroups.isEmpty()) {
			String effect = Catalog.effectOf(options);
			if (effect != null) {
				v = v.or(s.effects.get(effect));
				for (String group : Catalog.groupsOfEffect(effect)) {
					v = v.or(s.effectGroups.get(group));
				}
			}
		}
		var type_ = options.getType();
		if (type_ == ParticleTypes.DUST_PILLAR) {
			v = v.or(s.maceSlam);
		} else if (type_ == ParticleTypes.GUST_EMITTER_LARGE || type_ == ParticleTypes.GUST_EMITTER_SMALL || type_ == ParticleTypes.GUST) {
			v = v.or(s.maceWindBurst);
		}
		v = v.or(PACKET_CONTEXT.get());
		if (WALKING.get()) {
			v = v.or(s.walking);
		}
		return v;
	}

	private ParticleFilter() {}
}
