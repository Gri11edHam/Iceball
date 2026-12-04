//? if >=26.4-rc-1 {
/*package net.grilledham.iceball.mixin;

import net.grilledham.iceball.dispenser.IceballDispenseBehaviorIds;
import net.grilledham.iceball.dispenser.PlaceBigBouncyBallDispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.data.DispenseBehaviors;
import net.minecraft.data.worldgen.BootstrapContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(DispenseBehaviors.class)
public interface DispenseBehaviorsMixin {
	
	@Inject(method = "bootstrap", at = @At("TAIL"))
	private static void insertCustomDispenseBehaviors(BootstrapContext<List<DispenseBehavior>> context, CallbackInfo ci) {
		context.register(IceballDispenseBehaviorIds.BIG_BOUNCY_BALL, List.of(PlaceBigBouncyBallDispenseBehavior.INSTANCE, DropItemDispenseBehavior.INSTANCE));
	}
}
*///?}