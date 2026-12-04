//? if >=26.4-rc-1 {
/*package net.grilledham.iceball.mixin;

import com.mojang.serialization.MapCodec;
import net.grilledham.iceball.dispenser.PlaceBigBouncyBallDispenseBehavior;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehaviorTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DispenseBehaviorTypes.class)
public interface DispenseBehaviorTypesMixin {
	
	@Inject(method = "bootstrap", at = @At("TAIL"))
	private static void insertCustomDispenseBehaviors(WritableRegistry<MapCodec<? extends DispenseBehavior>> registry, CallbackInfo ci) {
		Registry.register(registry, "iceball:place_big_bouncy_ball", PlaceBigBouncyBallDispenseBehavior.MAP_CODEC);
	}
}
*///?}