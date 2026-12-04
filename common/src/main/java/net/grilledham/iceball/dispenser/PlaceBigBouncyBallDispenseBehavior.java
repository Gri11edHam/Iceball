//? if >=26.4-rc-1 {
/*package net.grilledham.iceball.dispenser;

import com.mojang.serialization.MapCodec;
import net.grilledham.iceball.entity.BigBouncyBallEntity;
import net.grilledham.iceball.registry.IceballEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.block.DispenserBlock;
import org.jspecify.annotations.NonNull;

public class PlaceBigBouncyBallDispenseBehavior implements DispenseBehavior {
	
	public static final PlaceBigBouncyBallDispenseBehavior INSTANCE = new PlaceBigBouncyBallDispenseBehavior();
	public static final MapCodec<PlaceBigBouncyBallDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);
	
	private PlaceBigBouncyBallDispenseBehavior() {
	}
	
	@Override
	public @NonNull DispenseResult execute(BlockSource source, @NonNull ItemStack dispensed) {
		Direction direction = source.state().getValue(DispenserBlock.FACING);
		BlockPos blockPos = source.pos().relative(direction);
		ServerLevel serverWorld = source.level();
		BigBouncyBallEntity bigBouncyBallEntity = IceballEntities.BIG_BOUNCY_BALL_ENTITY.spawn(serverWorld, EntityType.appendCustomEntityStackConfig(bigBouncyBall -> bigBouncyBall.setYRot(direction.toYRot()), serverWorld, dispensed, null), blockPos, EntitySpawnReason.DISPENSER, false, false);
		if(bigBouncyBallEntity != null) {
			bigBouncyBallEntity.setBallColor(DyedItemColor.getOrDefault(dispensed, 0xFF88DD88));
			dispensed.shrink(1);
			return DispenseResult.success(dispensed);
		}
		return DispenseResult.failure();
	}
	
	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
*///?}