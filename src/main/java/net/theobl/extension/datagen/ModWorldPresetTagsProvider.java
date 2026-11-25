package net.theobl.extension.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.WorldPresetTagsProvider;
import net.minecraft.tags.WorldPresetTags;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.theobl.extension.Extension;
import net.theobl.extension.worldgen.presets.ModWorldPresets;

import java.util.concurrent.CompletableFuture;

public class ModWorldPresetTagsProvider extends WorldPresetTagsProvider {
    public ModWorldPresetTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Extension.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        this.tag(WorldPresetTags.EXTENDED).add(WorldPresets.FLAT_ALL_DIMENSIONS);
        this.tag(WorldPresetTags.NORMAL)
                .add(ModWorldPresets.SINGLE_BIOME_CAVES)
                .add(ModWorldPresets.SINGLE_BIOME_FLOATING_ISLANDS);
    }
}
