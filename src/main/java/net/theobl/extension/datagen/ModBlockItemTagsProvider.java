package net.theobl.extension.datagen;

import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.tags.ModBlockItemTags;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Stream;

public class ModBlockItemTagsProvider extends BlockItemTagsProvider {
    private final Function<BlockItemTagId, ? extends CombinedAppender> tagSupplier;
    protected ModBlockItemTagsProvider(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
        super(tagSupplier);
        this.tagSupplier = tagSupplier;
    }

    protected IntrinsicHolderCombinedAppender tag(BlockItemTagId tag) {
        return (IntrinsicHolderCombinedAppender) this.tagSupplier.apply(tag);
    }

    @Override
    protected void run() {
        tag(Tags.BlockItems.FENCES_NETHER_BRICK)
                .add(ModBlocks.RED_NETHER_BRICK_FENCE)
                .add(ModBlocks.BLUE_NETHER_BRICK_FENCE);

        tag(Tags.BlockItems.GLASS_PANES).add(ModBlocks.TINTED_GLASS_PANE);
        tag(Tags.BlockItems.BOOKSHELVES).add(ModBlocks.BOOKSHELVES.values().toArray(DeferredHolder[]::new));
        tag(Tags.BlockItems.FROGLIGHTS).add(ModBlocks.CERULEAN_FROGLIGHT, ModBlocks.CARMINE_FROGLIGHT);

        tag(Tags.BlockItems.COBBLESTONES_MOSSY).add(ModBlocks.MOSSY_COBBLED_DEEPSLATE);

        tag(BlockItemTags.SOUL_FIRE_BASE_BLOCKS).add(ModBlocks.SOUL_O_LANTERN).add(ModBlocks.CERULEAN_FROGLIGHT);

        tag(Tags.BlockItems.SANDSTONE_BLOCKS).addTag(ModBlockItemTags.SANDSTONE_SOUL_BLOCKS);
        tag(Tags.BlockItems.SANDSTONE_STAIRS).addTag(ModBlockItemTags.SANDSTONE_SOUL_STAIRS);
        tag(Tags.BlockItems.SANDSTONE_SLABS).addTag(ModBlockItemTags.SANDSTONE_SOUL_SLABS);

        tag(Tags.BlockItems.PUMPKINS)
                .add(ModBlocks.SOUL_O_LANTERN)
                .add(ModBlocks.COPPER_O_LANTERN)
                .add(ModBlocks.REDSTONE_O_LANTERN)
                .add(ModBlocks.ENDER_O_LANTERN);

        tag(new BlockItemTagId(BlockTags.PIGLIN_REPELLENTS, ItemTags.PIGLIN_REPELLENTS)).add(ModBlocks.SOUL_O_LANTERN);

        tag(BlockItemTags.LANTERNS).add(ModBlocks.ENDER_LANTERN).add(ModBlocks.REDSTONE_LANTERN);

        tag(BlockItemTags.LOGS).add(ModBlocks.POTATO_STEM, ModBlocks.POTATO_HYPHAE)
                .add(ModBlocks.WOODEN_LOG, ModBlocks.WOODEN_WOOD, ModBlocks.STRIPPED_WOODEN_LOG, ModBlocks.STRIPPED_WOODEN_WOOD);
        tag(BlockItemTags.LOGS_THAT_BURN).add(ModBlocks.WOODEN_LOG, ModBlocks.WOODEN_WOOD, ModBlocks.STRIPPED_WOODEN_LOG, ModBlocks.STRIPPED_WOODEN_WOOD);
        tag(Tags.BlockItems.NATURAL_WOODS).add(ModBlocks.POTATO_HYPHAE);
        tag(Tags.BlockItems.STRIPPED_LOGS).add(ModBlocks.STRIPPED_WOODEN_LOG);
        tag(Tags.BlockItems.STRIPPED_WOODS).add(ModBlocks.STRIPPED_WOODEN_WOOD);
        tag(BlockItemTags.PLANKS).add(ModBlocks.POTATO_PLANKS, ModBlocks.WOODEN_PLANKS);
        tag(BlockItemTags.WOODEN_STAIRS).add(ModBlocks.POTATO_STAIRS, ModBlocks.WOODEN_STAIRS);
        tag(BlockItemTags.WOODEN_SLABS).add(ModBlocks.POTATO_SLAB, ModBlocks.WOODEN_SLAB);
        tag(BlockItemTags.WOODEN_FENCES).add(ModBlocks.POTATO_FENCE, ModBlocks.WOODEN_FENCE);
        tag(BlockItemTags.FENCE_GATES).add(ModBlocks.POTATO_FENCE_GATE, ModBlocks.WOODEN_FENCE_GATE);
        tag(Tags.BlockItems.FENCE_GATES_WOODEN).add(ModBlocks.POTATO_FENCE_GATE, ModBlocks.WOODEN_FENCE_GATE);
        tag(BlockItemTags.WOODEN_DOORS).add(ModBlocks.POTATO_DOOR, ModBlocks.WOODEN_DOOR);
        tag(BlockItemTags.WOODEN_TRAPDOORS).add(ModBlocks.POTATO_TRAPDOOR, ModBlocks.WOODEN_TRAPDOOR);
        tag(BlockItemTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.POTATO_PRESSURE_PLATE, ModBlocks.WOODEN_PRESSURE_PLATE);
        tag(BlockItemTags.WOODEN_BUTTONS).add(ModBlocks.POTATO_BUTTON, ModBlocks.WOODEN_BUTTON);
        tag(BlockItemTags.WOODEN_SHELVES).add(ModBlocks.BLOCKS.getEntries().stream().filter(b -> b.get() instanceof ShelfBlock).toArray(DeferredHolder[]::new));
        tag(BlockItemTags.SIGNS).add(ModBlocks.POTATO_SIGN, ModBlocks.WOODEN_SIGN);
        tag(BlockItemTags.HANGING_SIGNS).add(ModBlocks.POTATO_HANGING_SIGN, ModBlocks.WOODEN_HANGING_SIGN);

        tag(BlockItemTags.BAMBOO_BLOCKS).add(ModBlocks.BAMBOO_WOOD);

        for(DeferredHolder<Block, ? extends Block> deferredBlock : ModBlocks.BLOCKS.getEntries()){
            if(deferredBlock.get() instanceof StairBlock)
                tag(BlockItemTags.STAIRS).add(deferredBlock);

            if(deferredBlock.get() instanceof SlabBlock)
                tag(BlockItemTags.SLABS).add(deferredBlock);

            if(deferredBlock.get() instanceof WallBlock)
                tag(BlockItemTags.WALLS).add(deferredBlock);

            if(deferredBlock.get() instanceof FenceBlock) {
                tag(BlockItemTags.FENCES).add(deferredBlock);
                tag(Tags.BlockItems.FENCES).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof CraftingTableBlock) {
                tag(Tags.BlockItems.PLAYER_WORKSTATIONS_CRAFTING_TABLES).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof BarrelBlock) {
                tag(Tags.BlockItems.BARRELS_WOODEN).add(deferredBlock);
            }

            if(deferredBlock.get() instanceof SaplingBlock)
                tag(BlockItemTags.SAPLINGS).add(deferredBlock);

            if(deferredBlock.get() instanceof LeavesBlock)
                tag(BlockItemTags.LEAVES).add(deferredBlock);

            if(deferredBlock.get().toString().contains("soul_sandstone")) {
                tag(BlockItemTags.SOUL_FIRE_BASE_BLOCKS).add(deferredBlock);
                if(deferredBlock.get() instanceof StairBlock)
                    tag(ModBlockItemTags.SANDSTONE_SOUL_STAIRS).add(deferredBlock);
                else if(deferredBlock.get() instanceof SlabBlock)
                    tag(ModBlockItemTags.SANDSTONE_SOUL_SLABS).add(deferredBlock);
                else if(!(deferredBlock.get() instanceof WallBlock))
                    tag(ModBlockItemTags.SANDSTONE_SOUL_BLOCKS).add(deferredBlock);
            }
        }
    }

    public static IntrinsicHolderCombinedAppender wrapForBlocks(IntrinsicHolderTagAppender<Block> appender) {
        return new IntrinsicHolderCombinedAppender() {
            @Override
            public IntrinsicHolderCombinedAppender addAll(Stream<BlockItemId> ids) {
                appender.addAll(ids.map(BlockItemId::block));
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender addTag(BlockItemTagId id) {
                appender.addTag(id.block());
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender addAllOptional(Stream<BlockItemId> ids) {
                ids.forEach(id -> appender.addOptional(id.block()));
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender addOptionalTag(BlockItemTagId id) {
                appender.addOptionalTag(id.block());
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender replace(boolean value) {
                appender.replace(value);
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender removeAll(Stream<BlockItemId> ids) {
                ids.forEach(id -> appender.remove(id.block()));
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender removeTag(BlockItemTagId id) {
                appender.remove(id.block());
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender add(DeferredHolder<?, ?>... ids) {
                Arrays.stream(ids).forEach(id -> appender.add(TagEntry.element(id.getId())));
                return this;
            }
        };
    }

    public static IntrinsicHolderCombinedAppender wrapForItems(IntrinsicHolderTagAppender<Item> appender) {
        return new IntrinsicHolderCombinedAppender() {
            @Override
            public IntrinsicHolderCombinedAppender addAll(Stream<BlockItemId> ids) {
                appender.addAll(ids.map(BlockItemId::item));
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender addTag(BlockItemTagId id) {
                appender.addTag(id.item());
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender addAllOptional(Stream<BlockItemId> ids) {
                ids.forEach(id -> appender.addOptional(id.item()));
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender addOptionalTag(BlockItemTagId id) {
                appender.addOptionalTag(id.item());
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender replace(boolean value) {
                appender.replace(value);
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender removeAll(Stream<BlockItemId> ids) {
                ids.forEach(id -> appender.remove(id.item()));
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender removeTag(BlockItemTagId id) {
                appender.remove(id.item());
                return this;
            }

            @Override
            public IntrinsicHolderCombinedAppender add(DeferredHolder<?, ?>... ids) {
                Arrays.stream(ids).forEach(id -> appender.add(TagEntry.element(id.getId())));
                return this;
            }
        };
    }

    public interface IntrinsicHolderCombinedAppender extends CombinedAppender {
        IntrinsicHolderCombinedAppender add(DeferredHolder<?, ?>... ids);
    }
}
