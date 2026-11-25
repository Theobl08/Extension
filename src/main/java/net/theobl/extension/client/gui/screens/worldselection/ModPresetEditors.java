package net.theobl.extension.client.gui.screens.worldselection;

import net.minecraft.client.gui.screens.CreateBuffetWorldScreen;
import net.minecraft.client.gui.screens.worldselection.PresetEditor;
import net.minecraft.client.gui.screens.worldselection.WorldCreationContext;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;

public final class ModPresetEditors {
    public static final PresetEditor SINGLE_BIOME_CAVE = (parent, settings) -> new CreateBuffetWorldScreen(
                    parent,
                    settings,
                    biome -> parent.getUiState().updateDimensions(fixedBiomeConfigurator(biome, NoiseGeneratorSettings.CAVES))
    );
    public static final PresetEditor SINGLE_BIOME_FLOATING_ISLANDS = (parent, settings) -> new CreateBuffetWorldScreen(
                    parent,
                    settings,
                    biome -> parent.getUiState().updateDimensions(fixedBiomeConfigurator(biome, NoiseGeneratorSettings.FLOATING_ISLANDS))
    );

    public static WorldCreationContext.DimensionsUpdater fixedBiomeConfigurator(Holder<Biome> biome, ResourceKey<NoiseGeneratorSettings> noiseGeneratorSettingsKey) {
        return (registryAccess, dimensions) -> {
            Registry<NoiseGeneratorSettings> noiseGeneratorSettings = registryAccess.lookupOrThrow(Registries.NOISE_SETTINGS);
            Holder<NoiseGeneratorSettings> noiseSettings = noiseGeneratorSettings.getOrThrow(noiseGeneratorSettingsKey);
            BiomeSource biomeSource = new FixedBiomeSource(biome);
            ChunkGenerator generator = new NoiseBasedChunkGenerator(biomeSource, noiseSettings);
            return dimensions.replaceOverworldGenerator(registryAccess, generator);
        };
    }
}
