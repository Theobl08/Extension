package net.theobl.extension.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.WeatheringCopper;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.theobl.extension.Extension;
import net.theobl.extension.block.FletchingTableBlock;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.item.ModItems;
import net.theobl.extension.tags.ModBlockItemTags;
import net.theobl.extension.tags.ModBlockTags;
import net.theobl.extension.tags.ModItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Extension.MODID);
    }

    @Override
    protected IntrinsicHolderTagAppender<Item> tag(TagKey<Item> tag) {
        return new IntrinsicHolderTagAppender<>(super.tag(tag), BuiltInRegistries.ITEM);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        new ModBlockItemTagsProvider(tagId -> ModBlockItemTagsProvider.wrapForItems(this.tag(tagId.item()))).run();
        tag(Tags.Items.CROPS).add(ModItems.BLUE_NETHER_WART);
        tag(Tags.Items.BRICKS_NETHER).add(ModItems.RED_NETHER_BRICK, ModItems.BLUE_NETHER_BRICK);
        tag(Tags.Items.BRICKS).add(ModItems.RED_NETHER_BRICK, ModItems.BLUE_NETHER_BRICK);
        tag(Tags.Items.CROPS_NETHER_WART).add(ModItems.BLUE_NETHER_WART);

        tag(ItemTags.BOATS).add(ModItems.POTATO_RAFT, ModItems.WOODEN_BOAT);
        tag(ItemTags.CHEST_BOATS).add(ModItems.POTATO_CHEST_RAFT, ModItems.WOODEN_CHEST_BOAT);

        tag(ItemTags.DECORATED_POT_SHERDS).add(ModItems.EMPTY_POTTERY_SHERD);

        tag(ModItemTags.COPPER_FIRE_BASE_BLOCKS)
                .addTag(ItemTags.COPPER)
                .remove(BlockItemIds.COPPER_BLOCK.weathering().oxidized().item())
                .addAll(Blocks.CHISELED_COPPER.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .addAll(Blocks.COPPER_GRATE.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .addAll(Blocks.CUT_COPPER.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .addAll(Blocks.CUT_COPPER_STAIRS.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .addAll(Blocks.CUT_COPPER_SLAB.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .addAll(Blocks.COPPER_TRAPDOOR.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .addAll(Blocks.COPPER_BULB.asList().stream().filter(this::isNotOxidized).map(ItemLike::asItem).toList())
                .add(Items.COPPER_ORE, Items.DEEPSLATE_COPPER_ORE)
                .add(ModBlocks.COPPER_O_LANTERN.asItem())
                .add(Items.VERDANT_FROGLIGHT);

        tag(ModItemTags.REDSTONE_FIRE_BASE_BLOCKS)
                .addTag(BlockItemTags.REDSTONE_ORES.item())
                .add(Items.REDSTONE_BLOCK)
                .add(ModBlocks.REDSTONE_O_LANTERN.asItem())
                .add(ModBlocks.CARMINE_FROGLIGHT.asItem());

        tag(ModItemTags.ENDER_FIRE_BASE_BLOCKS)
                .addTag(Tags.BlockItems.END_STONES.item())
                .add(Items.END_STONE_BRICKS)
                .add(Items.END_STONE_BRICK_STAIRS)
                .add(Items.END_STONE_BRICK_SLAB)
                .add(Items.END_STONE_BRICK_WALL)
                .add(Items.PURPUR_BLOCK)
                .add(Items.PURPUR_STAIRS)
                .add(Items.PURPUR_SLAB)
                .add(Items.PURPUR_PILLAR)
                .add(ModBlocks.CHISELED_END_STONE_BRICKS.asItem())
                .add(ModBlocks.POLISHED_END_STONE.asItem())
                .add(ModBlocks.POLISHED_END_STONE_STAIRS.asItem())
                .add(ModBlocks.POLISHED_END_STONE_SLAB.asItem())
                .add(ModBlocks.POLISHED_END_STONE_WALL.asItem())
                .add(ModBlocks.PURPUR_WALL.asItem())
                .add(ModBlocks.ENDER_O_LANTERN.asItem())
                .add(Items.PEARLESCENT_FROGLIGHT);

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT).add(ModBlocks.CERULEAN_FROGLIGHT.asItem(), ModBlocks.CARMINE_FROGLIGHT.asItem());
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY)
                .add(ModBlocks.POLISHED_STONE.asItem())
                .add(ModBlocks.CHISELED_GRANITE.asItem(), ModBlocks.GRANITE_BRICKS.asItem())
                .add(ModBlocks.CHISELED_DIORITE.asItem(), ModBlocks.DIORITE_BRICKS.asItem())
                .add(ModBlocks.CHISELED_ANDESITE.asItem(), ModBlocks.ANDESITE_BRICKS.asItem())
                .add(ModBlocks.CHISELED_END_STONE_BRICKS.asItem(), ModBlocks.POLISHED_END_STONE.asItem())
                .add(ModBlocks.CHISELED_PRISMARINE.asItem(), ModBlocks.POLISHED_PRISMARINE.asItem())
                .add(ModBlocks.CHISELED_MUD_BRICKS.asItem(), ModBlocks.POLISHED_PACKED_MUD.asItem())
                .add(ModBlocks.MOSSY_COBBLED_DEEPSLATE.asItem(), ModBlocks.MOSSY_DEEPSLATE_BRICKS.asItem())
                .add(ModBlocks.NETHER_BRICK_TILES.asItem(), ModBlocks.NETHER_BRICK_PILLAR.asItem())
                .add(ModBlocks.CRACKED_RED_NETHER_BRICKS.asItem(), ModBlocks.CHISELED_RED_NETHER_BRICKS.asItem(), ModBlocks.RED_NETHER_BRICK_TILES.asItem(), ModBlocks.RED_NETHER_BRICK_PILLAR.asItem())
                .add(ModBlocks.BLUE_NETHER_BRICKS.asItem(), ModBlocks.CRACKED_BLUE_NETHER_BRICKS.asItem(), ModBlocks.CHISELED_BLUE_NETHER_BRICKS.asItem(), ModBlocks.BLUE_NETHER_BRICK_TILES.asItem(), ModBlocks.BLUE_NETHER_BRICK_PILLAR.asItem())
                .add(ModBlocks.SOUL_SANDSTONE.asItem(), ModBlocks.CHISELED_SOUL_SANDSTONE.asItem(), ModBlocks.CUT_SOUL_SANDSTONE.asItem(), ModBlocks.SMOOTH_SOUL_SANDSTONE.asItem());

        ModItems.ITEMS.getEntries().stream()
                .filter(i -> i.get() instanceof BucketItem)
                .forEach(i -> tag(Tags.Items.BUCKETS).add(i));

        tag(Tags.Items.VILLAGER_JOB_SITES)
                .addAll(ModBlocks.LECTERNS.values().stream().map(DeferredBlock::asItem).toList())
                .addAll(ModBlocks.BARRELS.values().stream().map(DeferredBlock::asItem).toList());
        for (Block block : ModBlocks.BLOCKS.getEntries().stream().map(DeferredHolder::get).toList()) {
            if(block instanceof CartographyTableBlock || block instanceof FletchingTableBlock) {
                tag(Tags.Items.VILLAGER_JOB_SITES).add(block.asItem());
            }
        }
    }

    private boolean isNotOxidized(Block block) {
        return !(block instanceof WeatheringCopper copper)
                || copper.getAge() != WeatheringCopper.WeatherState.OXIDIZED;
    }
}
