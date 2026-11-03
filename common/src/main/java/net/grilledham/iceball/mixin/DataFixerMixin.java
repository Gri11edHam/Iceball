package net.grilledham.iceball.mixin;

import net.minecraft.util.datafix.DataFixers;
import org.spongepowered.asm.mixin.Mixin;
//? if >= 26.4-snapshot-7 {
/*import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.logging.LogUtils;
import net.minecraft.util.datafix.fixes.ItemRenameFix;
import net.minecraft.util.filefix.FileFixerUpper;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;
import java.util.function.BiFunction;
*///?}

@Mixin(DataFixers.class)
public class DataFixerMixin {
	
	//? if >=26.4-snapshot-7 {
	/*@Unique
	private static Schema currentSchema;
	
	@Redirect(method = "addFixers", at = @At(value = "INVOKE", target = "Lcom/mojang/datafixers/DataFixerBuilder;addSchema(ILjava/util/function/BiFunction;)Lcom/mojang/datafixers/schemas/Schema;"))
	private static Schema captureSchema(DataFixerBuilder instance, int version, BiFunction<Integer, Schema, Schema> factory) {
		currentSchema = instance.addSchema(version, factory);
		return currentSchema;
	}
	
	@Inject(method = "addFixers", at = @At(value = "INVOKE", target = "Lcom/mojang/datafixers/DataFixerBuilder;addFixer(Lcom/mojang/datafixers/DataFix;)V", ordinal = 424))
	private static void addIceballItemFixer(DataFixerBuilder fixerUpper, FileFixerUpper.Builder fileFixerUpper, CallbackInfo ci) {
		if(currentSchema.getVersionKey() == 51210) {
			fixerUpper.addFixer(ItemRenameFix.create(
					currentSchema, // v5121
					"iceball:iceball -> minecraft:ice_ball",
					item -> Objects.equals(item, "iceball:iceball") ? "minecraft:ice_ball" : item)
			);
		} else {
			LogUtils.getLogger().error("Wrong schema version: {}", currentSchema.getVersionKey());
		}
	}
	*///?}
}
