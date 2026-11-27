package net.theobl.extension.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.Tags;
import net.theobl.extension.Extension;
import net.theobl.extension.entity.ModEntityType;

import java.util.concurrent.CompletableFuture;

public class ModEntityTypeTagsProvider extends EntityTypeTagsProvider {
    public ModEntityTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Extension.MODID);
    }

    @Override
    protected IntrinsicHolderTagAppender<EntityType<?>> tag(TagKey<EntityType<?>> tag) {
        return new IntrinsicHolderTagAppender<>(super.tag(tag), BuiltInRegistries.ENTITY_TYPE);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        this.tag(EntityTypeTags.BOAT).add(ModEntityType.POTATO_RAFT, ModEntityType.WOODEN_BOAT);
        this.tag(Tags.EntityTypes.BOATS).add(ModEntityType.POTATO_CHEST_RAFT, ModEntityType.WOODEN_CHEST_BOAT);
    }
}
