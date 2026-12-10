package net.theobl.extension.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.triggers.PlayerTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.crafting.BlockTagIngredient;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;
import net.neoforged.neoforge.common.crafting.DifferenceIngredient;
import net.theobl.extension.Extension;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.block.WoodTypeCollection;
import net.theobl.extension.datagen.recipe.FletchingRecipeBuilder;
import net.theobl.extension.item.ModItems;
import net.theobl.extension.item.crafting.TippedArrowFletchingRecipe;
import net.theobl.extension.tags.ModItemTags;

import javax.annotation.Nullable;
import java.util.Set;

import static net.neoforged.neoforge.common.conditions.NeoForgeConditions.*;

public class ModRecipeProvider extends RecipeProvider {
    private final BrewingProvider brewingProvider = new ModBrewingProvider(this.output);

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter registries) {
                new ModRecipeProvider(registries.get(Registries.RECIPE), registries.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }

    @Override
    protected void buildRecipes() {
        generateForEnabledBlockFamilies(FeatureFlagSet.of(FeatureFlags.VANILLA));

        shapeless(RecipeCategory.TRANSPORTATION, ModItems.SPAWNER_MINECART)
                .requires(Blocks.SPAWNER)
                .requires(Items.MINECART)
                .unlockedBy("has_minecart", has(Items.MINECART))
                .save(output);

        oneToOneConversionRecipe(Items.NETHER_WART, Items.NETHER_WART_BLOCK, "nether_wart", 9);
        oneToOneConversionRecipe(ModItems.BLUE_NETHER_WART, Items.WARPED_WART_BLOCK, null, 9);
        threeByThreePacker(RecipeCategory.BUILDING_BLOCKS, Blocks.WARPED_WART_BLOCK, ModItems.BLUE_NETHER_WART);
        shapeless(RecipeCategory.MISC, ModItems.RED_NETHER_BRICK, 2)
                .requires(Items.NETHER_BRICK)
                .requires(Items.NETHER_WART)
                .unlockedBy(getHasName(Items.NETHER_BRICK), has(Items.NETHER_BRICK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.BLUE_NETHER_BRICK, 2)
                .requires(Items.NETHER_BRICK)
                .requires(ModItems.BLUE_NETHER_WART)
                .unlockedBy(getHasName(Items.NETHER_BRICK), has(Items.NETHER_BRICK))
                .save(output);

        twoByTwoPacker(Blocks.RED_NETHER_BRICKS, ModItems.RED_NETHER_BRICK);
        twoByTwoPacker(ModBlocks.BLUE_NETHER_BRICKS, ModItems.BLUE_NETHER_BRICK);

        wallRecipes(ModBlocks.STONE_WALL, Items.STONE);
        wallRecipes(ModBlocks.POLISHED_GRANITE_WALL, Items.POLISHED_GRANITE);
        wallRecipes(ModBlocks.POLISHED_DIORITE_WALL, Items.POLISHED_DIORITE);
        wallRecipes(ModBlocks.POLISHED_ANDESITE_WALL, Items.POLISHED_ANDESITE);
        wallRecipes(ModBlocks.PRISMARINE_BRICK_WALL, Items.PRISMARINE_BRICKS);
        wallRecipes(ModBlocks.DARK_PRISMARINE_WALL, Items.DARK_PRISMARINE);
        wallRecipes(ModBlocks.PURPUR_WALL, Items.PURPUR_BLOCK);
        wallRecipes(ModBlocks.QUARTZ_WALL, Items.QUARTZ_BLOCK);

        woodFromLogs(ModBlocks.BAMBOO_WOOD, Blocks.BAMBOO_BLOCK);

        chiseledRecipes(ModBlocks.CHISELED_GRANITE, Items.GRANITE_SLAB, Blocks.GRANITE);
        chiseledRecipes(ModBlocks.CHISELED_DIORITE, Items.DIORITE_SLAB, Blocks.DIORITE);
        chiseledRecipes(ModBlocks.CHISELED_ANDESITE, Items.ANDESITE_SLAB, Blocks.ANDESITE);
        chiseledRecipes(ModBlocks.CHISELED_BRICKS, Items.BRICK_SLAB, Blocks.BRICKS);
        chiseledRecipes(ModBlocks.CHISELED_MUD_BRICKS, Items.MUD_BRICK_SLAB, Blocks.MUD_BRICKS);
        chiseledRecipes(ModBlocks.CHISELED_PRISMARINE, Items.PRISMARINE_SLAB, Blocks.PRISMARINE);
        chiseledRecipes(ModBlocks.CHISELED_END_STONE_BRICKS, Items.END_STONE_BRICK_SLAB, Blocks.END_STONE_BRICKS);

        stairBuilder(ModBlocks.SMOOTH_STONE_STAIRS, Ingredient.of(Items.SMOOTH_STONE))
                .unlockedBy(getHasName(Items.SMOOTH_STONE), has(Items.SMOOTH_STONE))
                .save(output);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_STAIRS, Blocks.SMOOTH_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERITE_STAIRS, Blocks.NETHERITE_BLOCK);

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_PANE, 2)
                .define('G', Blocks.GLASS_PANE)
                .define('S', Items.AMETHYST_SHARD)
                .pattern(" S ")
                .pattern("SGS")
                .pattern(" S ")
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                .save(output, Extension.MODID + ":" + getConversionRecipeName(ModBlocks.TINTED_GLASS_PANE, Blocks.GLASS_PANE));
        shaped(RecipeCategory.DECORATIONS, ModBlocks.TINTED_GLASS_PANE, 16)
                .define('#', Blocks.TINTED_GLASS)
                .pattern("###")
                .pattern("###")
                .unlockedBy("has_tinted_glass", has(Blocks.TINTED_GLASS))
                .save(output);

        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STONE, Blocks.STONE);
        polished(RecipeCategory.BUILDING_BLOCKS, Blocks.STONE_BRICKS, ModBlocks.POLISHED_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.STONE_BRICKS, ModBlocks.POLISHED_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STONE, Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STONE_STAIRS, Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STONE_SLAB, Blocks.STONE, 2);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, ModBlocks.POLISHED_STONE_WALL, Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.STONE_BRICK_STAIRS, ModBlocks.POLISHED_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.STONE_BRICK_SLAB, ModBlocks.POLISHED_STONE, 2);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, Blocks.STONE_BRICK_WALL, ModBlocks.POLISHED_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.CHISELED_STONE_BRICKS, ModBlocks.POLISHED_STONE);

        mossyRecipes(ModBlocks.MOSSY_COBBLED_DEEPSLATE, Blocks.COBBLED_DEEPSLATE, "mossy_cobbled_deepslate");
        mossyRecipes(ModBlocks.MOSSY_DEEPSLATE_BRICKS, Blocks.DEEPSLATE_BRICKS, "mossy_deepslate_bricks");

        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_END_STONE, Blocks.END_STONE);
        polished(RecipeCategory.BUILDING_BLOCKS, Blocks.END_STONE_BRICKS, ModBlocks.POLISHED_END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_END_STONE, Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_END_STONE_STAIRS, Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_END_STONE_SLAB, Blocks.END_STONE, 2);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, ModBlocks.POLISHED_END_STONE_WALL, Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.END_STONE_BRICKS, ModBlocks.POLISHED_END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.END_STONE_BRICK_STAIRS, ModBlocks.POLISHED_END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.END_STONE_BRICK_SLAB, ModBlocks.POLISHED_END_STONE, 2);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, Blocks.END_STONE_BRICK_WALL, ModBlocks.POLISHED_END_STONE);

        brickVariantRecipes(Blocks.MUD_BRICKS, Blocks.MUD_BRICK_STAIRS, Blocks.MUD_BRICK_SLAB, Blocks.MUD_BRICK_WALL, Blocks.PACKED_MUD, ModBlocks.POLISHED_PACKED_MUD);
        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PACKED_MUD, Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PACKED_MUD, Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PACKED_MUD_STAIRS, Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PACKED_MUD_SLAB, Blocks.PACKED_MUD, 2);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, ModBlocks.POLISHED_PACKED_MUD_WALL, Blocks.PACKED_MUD);

        polished(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PRISMARINE, Blocks.PRISMARINE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PRISMARINE, Blocks.PRISMARINE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PRISMARINE_STAIRS, Blocks.PRISMARINE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PRISMARINE_SLAB, Blocks.PRISMARINE, 2);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, ModBlocks.POLISHED_PRISMARINE_WALL, Blocks.PRISMARINE);

        brickVariantRecipes(ModBlocks.GRANITE_BRICKS, ModBlocks.GRANITE_BRICK_STAIRS, ModBlocks.GRANITE_BRICK_SLAB, ModBlocks.GRANITE_BRICK_WALL, Blocks.GRANITE, Blocks.POLISHED_GRANITE);
        brickVariantRecipes(ModBlocks.DIORITE_BRICKS, ModBlocks.DIORITE_BRICK_STAIRS, ModBlocks.DIORITE_BRICK_SLAB, ModBlocks.DIORITE_BRICK_WALL, Blocks.DIORITE, Blocks.POLISHED_DIORITE);
        brickVariantRecipes(ModBlocks.ANDESITE_BRICKS, ModBlocks.ANDESITE_BRICK_STAIRS, ModBlocks.ANDESITE_BRICK_SLAB, ModBlocks.ANDESITE_BRICK_WALL, Blocks.ANDESITE, Blocks.POLISHED_ANDESITE);


        smeltingResultFromBase(ModBlocks.CRACKED_RED_NETHER_BRICKS, Items.RED_NETHER_BRICKS);
        fence(ModBlocks.RED_NETHER_BRICK_FENCE, Blocks.RED_NETHER_BRICKS, ModItems.RED_NETHER_BRICK);
        chiseled(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_RED_NETHER_BRICKS, Blocks.RED_NETHER_BRICK_SLAB);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_RED_NETHER_BRICKS, Blocks.RED_NETHER_BRICKS);

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_NETHER_BRICKS)
                .define('W', ModItems.BLUE_NETHER_WART)
                .define('N', Items.NETHER_BRICK)
                .pattern("NW")
                .pattern("WN")
                .unlockedBy("has_blue_nether_wart", has((ItemLike) ModItems.BLUE_NETHER_WART))
                .save(output);
        fence(ModBlocks.BLUE_NETHER_BRICK_FENCE, ModBlocks.BLUE_NETHER_BRICKS, ModItems.BLUE_NETHER_BRICK);

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOUL_SANDSTONE, 1)
                .define('#', Items.SOUL_SAND)
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(Items.SOUL_SAND), has(Items.SOUL_SAND))
                .save(output.withConditions(not(modLoaded("quark"))));
        stairBuilder(ModBlocks.SOUL_SANDSTONE_STAIRS, Ingredient.of(ModBlocks.SOUL_SANDSTONE, ModBlocks.CHISELED_SOUL_SANDSTONE, ModBlocks.CUT_SOUL_SANDSTONE))
                .unlockedBy("has_soul_sandstone", has(ModBlocks.SOUL_SANDSTONE))
                .unlockedBy("has_chiseled_soul_sandstone", has(ModBlocks.CHISELED_SOUL_SANDSTONE))
                .unlockedBy("has_cut_soul_sandstone", has(ModBlocks.CUT_SOUL_SANDSTONE))
                .save(output);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOUL_SANDSTONE_SLAB, Ingredient.of(ModBlocks.SOUL_SANDSTONE, ModBlocks.CHISELED_SOUL_SANDSTONE))
                .unlockedBy("has_soul_sandstone", has(ModBlocks.SOUL_SANDSTONE))
                .unlockedBy("has_chiseled_soul_sandstone", has(ModBlocks.CHISELED_SOUL_SANDSTONE))
                .save(output);
        wall(RecipeCategory.DECORATIONS, ModBlocks.SOUL_SANDSTONE_WALL, ModBlocks.SOUL_SANDSTONE);
        chiseled(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SOUL_SANDSTONE, ModBlocks.SOUL_SANDSTONE_SLAB);
        smeltingResultFromBase(ModBlocks.SMOOTH_SOUL_SANDSTONE, ModBlocks.SOUL_SANDSTONE);
        cut(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CUT_SOUL_SANDSTONE, ModBlocks.SOUL_SANDSTONE);

        ModBlocks.CRAFTING_TABLES.forEach((woodType, block) -> craftingTable(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.CARTOGRAPHY_TABLES.forEach((woodType, block) -> cartographyTable(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.FLETCHING_TABLES.forEach((woodType, block) -> fletchingTable(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.BEEHIVES.forEach((woodType, block) -> beehive(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.BOOKSHELVES.forEach((woodType, block) -> bookshelf(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.CHISELED_BOOKSHELVES.forEach((woodType, block) -> chiseledBookshelf(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.LECTERNS.forEach((woodType, block) -> lectern(block, ModBlocks.BOOKSHELVES.get(woodType)));
        ModBlocks.BARRELS.forEach((woodType, block) -> barrel(block, WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.CRAFTERS.forEach((woodType, block) -> crafter(block, ModBlocks.CRAFTING_TABLES.get(woodType)));

        this.shaped(RecipeCategory.DECORATIONS, ModBlocks.ENDER_TORCH, 4)
                .define('X', Ingredient.of(Items.COAL, Items.CHARCOAL))
                .define('#', Items.STICK)
                .define('C', ModItemTags.ENDER_FIRE_BASE_BLOCKS)
                .pattern("X")
                .pattern("#")
                .pattern("C")
                .unlockedBy("has_end_stone", this.has(ModItemTags.ENDER_FIRE_BASE_BLOCKS))
                .save(this.output);

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOUL_O_LANTERN)
                .define('A', Blocks.CARVED_PUMPKIN)
                .define('B', Blocks.SOUL_TORCH)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_carved_pumpkin", has(Blocks.CARVED_PUMPKIN))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COPPER_O_LANTERN)
                .define('A', Blocks.CARVED_PUMPKIN)
                .define('B', Blocks.COPPER_TORCH)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_carved_pumpkin", has(Blocks.CARVED_PUMPKIN))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REDSTONE_O_LANTERN)
                .define('A', Blocks.CARVED_PUMPKIN)
                .define('B', Blocks.REDSTONE_TORCH)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_carved_pumpkin", has(Blocks.CARVED_PUMPKIN))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ENDER_O_LANTERN)
                .define('A', Blocks.CARVED_PUMPKIN)
                .define('B', ModBlocks.ENDER_TORCH)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_carved_pumpkin", has(Blocks.CARVED_PUMPKIN))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, ModBlocks.REDSTONE_LANTERN)
                .define('#', Items.REDSTONE_TORCH)
                .define('X', Items.IRON_NUGGET)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, ModBlocks.ENDER_LANTERN)
                .define('#', ModItems.ENDER_TORCH)
                .define('X', Items.IRON_NUGGET)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, ModBlocks.REDSTONE_CAMPFIRE)
                .define('L', ItemTags.LOGS)
                .define('S', Items.STICK)
                .define('C', Tags.Items.DUSTS_REDSTONE)
                .pattern(" S ")
                .pattern("SCS")
                .pattern("LLL")
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_redstone", has(Tags.Items.DUSTS_REDSTONE))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_CAMPFIRE)
                .define('L', ItemTags.LOGS)
                .define('S', Items.STICK)
                .define('C', Items.COPPER_NUGGET)
                .pattern(" S ")
                .pattern("SCS")
                .pattern("LLL")
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_copper_nugget", has(Items.COPPER_NUGGET))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, ModBlocks.ENDER_CAMPFIRE)
                .define('L', ItemTags.LOGS)
                .define('S', Items.STICK)
                .define('C', ModItemTags.ENDER_FIRE_BASE_BLOCKS)
                .pattern(" S ")
                .pattern("SCS")
                .pattern("LLL")
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_end_stone", has(ModItemTags.ENDER_FIRE_BASE_BLOCKS))
                .save(output);
        this.shaped(RecipeCategory.DECORATIONS, ModBlocks.CRYING_ENCHANTING_TABLE)
                .define('B', Items.BOOK)
                .define('#', Blocks.CRYING_OBSIDIAN)
                .define('D', Items.DIAMOND)
                .pattern(" B ")
                .pattern("D#D")
                .pattern("###")
                .unlockedBy("has_crying_obsidian", this.has(Blocks.CRYING_OBSIDIAN))
                .save(this.output);
        fletching(RecipeCategory.COMBAT, Items.ARROW, 6)
                .requires(Items.FLINT)
                .requires(Items.STICK)
                .requires(Tags.Items.FEATHERS)
                .unlockedBy("has_feather", this.has(Tags.Items.FEATHERS))
                .unlockedBy("has_flint", this.has(Items.FLINT))
                .save(this.output, Extension.asResource("arrow").toString());

        fletching(RecipeCategory.COMBAT, Items.SPECTRAL_ARROW, 2)
                .requires(Tags.Items.DUSTS_GLOWSTONE)
                .requires(Items.STICK)
                .requires(Tags.Items.FEATHERS)
                .unlockedBy("has_feather", this.has(Tags.Items.FEATHERS))
                .unlockedBy("has_glowstone", this.has(Tags.Items.DUSTS_GLOWSTONE))
                .save(this.output, Extension.asResource(getItemName(Items.SPECTRAL_ARROW)).toString());

        SpecialRecipeBuilder.special(
                        () -> new TippedArrowFletchingRecipe(
                                Ingredient.of(Items.LINGERING_POTION),
                                Ingredient.of(Items.STICK),
                                new ItemStackTemplate(Items.TIPPED_ARROW, 8)
                        )
                )
                .save(this.output, Extension.asResource("tipped_arrow").toString());

        this.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WOODEN_PLANKS, 2)
                .define('#', Items.STICK)
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(Items.STICK), this.has(Items.STICK))
                .save(this.output);
        shelf(ModBlocks.WOODEN_SHELF, ModBlocks.WOODEN_PLANKS);
        woodenBoat(ModItems.WOODEN_BOAT, ModBlocks.WOODEN_PLANKS);
        chestBoat(ModItems.WOODEN_CHEST_BOAT, ModItems.WOODEN_BOAT);

        // Small Easter eggs recipes
        SingleItemRecipeBuilder.stonecutting(CompoundIngredient.of(
                                tag(Tags.BlockItems.NATURAL_LOGS.item()),
                                new BlockTagIngredient(Tags.BlockItems.OVERWORLD_NATURAL_LOGS.block()).toVanilla(), // We have to add this line because the item tag counterpart is empty
                                tag(Tags.BlockItems.NETHER_NATURAL_LOGS.item())),
                        RecipeCategory.BUILDING_BLOCKS, ModBlocks.WOODEN_LOG, 1)
                .unlockedBy("has_natural_logs", has(Tags.BlockItems.NATURAL_LOGS.item()))
                .save(output, Extension.MODID + ":" + getItemName(ModBlocks.WOODEN_LOG) + "_from_natural_logs_stonecutting");
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WOODEN_WOOD, Tags.BlockItems.NATURAL_WOODS.item());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRIPPED_WOODEN_LOG, Tags.BlockItems.STRIPPED_LOGS.item());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRIPPED_WOODEN_WOOD, Tags.BlockItems.STRIPPED_WOODS.item());


        shelf(ModBlocks.POTATO_SHELF, ModBlocks.POTATO_PLANKS);
        woodenBoat(ModItems.POTATO_RAFT, ModBlocks.POTATO_PLANKS);
        chestBoat(ModItems.POTATO_CHEST_RAFT, ModItems.POTATO_RAFT);
        this.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POTATO_PLANKS, 4)
                .requires(Ingredient.of(ModBlocks.POTATO_STEM, ModBlocks.POTATO_HYPHAE))
                .group("planks")
                .unlockedBy("has_log", this.has(ModBlocks.POTATO_STEM))
                .unlockedBy("has_logs", this.has(ModBlocks.POTATO_HYPHAE))
                .save(this.output);
        this.brewingProvider.buildRecipes();
    }

    protected void generateForEnabledBlockFamilies(FeatureFlagSet featureFlagSet) {
        ModBlockFamilies.getAllFamilies()
                .forEach(family -> generateRecipes(family, featureFlagSet));
    }

    protected void oneToOneConversionRecipe(ItemLike result, ItemLike ingredient, @Nullable String group, int resultCount) {
        shapeless(RecipeCategory.MISC, result, resultCount)
                .requires(ingredient)
                .group(group)
                .unlockedBy(getHasName(ingredient), has(ingredient))
                .save(output, Extension.MODID + ":" + getConversionRecipeName(result, ingredient));
    }

    protected void twoByTwoPacker(ItemLike packed, ItemLike unpacked) {
        shaped(RecipeCategory.BUILDING_BLOCKS, packed, 1)
                .define('#', unpacked)
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(unpacked), has(unpacked))
                .save(output, Extension.MODID + ":" + getConversionRecipeName(packed, unpacked));
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike material) {
        stonecutterResultFromBase(category, result, material, 1);
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike material, int resultCount) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(material), category, result, resultCount)
                .unlockedBy(getHasName(material), has(material))
                .save(output, Extension.MODID + ":" + getConversionRecipeName(result, material) + "_stonecutting");
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, TagKey<Item> material) {
        SingleItemRecipeBuilder.stonecutting(tag(material), category, result, 1)
                .unlockedBy("has_" + getName(material), has(material))
                .save(output, Extension.MODID + ":" + getItemName(result) + "_from_" + getName(material) + "_stonecutting");
    }

    protected void fence(Holder<Block> fence, ItemLike material, ItemLike middleItem) {
        int count = !fence.is(BlockTags.WOODEN_FENCES) ? 6 : 3;
        shaped(RecipeCategory.DECORATIONS, fence.value(), count)
                .define('W', material)
                .define('#', middleItem)
                .pattern("W#W")
                .pattern("W#W")
                .unlockedBy(getHasName(material), has(material))
                .save(output);
    }

    protected void wallRecipes(ItemLike wall, ItemLike material) {
        wall(RecipeCategory.DECORATIONS, wall, material);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, wall, material);
    }

    protected void chiseledRecipes(ItemLike result, ItemLike slab, ItemLike base) {
        chiseled(RecipeCategory.BUILDING_BLOCKS, result, slab);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base);
    }

    protected void brickVariantRecipes(ItemLike bricks, ItemLike brickStairs, ItemLike brickSlab, ItemLike brickWall, ItemLike base, ItemLike polished) {
        polished(RecipeCategory.BUILDING_BLOCKS, bricks, polished);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, bricks, base);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickStairs, base);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickSlab, base);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, brickWall, base);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, bricks, polished);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickStairs, polished);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, brickSlab, polished);
        stonecutterResultFromBase(RecipeCategory.DECORATIONS, brickWall, polished);
    }

    protected void mossyRecipes(ItemLike result, ItemLike material, String groupName) {
        shapeless(RecipeCategory.BUILDING_BLOCKS, result)
                .requires(material)
                .requires(Blocks.VINE)
                .group(groupName)
                .unlockedBy("has_vine", has(Blocks.VINE))
                .save(output, Extension.MODID + ":" + getConversionRecipeName(result, Blocks.VINE));
        shapeless(RecipeCategory.BUILDING_BLOCKS, result)
                .requires(material)
                .requires(Blocks.MOSS_BLOCK)
                .group(groupName)
                .unlockedBy("has_moss_block", has(Blocks.MOSS_BLOCK))
                .save(output, Extension.MODID + ":" + getConversionRecipeName(result, Blocks.MOSS_BLOCK));
    }

    protected void craftingTable(ItemLike craftingTable, ItemLike material) {
        this.shaped(RecipeCategory.DECORATIONS, craftingTable)
                .define('#', material)
                .pattern("##")
                .pattern("##")
                .unlockedBy("unlock_right_away", PlayerTrigger.TriggerInstance.tick())
                .showNotification(false)
                .save(this.output);
    }

    protected void cartographyTable(ItemLike result, ItemLike planks) {
        this.shaped(RecipeCategory.DECORATIONS, result)
                .define('#', planks)
                .define('@', Items.PAPER)
                .pattern("@@")
                .pattern("##")
                .pattern("##")
                .unlockedBy("has_paper", this.has(Items.PAPER))
                .save(this.output);
    }

    protected void fletchingTable(ItemLike result, ItemLike planks) {
        this.shaped(RecipeCategory.DECORATIONS, result)
                .define('#', planks)
                .define('@', Items.FLINT)
                .pattern("@@")
                .pattern("##")
                .pattern("##")
                .unlockedBy("has_flint", this.has(Items.FLINT))
                .save(this.output);
    }

    protected void beehive(ItemLike result, ItemLike planks) {
        this.shaped(RecipeCategory.DECORATIONS, result)
                .define('P', planks)
                .define('H', Items.HONEYCOMB)
                .pattern("PPP")
                .pattern("HHH")
                .pattern("PPP")
                .unlockedBy("has_honeycomb", this.has(Items.HONEYCOMB))
                .save(this.output);
    }

    protected void bookshelf(ItemLike result, ItemLike planks) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
                .define('#', planks)
                .define('X', Items.BOOK)
                .pattern("###")
                .pattern("XXX")
                .pattern("###")
                .unlockedBy("has_book", this.has(Items.BOOK))
                .save(this.output);
    }

    protected void chiseledBookshelf(ItemLike result, ItemLike planks) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
                .define('#', planks)
                .define('X', ItemTags.WOODEN_SLABS)
                .pattern("###")
                .pattern("XXX")
                .pattern("###")
                .unlockedBy("has_book", this.has(Items.BOOK))
                .save(this.output);
    }

    protected void lectern(ItemLike result, ItemLike bookshelf) {
        this.shaped(RecipeCategory.REDSTONE, result)
                .define('S', ItemTags.WOODEN_SLABS)
                .define('B', bookshelf)
                .pattern("SSS")
                .pattern(" B ")
                .pattern(" S ")
                .unlockedBy("has_book", this.has(Items.BOOK))
                .save(this.output);
    }

    protected void barrel(ItemLike result, ItemLike planks) {
        this.shaped(RecipeCategory.DECORATIONS, result)
                .define('P', planks)
                .define('S', ItemTags.WOODEN_SLABS)
                .pattern("PSP")
                .pattern("P P")
                .pattern("PSP")
                .unlockedBy("has_planks", this.has(ItemTags.PLANKS))
                .unlockedBy("has_wood_slab", this.has(ItemTags.WOODEN_SLABS))
                .save(this.output);
    }

    protected void crafter(ItemLike result, ItemLike craftingTable) {
        this.shaped(RecipeCategory.REDSTONE, result)
                .define('#', Items.IRON_INGOT)
                .define('C', craftingTable)
                .define('R', Items.REDSTONE)
                .define('D', Items.DROPPER)
                .pattern("###")
                .pattern("#C#")
                .pattern("RDR")
                .unlockedBy("has_dropper", this.has(Items.DROPPER))
                .save(this.output);
    }

    protected FletchingRecipeBuilder fletching(RecipeCategory category, ItemLike result, int count) {
        return FletchingRecipeBuilder.fletching(this.items, category, result, count);
    }

    protected void generateStonecutterRecipe(BlockFamily family, BlockFamily.Variant variant, Block base) {
        RecipeProvider.FamilyStonecutterRecipeProvider recipeFunction = STONECUTTER_RECIPE_BUILDERS.get(variant);
        if (recipeFunction != null) {
            recipeFunction.create(this, family.get(variant), base);
        }

        if (variant == BlockFamily.Variant.POLISHED
                || variant == BlockFamily.Variant.CUT
                || variant == BlockFamily.Variant.BRICKS
                || variant == BlockFamily.Variant.TILES
                || variant == BlockFamily.Variant.PILLAR
                || variant == BlockFamily.Variant.COBBLED) {
            BlockFamily childVariantFamily = ModBlockFamilies.getFamily(family.get(variant));
            if (childVariantFamily != null) {
                childVariantFamily.getVariants().forEach((childVariant, r) -> this.generateStonecutterRecipe(childVariantFamily, childVariant, base));
            }
        }
    }

    private static String getName(TagKey<?> tagKey) {
        return tagKey.location().getPath();
    }
}
