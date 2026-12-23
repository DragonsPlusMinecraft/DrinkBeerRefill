package lekavar.lma.drinkbeer.blockentities;

import lekavar.lma.drinkbeer.RegistryComponentTest;
import lekavar.lma.drinkbeer.registries.BlockRegistry;
import lekavar.lma.drinkbeer.registries.ItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.TagValueInput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BartendingTableBlockEntityTest extends RegistryComponentTest {
    @Test
    void updatesReplaceTheDisplayedBeerWhenMixingAndRemovingIt() {
        var state = BlockRegistry.BARTENDING_TABLE.get().defaultBlockState();
        var server = new BartendingTableBlockEntity(BlockPos.ZERO, state);
        var client = new BartendingTableBlockEntity(BlockPos.ZERO, state);

        server.getInventory().setItem(0, new ItemStack(ItemRegistry.BEER_MUG.get()));
        sync(server, client);
        assertTrue(client.takeBeer(true).is(ItemRegistry.BEER_MUG.get()));

        server.putSpice(new ItemStack(ItemRegistry.SPICE_BLAZE_PAPRIKA.get()));
        sync(server, client);
        assertTrue(client.takeBeer(true).is(ItemRegistry.MIXED_BEER.get()));

        server.takeBeer(false);
        sync(server, client);
        assertTrue(client.takeBeer(true).isEmpty());
    }

    private static void sync(BartendingTableBlockEntity server, BartendingTableBlockEntity client) {
        var registries = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
        var tag = server.getUpdateTag(registries);
        client.loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, registries, tag));
    }
}
