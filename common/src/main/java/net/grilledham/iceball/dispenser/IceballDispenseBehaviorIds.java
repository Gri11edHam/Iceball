//? if >=26.4-rc-1 {
/*package net.grilledham.iceball.dispenser;

import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class IceballDispenseBehaviorIds {
	
	public static final ResourceKey<List<DispenseBehavior>> BIG_BOUNCY_BALL = IceballDispenseBehaviorIds.key("big_bouncy_ball");
	
	private static ResourceKey<List<DispenseBehavior>> key(String id) {
		return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath("iceball", id));
	}
}
*///?}