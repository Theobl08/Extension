package net.theobl.extension.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.theobl.extension.Extension;
import net.theobl.extension.biome.ModBiomes;
import net.theobl.extension.block.entity.ModDecoratedPotPatterns;
import net.theobl.extension.worldgen.ModBiomeModifiers;
import net.theobl.extension.worldgen.feature.ModFeatureUtils;
import net.theobl.extension.worldgen.placement.ModPlacementUtils;
import net.theobl.extension.worldgen.presets.ModWorldPresets;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = Extension.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(Extension.MODID, Identifier.DEFAULT_NAMESPACE)
                .add(Registries.FEATURE, ModFeatureUtils::bootstrap)
                .add(Registries.PLACED_FEATURE, ModPlacementUtils::bootstrap)
                .add(Registries.BIOME, ModBiomes::bootstrap)
                .add(Registries.WORLD_PRESET, ModWorldPresets::bootstrap)
                .add(Registries.DECORATED_POT_PATTERN, ModDecoratedPotPatterns::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap)
                .lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))
                .recipe(ModRecipeProvider::new);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModRecipePrioritiesProvider::new);
        event.addProvider(ModDataMapProvider::new);
        event.addProvider(ModGlobalLootModifierProvider::new);

        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);
        event.addProvider(ModEntityTypeTagsProvider::new);
        event.addProvider(ModFluidTagsProvider::new);

        event.addProvider(ModModelProvider::new);
        event.addProvider(ModSpriteSourceProvider::new);
        event.addProvider(ModLanguageProvider::new);

        event.addProvider(ModParticleDescriptionProvider::new);

        event.addProvider(ModBiomeTagsProvider::new);
        event.addProvider(ModWorldPresetTagsProvider::new);
    }
}
