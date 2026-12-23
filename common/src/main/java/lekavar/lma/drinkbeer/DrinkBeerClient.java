package lekavar.lma.drinkbeer;

import lekavar.lma.drinkbeer.client.renderers.BartendingTableBlockEntityRenderer;
import lekavar.lma.drinkbeer.client.renderers.MixedBeerBlockEntityRenderer;
import lekavar.lma.drinkbeer.gui.BeerBarrelScreen;
import lekavar.lma.drinkbeer.gui.TradeBoxScreen;
import lekavar.lma.drinkbeer.platform.ClientPlatformHooks;
import lekavar.lma.drinkbeer.registries.BlockEntityRegistry;
import lekavar.lma.drinkbeer.registries.MenuTypeRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class DrinkBeerClient {
    public static void initialize(ClientPlatformHooks hooks) {
        hooks.initializeClient();
    }

    public static void registerScreens() {
        registerScreen(MenuTypeRegistry.beerBarrelContainer.get(), BeerBarrelScreen::new);
        registerScreen(MenuTypeRegistry.tradeBoxContainer.get(), TradeBoxScreen::new);
    }

    private static <M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>> void registerScreen(
            MenuType<M> type, MenuScreens.ScreenConstructor<M, S> screen) {
        var id = BuiltInRegistries.MENU.getResourceKey(type).orElseThrow().identifier();
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, id, screen);
    }

    public static void registerRenderers() {
        registerRenderer(BlockEntityRegistry.MIXED_BEER_TILEENTITY.get(), MixedBeerBlockEntityRenderer::new);
        registerRenderer(BlockEntityRegistry.BARTENDING_TABLE_TILEENTITY.get(), BartendingTableBlockEntityRenderer::new);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerRenderer(
            BlockEntityType<T> type, BlockEntityRendererProvider<T, S> renderer) {
        var id = BuiltInRegistries.BLOCK_ENTITY_TYPE.getResourceKey(type).orElseThrow().identifier();
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, id, renderer);
    }

    private DrinkBeerClient() {
    }
}
