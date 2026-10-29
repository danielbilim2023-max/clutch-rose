package dev.opengrim.settings;

import java.util.LinkedHashSet;
import java.util.List;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.Registries;

/**
 * Offered universes for the original's {@code cF} entity picker.
 *
 * <p>{@code cF.VS(EntitySelector)} binds the universe; the client's selector
 * {@code jg$tJ.OCdZM} is every registered type whose base class is a
 * {@link LivingEntity} minus {@code ARMOR_STAND} (casesafe
 * {@code pkgot}.java / {@code jg.bBT}). Several render modules seed extra
 * non-living types (ITEM/minecarts), so both the living universe and the full
 * registry are exposed.
 */
public final class EntityUniverse {
	private EntityUniverse() {
	}

	/** {@code jg$tJ.OCdZM}: living types minus armor stands. */
	public static List<EntityType<?>> living() {
		LinkedHashSet<EntityType<?>> types = new LinkedHashSet<>();
		for (EntityType<?> type : Registries.ENTITY_TYPE) {
			if (LivingEntity.class.isAssignableFrom(type.getBaseClass())) {
				types.add(type);
			}
		}
		types.remove(EntityType.ARMOR_STAND);
		return List.copyOf(types);
	}

	/** Every registered entity type (for item/minecart pickers). */
	public static List<EntityType<?>> all() {
		LinkedHashSet<EntityType<?>> types = new LinkedHashSet<>();
		for (EntityType<?> type : Registries.ENTITY_TYPE) {
			types.add(type);
		}
		return List.copyOf(types);
	}
}
