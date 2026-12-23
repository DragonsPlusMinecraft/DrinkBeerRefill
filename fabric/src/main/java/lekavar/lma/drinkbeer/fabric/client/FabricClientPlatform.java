package lekavar.lma.drinkbeer.fabric.client;

import lekavar.lma.drinkbeer.DrinkBeerClient;
import lekavar.lma.drinkbeer.compat.jei.JeiRecipeSource;
import lekavar.lma.drinkbeer.fabric.FabricPlatform;
import lekavar.lma.drinkbeer.networking.RefreshTradeBoxPayload;
import lekavar.lma.drinkbeer.platform.ClientPlatformHooks;
import lekavar.lma.drinkbeer.registries.ParticleTypeRegistry;
import lekavar.lma.drinkbeer.registries.RecipeRegistry;
import mezz.jei.common.Internal;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.HeartParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.item.crafting.RecipeHolder;

public final class FabricClientPlatform implements ClientPlatformHooks {
    @Override
    public void initializeClient() {
        JeiRecipeSource.install(() -> Internal.getClientSyncedRecipes()
                .byType(RecipeRegistry.RECIPE_TYPE_BREWING.get())
                .stream()
                .map(RecipeHolder::value)
                .toList());

        DrinkBeerClient.registerScreens();
        DrinkBeerClient.registerRenderers();

        ParticleProviderRegistry.getInstance().register(
                (SimpleParticleType) ParticleTypeRegistry.MIXED_BEER_DEFAULT.get(),
                FlameParticle.Provider::new
        );
        ParticleProviderRegistry.getInstance().register(
                (SimpleParticleType) ParticleTypeRegistry.CALL_BELL_TINKLE_PAW.get(),
                HeartParticle.AngryVillagerProvider::new
        );

        FabricPlatform.installClientPacketSender(pos ->
                ClientPlayNetworking.send(new RefreshTradeBoxPayload(pos))
        );
    }
}
