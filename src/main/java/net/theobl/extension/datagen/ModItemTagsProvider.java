package net.theobl.extension.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagCopyingItemTagProvider;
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

public class ModItemTagsProvider extends BlockTagCopyingItemTagProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags) {
        super(output, lookupProvider, blockTags, Extension.MODID);
    }

    @Override
    protected IntrinsicHolderTagAppender<Item> tag(TagKey<Item> tag) {
        return new IntrinsicHolderTagAppender<>(super.tag(tag), BuiltInRegistries.ITEM);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(Tags.Items.CROPS).add(ModItems.BLUE_NETHER_WART);
        tag(Tags.Items.BRICKS_NETHER).add(ModItems.RED_NETHER_BRICK, ModItems.BLUE_NETHER_BRICK);
        tag(Tags.Items.BRICKS).add(ModItems.RED_NETHER_BRICK, ModItems.BLUE_NETHER_BRICK);
        tag(Tags.Items.CROPS_NETHER_WART).add(ModItems.BLUE_NETHER_WART);

        tag(ItemTags.BOATS).add(ModItems.POTATO_RAFT, ModItems.WOODEN_BOAT);
        tag(ItemTags.CHEST_BOATS).add(ModItems.POTATO_CHEST_RAFT, ModItems.WOODEN_CHEST_BOAT);

        tag(ItemTags.DECORATED_POT_SHERDS).add(ModItems.EMPTY_POTTERY_SHERD);
        copy(BlockItemTags.LANTERNS);

        copy(BlockItemTags.LEAVES);
        copy(BlockItemTags.SAPLINGS);
        copy(BlockItemTags.LOGS);
        copy(Tags.BlockItems.NATURAL_WOODS);
        copy(Tags.BlockItems.STRIPPED_LOGS);
        copy(Tags.BlockItems.STRIPPED_WOODS);
        copy(BlockItemTags.LOGS_THAT_BURN);
        copy(BlockItemTags.PLANKS);
        copy(BlockItemTags.WOODEN_STAIRS);
        copy(BlockItemTags.WOODEN_SLABS);
        copy(BlockItemTags.WOODEN_FENCES);
        copy(BlockItemTags.FENCE_GATES);
        copy(Tags.BlockItems.FENCE_GATES_WOODEN);
        copy(BlockItemTags.WOODEN_DOORS);
        copy(BlockItemTags.WOODEN_TRAPDOORS);
        copy(BlockItemTags.WOODEN_PRESSURE_PLATES);
        copy(BlockItemTags.WOODEN_BUTTONS);
        copy(BlockItemTags.WOODEN_SHELVES);
        copy(BlockItemTags.SIGNS);
        copy(BlockItemTags.HANGING_SIGNS);

        copy(BlockItemTags.BAMBOO_BLOCKS);
        copy(Tags.BlockItems.BOOKSHELVES);

        copy(BlockItemTags.STAIRS);
        copy(BlockItemTags.SLABS);
        copy(BlockItemTags.WALLS);
        copy(BlockItemTags.FENCES);
        copy(BlockItemTags.SOUL_FIRE_BASE_BLOCKS);
        copy(ModBlockTags.COPPER_FIRE_BASE_BLOCKS, ModItemTags.COPPER_FIRE_BASE_BLOCKS);
        copy(ModBlockTags.ENDER_FIRE_BASE_BLOCKS, ModItemTags.ENDER_FIRE_BASE_BLOCKS);
        copy(ModBlockTags.REDSTONE_FIRE_BASE_BLOCKS, ModItemTags.REDSTONE_FIRE_BASE_BLOCKS);
        copy(BlockTags.PIGLIN_REPELLENTS, ItemTags.PIGLIN_REPELLENTS);
        copy(Tags.BlockItems.FENCES);
        copy(Tags.BlockItems.FENCES_NETHER_BRICK);
        copy(Tags.BlockItems.GLASS_PANES);
        copy(Tags.BlockItems.PUMPKINS);

        copy(Tags.BlockItems.SANDSTONE_BLOCKS);
        copy(Tags.BlockItems.SANDSTONE_STAIRS);
        copy(Tags.BlockItems.SANDSTONE_SLABS);
        copy(ModBlockItemTags.SANDSTONE_SOUL_BLOCKS);
        copy(ModBlockItemTags.SANDSTONE_SOUL_STAIRS);
        copy(ModBlockItemTags.SANDSTONE_SOUL_SLABS);

        copy(Tags.BlockItems.COBBLESTONES_MOSSY);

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
        copy(Tags.BlockItems.FROGLIGHTS);

        ModItems.ITEMS.getEntries().stream()
                .filter(i -> i.get() instanceof BucketItem)
                .forEach(i -> tag(Tags.Items.BUCKETS).add(i));

        copy(Tags.BlockItems.BARRELS_WOODEN);
        copy(Tags.BlockItems.PLAYER_WORKSTATIONS_CRAFTING_TABLES);
        tag(Tags.Items.VILLAGER_JOB_SITES)
                .addAll(ModBlocks.LECTERNS.values().stream().map(DeferredBlock::asItem).toList())
                .addAll(ModBlocks.BARRELS.values().stream().map(DeferredBlock::asItem).toList());
        for (Block block : ModBlocks.BLOCKS.getEntries().stream().map(DeferredHolder::get).toList()) {
            if(block instanceof CartographyTableBlock || block instanceof FletchingTableBlock) {
                tag(Tags.Items.VILLAGER_JOB_SITES).add(block.asItem());
            }
        }
    }
}
