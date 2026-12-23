package lekavar.lma.drinkbeer.neoforge.client;

import lekavar.lma.drinkbeer.DrinkBeerClient;
import lekavar.lma.drinkbeer.compat.jei.JeiRecipeSource;
import lekavar.lma.drinkbeer.platform.ClientPlatformHooks;
import lekavar.lma.drinkbeer.registries.ParticleTypeRegistry;
import lekavar.lma.drinkbeer.registries.RecipeRegistry;
import mezz.jei.common.Internal;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.HeartParticle;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class NeoForgeClientPlatform implements ClientPlatformHooks {
    private final IEventBus modEventBus;

    NeoForgeClientPlatform(IEventBus modEventBus) {
        this.modEventBus = modEventBus;
    }

    @Override
    public void initializeClient() {
        JeiRecipeSource.install(() -> Internal.getClientSyncedRecipes()
                .byType(RecipeRegistry.RECIPE_TYPE_BREWING.get())
                .stream()
                .map(RecipeHolder::value)
                .toList());

        modEventBus.addListener(this::registerClientEntries);
    }

    private void registerClientEntries(RegisterEvent event) {
        if (event.getRegistryKey() == ClientRegistries.MENU_SCREEN) {
            DrinkBeerClient.registerScreens();
        } else if (event.getRegistryKey() == ClientRegistries.BLOCK_ENTITY_RENDERER) {
            DrinkBeerClient.registerRenderers();
        }
        event.register(ClientRegistries.PARTICLE_PROVIDER, registry -> {
            var beer = ParticleTypeRegistry.MIXED_BEER_DEFAULT.get();
            var paw = ParticleTypeRegistry.CALL_BELL_TINKLE_PAW.get();
            registry.register(BuiltInRegistries.PARTICLE_TYPE.getResourceKey(beer).orElseThrow().identifier(),
                    ParticleResources.instantiateSpriteParticleRegistration(beer, FlameParticle.Provider::new));
            registry.register(BuiltInRegistries.PARTICLE_TYPE.getResourceKey(paw).orElseThrow().identifier(),
                    ParticleResources.instantiateSpriteParticleRegistration(paw, HeartParticle.AngryVillagerProvider::new));
        });
    }
}
