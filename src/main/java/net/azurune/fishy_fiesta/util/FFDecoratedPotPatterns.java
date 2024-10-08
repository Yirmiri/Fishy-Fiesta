package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.block.DecoratedPotPattern;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.Map;

public class FFDecoratedPotPatterns {
    private static final RegistryKey<DecoratedPotPattern> WAVETIDE = create("wavetide");

    public static final DecoratedPotPattern WAVETIDE_POTTERY_PATTERN = register(WAVETIDE, "wavetide_pottery_pattern");

    public static final Map<Item, RegistryKey<DecoratedPotPattern>> SHERD_MAP = Map.ofEntries(
            Map.entry(FFItems.WAVETIDE_POTTERY_SHERD, WAVETIDE)
    );

    private static RegistryKey<DecoratedPotPattern> create(String id) {
        return RegistryKey.of(RegistryKeys.DECORATED_POT_PATTERN, Identifier.of(FishyFiesta.MOD_ID, id));
    }

    private static DecoratedPotPattern register(RegistryKey<DecoratedPotPattern> key, String id) {
        return Registry.register(Registries.DECORATED_POT_PATTERN, key, new DecoratedPotPattern(Identifier.of(FishyFiesta.MOD_ID, id)));
    }

    public static void loadPotteryPatterns() {
    }
}
