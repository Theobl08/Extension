package net.theobl.extension.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.theobl.extension.Extension;
import net.theobl.extension.block.FletchingTableBlock;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.tags.ModBlockItemTags;
import net.theobl.extension.tags.ModBlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Extension.MODID);
    }

    @Override
    protected IntrinsicHolderTagAppender<Block> tag(TagKey<Block> tag) {
        return new IntrinsicHolderTagAppender<>(super.tag(tag), BuiltInRegistries.BLOCK);
    }

    private IntrinsicHolderTagAppender<Block> tag(BlockItemTagId blockItemTagId) {
        return tag(blockItemTagId.block());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(Tags.BlockItems.FENCES_NETHER_BRICK)
                .add(ModBlocks.RED_NETHER_BRICK_FENCE)
                .add(ModBlocks.BLUE_NETHER_BRICK_FENCE);

        tag(Tags.BlockItems.GLASS_PANES).add(ModBlocks.TINTED_GLASS_PANE);
        tag(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                .add(ModBlocks.TINTED_GLASS_PANE)
                .add(ModBlocks.ENDER_CAMPFIRE, ModBlocks.COPPER_CAMPFIRE, ModBlocks.REDSTONE_CAMPFIRE)
                .add(ModBlocks.SOUL_O_LANTERN, ModBlocks.ENDER_O_LANTERN, ModBlocks.COPPER_O_LANTERN, ModBlocks.REDSTONE_O_LANTERN)
                .add(ModBlocks.CERULEAN_FROGLIGHT, ModBlocks.CARMINE_FROGLIGHT)
                .addAll(ModBlocks.CRAFTING_TABLES)
                .addAll(ModBlocks.CARTOGRAPHY_TABLES)
                .addAll(ModBlocks.FLETCHING_TABLES)
                .addAll(ModBlocks.BEEHIVES)
                .addAll(ModBlocks.BOOKSHELVES)
                .addAll(ModBlocks.CHISELED_BOOKSHELVES)
                .addAll(ModBlocks.LECTERNS)
                .addAll(ModBlocks.BARRELS)
                .addAll(ModBlocks.CRAFTERS)
                .add(ModBlocks.CRYING_ENCHANTING_TABLE)
                .add(ModBlocks.POLISHED_STONE)
                .add(ModBlocks.CHISELED_GRANITE, ModBlocks.GRANITE_BRICKS)
                .add(ModBlocks.CHISELED_DIORITE, ModBlocks.DIORITE_BRICKS)
                .add(ModBlocks.CHISELED_ANDESITE, ModBlocks.ANDESITE_BRICKS)
                .add(ModBlocks.CHISELED_END_STONE_BRICKS, ModBlocks.POLISHED_END_STONE)
                .add(ModBlocks.CHISELED_MUD_BRICKS, ModBlocks.POLISHED_PACKED_MUD)
                .add(ModBlocks.CHISELED_PRISMARINE, ModBlocks.POLISHED_PRISMARINE)
                .add(ModBlocks.MOSSY_COBBLED_DEEPSLATE, ModBlocks.MOSSY_DEEPSLATE_BRICKS)
                .add(ModBlocks.NETHER_BRICK_TILES, ModBlocks.NETHER_BRICK_PILLAR)
                .add(ModBlocks.CRACKED_RED_NETHER_BRICKS, ModBlocks.CHISELED_RED_NETHER_BRICKS, ModBlocks.RED_NETHER_BRICK_TILES, ModBlocks.RED_NETHER_BRICK_PILLAR)
                .add(ModBlocks.BLUE_NETHER_BRICKS, ModBlocks.CRACKED_BLUE_NETHER_BRICKS, ModBlocks.CHISELED_BLUE_NETHER_BRICKS, ModBlocks.BLUE_NETHER_BRICK_TILES, ModBlocks.BLUE_NETHER_BRICK_PILLAR)
                .add(ModBlocks.SOUL_SANDSTONE, ModBlocks.CHISELED_SOUL_SANDSTONE, ModBlocks.CUT_SOUL_SANDSTONE, ModBlocks.SMOOTH_SOUL_SANDSTONE);
        tag(Tags.BlockItems.BOOKSHELVES).addAll(ModBlocks.BOOKSHELVES);
        tag(BlockTags.ENCHANTMENT_POWER_PROVIDER).addAll(ModBlocks.BOOKSHELVES);
        tag(Tags.BlockItems.FROGLIGHTS).add(ModBlocks.CERULEAN_FROGLIGHT, ModBlocks.CARMINE_FROGLIGHT);
        tag(BlockTags.SWORD_EFFICIENT)
                .add(ModBlocks.SOUL_O_LANTERN)
                .add(ModBlocks.REDSTONE_O_LANTERN)
                .add(ModBlocks.COPPER_O_LANTERN)
                .add(ModBlocks.ENDER_O_LANTERN);

        tag(Tags.BlockItems.COBBLESTONES_MOSSY).add(ModBlocks.MOSSY_COBBLED_DEEPSLATE);
        tag(BlockTags.DANGEROUS_FOR_TELEPORTATION)
                .add(ModBlocks.ENDER_FIRE, ModBlocks.COPPER_FIRE, ModBlocks.REDSTONE_FIRE)
                .add(ModBlocks.ENDER_CAMPFIRE, ModBlocks.COPPER_CAMPFIRE, ModBlocks.REDSTONE_CAMPFIRE);

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.SOUL_O_LANTERN)
                .add(ModBlocks.COPPER_O_LANTERN)
                .add(ModBlocks.COPPER_CAMPFIRE)
                .add(ModBlocks.REDSTONE_O_LANTERN)
                .add(ModBlocks.REDSTONE_CAMPFIRE)
                .add(ModBlocks.ENDER_O_LANTERN)
                .add(ModBlocks.ENDER_CAMPFIRE);

        tag(BlockTags.NEEDS_STONE_TOOL).addAll(ModBlocks.CRAFTERS);

        tag(BlockTags.WASHED_AWAY_BY_FLUIDS)
                .add(ModBlocks.BLUE_NETHER_WART)
                .add(ModBlocks.ORANGE_SHRUB)
                .add(ModBlocks.YELLOW_SHRUB)
                .add(ModBlocks.ENDER_TORCH)
                .add(ModBlocks.ENDER_WALL_TORCH);
        tag(BlockTags.CANNOT_PLACE_BASALT_PILLAR_ON).add(ModBlocks.BLUE_NETHER_WART);

        tag(BlockTags.WALL_POST_OVERRIDE).add(ModBlocks.ENDER_TORCH);
        tag(BlockTags.CAMPFIRES).add(ModBlocks.COPPER_CAMPFIRE, ModBlocks.REDSTONE_CAMPFIRE, ModBlocks.ENDER_CAMPFIRE);
        tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(ModBlocks.SOUL_O_LANTERN).add(ModBlocks.CERULEAN_FROGLIGHT);
        tag(Tags.BlockItems.SANDSTONE_BLOCKS).addTag(ModBlockItemTags.SANDSTONE_SOUL_BLOCKS.block());
        tag(Tags.BlockItems.SANDSTONE_STAIRS).addTag(ModBlockItemTags.SANDSTONE_SOUL_STAIRS.block());
        tag(Tags.BlockItems.SANDSTONE_SLABS).addTag(ModBlockItemTags.SANDSTONE_SOUL_SLABS.block());
        tag(Tags.BlockItems.PUMPKINS)
                .add(ModBlocks.SOUL_O_LANTERN)
                .add(ModBlocks.COPPER_O_LANTERN)
                .add(ModBlocks.REDSTONE_O_LANTERN)
                .add(ModBlocks.ENDER_O_LANTERN);

        tag(BlockTags.PIGLIN_REPELLENTS).add(ModBlocks.SOUL_O_LANTERN);

        tag(BlockTags.FIRE).add(ModBlocks.COPPER_FIRE, ModBlocks.REDSTONE_FIRE, ModBlocks.ENDER_FIRE);
        tag(BlockTags.REPLACEABLE).add(ModBlocks.COPPER_FIRE, ModBlocks.REDSTONE_FIRE, ModBlocks.ENDER_FIRE);

        tag(ModBlockTags.COPPER_FIRE_BASE_BLOCKS)
                .addTag(BlockTags.COPPER)
                .remove(BlockItemIds.COPPER_BLOCK.weathering().oxidized().block())
                .addAll(Blocks.CHISELED_COPPER.asList().stream().filter(this::isNotOxidized).toList())
                .addAll(Blocks.COPPER_GRATE.asList().stream().filter(this::isNotOxidized).toList())
                .addAll(Blocks.CUT_COPPER.asList().stream().filter(this::isNotOxidized).toList())
                .addAll(Blocks.CUT_COPPER_STAIRS.asList().stream().filter(this::isNotOxidized).toList())
                .addAll(Blocks.CUT_COPPER_SLAB.asList().stream().filter(this::isNotOxidized).toList())
                .addAll(Blocks.COPPER_TRAPDOOR.asList().stream().filter(this::isNotOxidized).toList())
                .addAll(Blocks.COPPER_BULB.asList().stream().filter(this::isNotOxidized).toList())
                .add(Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE)
                .add(ModBlocks.COPPER_O_LANTERN)
                .add(Blocks.VERDANT_FROGLIGHT);

        tag(ModBlockTags.REDSTONE_FIRE_BASE_BLOCKS)
                .addTag(BlockItemTags.REDSTONE_ORES.block())
                .add(Blocks.REDSTONE_BLOCK)
                .add(ModBlocks.REDSTONE_O_LANTERN)
                .add(ModBlocks.CARMINE_FROGLIGHT);

        tag(ModBlockTags.ENDER_FIRE_BASE_BLOCKS)
                .addTag(Tags.BlockItems.END_STONES.block())
                .add(Blocks.END_STONE_BRICKS)
                .add(Blocks.END_STONE_BRICK_STAIRS)
                .add(Blocks.END_STONE_BRICK_SLAB)
                .add(Blocks.END_STONE_BRICK_WALL)
                .add(Blocks.PURPUR_BLOCK)
                .add(Blocks.PURPUR_STAIRS)
                .add(Blocks.PURPUR_SLAB)
                .add(Blocks.PURPUR_PILLAR)
                .add(ModBlocks.CHISELED_END_STONE_BRICKS)
                .add(ModBlocks.POLISHED_END_STONE)
                .add(ModBlocks.POLISHED_END_STONE_STAIRS)
                .add(ModBlocks.POLISHED_END_STONE_SLAB)
                .add(ModBlocks.POLISHED_END_STONE_WALL)
                .add(ModBlocks.PURPUR_WALL)
                .add(ModBlocks.ENDER_O_LANTERN)
                .add(Blocks.PEARLESCENT_FROGLIGHT);

        tag(BlockTags.LANTERNS).add(ModBlocks.ENDER_LANTERN).add(ModBlocks.REDSTONE_LANTERN);

        tag(BlockTags.SWORD_EFFICIENT).add(ModBlocks.POTATO_FRUIT);
        tag(BlockTags.LOGS).add(ModBlocks.POTATO_STEM, ModBlocks.POTATO_HYPHAE)
                .add(ModBlocks.WOODEN_LOG, ModBlocks.WOODEN_WOOD, ModBlocks.STRIPPED_WOODEN_LOG, ModBlocks.STRIPPED_WOODEN_WOOD);
        tag(BlockItemTags.LOGS_THAT_BURN).add(ModBlocks.WOODEN_LOG, ModBlocks.WOODEN_WOOD, ModBlocks.STRIPPED_WOODEN_LOG, ModBlocks.STRIPPED_WOODEN_WOOD);
        tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(ModBlocks.POTATO_STEM);
        tag(Tags.BlockItems.NATURAL_WOODS).add(ModBlocks.POTATO_HYPHAE);
        tag(Tags.BlockItems.STRIPPED_LOGS).add(ModBlocks.STRIPPED_WOODEN_LOG);
        tag(Tags.BlockItems.STRIPPED_WOODS).add(ModBlocks.STRIPPED_WOODEN_WOOD);
        tag(BlockTags.PLANKS).add(ModBlocks.POTATO_PLANKS, ModBlocks.WOODEN_PLANKS);
        tag(BlockTags.WOODEN_STAIRS).add(ModBlocks.POTATO_STAIRS, ModBlocks.WOODEN_STAIRS);
        tag(BlockTags.WOODEN_SLABS).add(ModBlocks.POTATO_SLAB, ModBlocks.WOODEN_SLAB);
        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.POTATO_FENCE, ModBlocks.WOODEN_FENCE);
        tag(BlockTags.FENCE_GATES).add(ModBlocks.POTATO_FENCE_GATE, ModBlocks.WOODEN_FENCE_GATE);
        tag(Tags.BlockItems.FENCE_GATES_WOODEN).add(ModBlocks.POTATO_FENCE_GATE, ModBlocks.WOODEN_FENCE_GATE);
        tag(BlockTags.WOODEN_DOORS).add(ModBlocks.POTATO_DOOR, ModBlocks.WOODEN_DOOR);
        tag(BlockTags.WOODEN_TRAPDOORS).add(ModBlocks.POTATO_TRAPDOOR, ModBlocks.WOODEN_TRAPDOOR);
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.POTATO_PRESSURE_PLATE, ModBlocks.WOODEN_PRESSURE_PLATE);
        tag(BlockTags.WOODEN_BUTTONS).add(ModBlocks.POTATO_BUTTON, ModBlocks.WOODEN_BUTTON);
        tag(BlockItemTags.WOODEN_SHELVES).addAll(ModBlocks.BLOCKS.getEntries().stream().filter(b -> b.get() instanceof ShelfBlock).toList());
        tag(BlockTags.STANDING_SIGNS).add(ModBlocks.POTATO_SIGN, ModBlocks.WOODEN_SIGN);
        tag(BlockTags.WALL_SIGNS).add(ModBlocks.POTATO_WALL_SIGN, ModBlocks.WOODEN_WALL_SIGN);
        tag(BlockTags.CEILING_HANGING_SIGNS).add(ModBlocks.POTATO_HANGING_SIGN, ModBlocks.WOODEN_HANGING_SIGN);
        tag(BlockTags.WALL_HANGING_SIGNS).add(ModBlocks.POTATO_WALL_HANGING_SIGN, ModBlocks.WOODEN_WALL_HANGING_SIGN);

        tag(BlockTags.BAMBOO_BLOCKS).add(ModBlocks.BAMBOO_WOOD);

        tag(BlockTags.REPLACEABLE_BY_MUSHROOMS).add(ModBlocks.ORANGE_SHRUB, ModBlocks.YELLOW_SHRUB);
        tag(BlockTags.REPLACEABLE).add(ModBlocks.ORANGE_SHRUB, ModBlocks.YELLOW_SHRUB);
        tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER).add(ModBlocks.ORANGE_SHRUB, ModBlocks.YELLOW_SHRUB);

        tag(BlockTags.CONDUIT_EFFECT_BLOCK).add(ModBlocks.CHISELED_PRISMARINE, ModBlocks.POLISHED_PRISMARINE);

        for(DeferredHolder<Block, ? extends Block> deferredBlock : ModBlocks.BLOCKS.getEntries()){
            if(deferredBlock.get() instanceof StairBlock)
                tag(BlockTags.STAIRS).add(deferredBlock);

            if(deferredBlock.get() instanceof SlabBlock)
                tag(BlockTags.SLABS).add(deferredBlock);

            if(deferredBlock.get() instanceof WallBlock)
                tag(BlockTags.WALLS).add(deferredBlock);

            if(deferredBlock.get() instanceof FenceBlock) {
                tag(BlockTags.FENCES).add(deferredBlock);
                tag(Tags.BlockItems.FENCES).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof AbstractCauldronBlock) {
                tag(BlockTags.CAULDRONS).add(deferredBlock);
                tag(Tags.Blocks.VILLAGER_JOB_SITES).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof CraftingTableBlock) {
                tag(Tags.BlockItems.PLAYER_WORKSTATIONS_CRAFTING_TABLES).add(deferredBlock);
            }
            if(deferredBlock.get() instanceof CartographyTableBlock) {
                tag(Tags.Blocks.VILLAGER_JOB_SITES).add(deferredBlock);
            }
            if(deferredBlock.get() instanceof FletchingTableBlock) {
                tag(Tags.Blocks.VILLAGER_JOB_SITES).add(deferredBlock);
            }
            if(deferredBlock.get() instanceof BeehiveBlock) {
                tag(BlockTags.BEEHIVES).add(deferredBlock);
            }
            if(deferredBlock.get() instanceof LecternBlock) {
                tag(Tags.Blocks.VILLAGER_JOB_SITES).add(deferredBlock);
            }
            if(deferredBlock.get() instanceof BarrelBlock) {
                tag(Tags.Blocks.VILLAGER_JOB_SITES).add(deferredBlock);
                tag(Tags.BlockItems.BARRELS_WOODEN).add(deferredBlock);
                tag(BlockTags.GUARDED_BY_PIGLINS).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof SaplingBlock)
                tag(BlockItemTags.SAPLINGS.block()).add(deferredBlock);

            if(deferredBlock.get() instanceof FlowerPotBlock) {
                tag(BlockTags.FLOWER_POTS).add(deferredBlock);
                tag(BlockTags.WASHED_AWAY_BY_FLUIDS).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof LeavesBlock)
                tag(BlockTags.LEAVES).add(deferredBlock);

            if(deferredBlock.get().toString().contains("soul_sandstone")) {
                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(deferredBlock);
                if(deferredBlock.get() instanceof StairBlock)
                    tag(ModBlockItemTags.SANDSTONE_SOUL_STAIRS).add(deferredBlock);
                else if(deferredBlock.get() instanceof SlabBlock)
                    tag(ModBlockItemTags.SANDSTONE_SOUL_SLABS).add(deferredBlock);
                else if(!(deferredBlock.get() instanceof WallBlock))
                    tag(ModBlockItemTags.SANDSTONE_SOUL_BLOCKS).add(deferredBlock);
            }
            
            if(mineableWithPickaxe(deferredBlock.get()))
                tag(BlockTags.MINEABLE_WITH_PICKAXE).add(deferredBlock);

            if(mineableWithAxe(deferredBlock.get()))
                tag(BlockTags.MINEABLE_WITH_AXE).add(deferredBlock);
        }
    }

    private boolean mineableWithPickaxe(Block block) {
        return !(block instanceof WallBlock) && // "#minecraft:wall" is already in the tag
                !(block instanceof ChiseledBookShelfBlock) && //chiseled bookshelves goes into "#minecraft:mineable/axe" tag
                (block.toString().contains("soul_sandstone") ||
                        block.toString().contains("cobbled") ||
                        block.toString().contains("brick") ||
                        block.toString().contains("smooth") ||
                        block.toString().contains("polished") ||
                        block.toString().contains("chiseled") ||
                        block instanceof CrafterBlock ||
                        block instanceof EnchantingTableBlock ||
                        block.defaultBlockState().is(ModBlocks.NETHERITE_STAIRS));
    }

    private boolean mineableWithAxe(Block block) {
        return block instanceof CraftingTableBlock
                || block instanceof CartographyTableBlock
                || block instanceof BeehiveBlock
                || block instanceof FletchingTableBlock
                || block.toString().contains("bookshelf")
                || block instanceof ChiseledBookShelfBlock
                || block instanceof LecternBlock
                || block instanceof BarrelBlock;
    }

    private boolean isNotOxidized(Block block) {
        return !(block instanceof WeatheringCopper copper)
                || copper.getAge() != WeatheringCopper.WeatherState.OXIDIZED;
    }
}
