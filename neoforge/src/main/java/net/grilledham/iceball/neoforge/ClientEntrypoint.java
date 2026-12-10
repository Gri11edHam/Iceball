//~ identifier
package net.grilledham.iceball.neoforge;

import net.grilledham.iceball.client.IceballClient;
import net.grilledham.iceball.neoforge.registry.NeoforgeEntityRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
//? if >=26.4 {
/*import net.neoforged.neoforge.registries.RegisterEvent;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
*///?}
//? if < 1.21.11 {
/*import net.grilledham.iceball.registry.IceballItems;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
*///?}

public class ClientEntrypoint {
	
	public ClientEntrypoint(IEventBus modEventBus, IEventBus eventBus) {
		modEventBus.register(this);
		
		IceballClient.initClient();
	}
	
	@SubscribeEvent
	public void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
		//? if <26.4
		NeoforgeEntityRegistry.getInstance().registerEntityRenderers();
		NeoforgeEntityRegistry.getInstance().registerLayers(event);
	}
	
	//? if >=26.4 {
	/*@SubscribeEvent
	public void registerEntityRenderers(RegisterEvent event) {
		if(event.getRegistry() == BuiltInClientRegistries.ENTITY_RENDERER) {
			NeoforgeEntityRegistry.getInstance().registerEntityRenderers(event);
		}
	}
	*///?}
	
	@SubscribeEvent
	public void setupBuiltInResourcePack(AddPackFindersEvent event) {
		if (event.getPackType() == PackType.CLIENT_RESOURCES) {
			event.addPackFinders(
					Identifier.fromNamespaceAndPath("iceball", "resourcepacks/legacy"),
					PackType.CLIENT_RESOURCES,
					Component.literal("Iceball Legacy"),
					PackSource.BUILT_IN,
					false,
					Pack.Position.TOP
			);
		}
	}
	
	//? if < 1.21.11 {
	/*@SubscribeEvent
	public void registerColorHandlers(RegisterColorHandlersEvent.Item event) {
		event.register((stack, tintIndex) -> DyedItemColor.getOrDefault(stack, 0xFF88DD88), IceballItems.BOUNCY_BALL_ITEM);
		event.register((stack, tintIndex) -> DyedItemColor.getOrDefault(stack, 0xFF88DD88), IceballItems.BIG_BOUNCY_BALL_ITEM);
	}
	*///?}
}
