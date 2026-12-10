package net.grilledham.iceball.fabric;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.Environment;
//? if <=1.21.1 {
/*import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
*///?} else {
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
//?}
import net.fabricmc.loader.api.FabricLoader;
import net.grilledham.iceball.client.IceballClient;
import net.grilledham.iceball.fabric.registry.FabricEntityRegistry;
import net.grilledham.iceball.fabric.registry.FabricItemRegistry;
import net.grilledham.iceball.registry.IceballEntities;
import net.grilledham.iceball.registry.IceballItems;
//? if >=26.4
//import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.network.chat.Component;
//? if < 1.21.11 {
/*import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.component.DyedItemColor;
*///?} else
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
public class ClientEntrypoint implements ClientModInitializer {
	
	@Override
	public void onInitializeClient() {
		IceballClient.initClient();
		IceballEntities.registerEntityRenderers(/*? if >=26.4 >> ');'*//*BuiltInClientRegistries.ENTITY_RENDERER*/);
		IceballEntities.registerModelLayers(FabricEntityRegistry.getInstance());
		IceballItems.initClient(FabricItemRegistry.getInstance());
		
		FabricLoader.getInstance().getModContainer("iceball").ifPresent(container -> {
			//? if >1.21.1 {
			ResourceLoader.registerBuiltinPack(Identifier.fromNamespaceAndPath("iceball", "legacy"), container, Component.literal("Iceball Legacy"), PackActivationType.NORMAL);
			//?} else
			//ResourceManagerHelper.registerBuiltinResourcePack(ResourceLocation.fromNamespaceAndPath("iceball", "legacy"), container, Component.literal("Iceball Legacy"), ResourcePackActivationType.NORMAL);
		});
		
		//? if < 1.21.11 {
		/*ColorProviderRegistry.ITEM.register((stack, tintIndex) -> DyedItemColor.getOrDefault(stack, 0xFF88DD88), IceballItems.BOUNCY_BALL_ITEM);
		ColorProviderRegistry.ITEM.register((stack, tintIndex) -> DyedItemColor.getOrDefault(stack, 0xFF88DD88), IceballItems.BIG_BOUNCY_BALL_ITEM);
		*///?}
	}
}
