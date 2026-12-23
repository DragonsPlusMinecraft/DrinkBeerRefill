package lekavar.lma.drinkbeer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.util.DevUtil;

/**
 * Supplies the resource-reload component binding omitted by loader-backed
 * headless unit tests on Minecraft 26.1 and later.
 */
public abstract class RegistryComponentTest {
    protected RegistryComponentTest() {
        bindDataComponents();
    }

    public static synchronized void bindDataComponents() {
        if (BuiltInRegistries.ITEM.getOrThrow(BlockItemIds.AIR.item()).areComponentsBound()) {
            return;
        }
        // NeoForge's IDE-only component validator rejects the direct holder
        // sets intentionally produced by VanillaRegistries' datagen lookup.
        // A real resource reload does not use this synthetic lookup, so disable
        // only that diagnostic while completing this test-only lifecycle step.
        boolean runningInIde = DevUtil.IS_RUNNING_IN_IDE;
        try {
            DevUtil.IS_RUNNING_IN_IDE = false;
            BuiltInRegistries.DATA_COMPONENT_INITIALIZERS
                    .build(VanillaRegistries.createWorldLookup())
                    .forEach(components -> components.apply());
        } finally {
            DevUtil.IS_RUNNING_IN_IDE = runningInIde;
        }
    }
}
