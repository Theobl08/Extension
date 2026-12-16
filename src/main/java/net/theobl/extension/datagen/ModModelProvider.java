package net.theobl.extension.datagen;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.*;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.SingleVariant;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.client.model.generators.blockstate.CompositeBlockStateModelBuilder;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.theobl.extension.Extension;
import net.theobl.extension.block.EnhancedIronBarsBlock;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.block.WoodTypeCollection;
import net.theobl.extension.item.ModItems;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class ModModelProvider extends ModelProvider {
    static ModelTemplate CAULDRON_CONTENT_LEVEL1 = ModelTemplates.create(
            Extension.MODID + ":template_cauldron_content_level1", TextureSlot.CONTENT);
    static ModelTemplate CAULDRON_CONTENT_LEVEL2 = ModelTemplates.create(
            Extension.MODID + ":template_cauldron_content_level2", TextureSlot.CONTENT);
    static ModelTemplate CAULDRON_CONTENT_LEVEL3 = ModelTemplates.create(
            Extension.MODID + ":template_cauldron_content_level3", TextureSlot.CONTENT);
    static ModelTemplate CAULDRON_CONTENT_FULL = ModelTemplates.create(
            Extension.MODID + ":template_cauldron_content_full", TextureSlot.CONTENT);

    public ModModelProvider(PackOutput output) {
        super(output);
    }

    public final List<BlockFamily> familyWithExistingFullBlock = ImmutableList.of(
            ModBlockFamilies.QUARTZ_BRICKS,
            ModBlockFamilies.SMOOTH_BASALT,
            ModBlockFamilies.TUFF,
            ModBlockFamilies.NETHER_BRICKS,
            ModBlockFamilies.NETHER_BRICK_TILES, // Full block generated in the previous family
            ModBlockFamilies.RED_NETHER_BRICKS,
            ModBlockFamilies.RED_NETHER_BRICK_TILES, // Full block generated in the previous family
            ModBlockFamilies.BLUE_NETHER_BRICK_TILES
    );

    public final Map<Block, TexturedModel> texturedModels = ImmutableMap.<Block, TexturedModel>builder()
            .put(ModBlocks.SOUL_SANDSTONE.get(), TexturedModel.TOP_BOTTOM_WITH_WALL.get(ModBlocks.SOUL_SANDSTONE.get()))
            .put(ModBlocks.SMOOTH_SOUL_SANDSTONE.get(), TexturedModel.createAllSame(TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.get(), "_top")))
            .put(
                    ModBlocks.CUT_SOUL_SANDSTONE.get(),
                    TexturedModel.COLUMN
                            .get(ModBlocks.SOUL_SANDSTONE.get())
                            .updateTextures(textureMapping -> textureMapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.CUT_SOUL_SANDSTONE.get())))
            )
            .put(Blocks.QUARTZ_BLOCK, TexturedModel.COLUMN.get(Blocks.QUARTZ_BLOCK))
            .put(ModBlocks.CHISELED_SOUL_SANDSTONE.get(), TexturedModel.COLUMN.get(ModBlocks.CHISELED_SOUL_SANDSTONE.get()).updateTextures(textureMapping -> {
                textureMapping.put(TextureSlot.END, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.get(), "_top"));
                textureMapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.CHISELED_SOUL_SANDSTONE.get()));
            }))
            .put(ModBlocks.WOODEN_PLANKS.get(), TexturedModel.createAllSame(new Material(Identifier.withDefaultNamespace("painting/back"))))
            .build();

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        ModBlockModelGenerators modBlockModels = new ModBlockModelGenerators(blockModels);
        ModBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(blockFamily -> {
                    if(familyWithExistingFullBlock.contains(blockFamily))
                        blockModels.familyWithExistingFullBlock(blockFamily.getBaseBlock()).generateFor(blockFamily);
                    else
                        family(blockFamily.getBaseBlock(), blockModels).generateFor(blockFamily);
                });

        itemModels.generateFlatItem(ModItems.SPAWNER_MINECART.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RED_NETHER_BRICK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BLUE_NETHER_BRICK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ILLUSIONER_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EMPTY_POTTERY_SHERD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BEETROOT_SOUP_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUSHROOM_STEW_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WOODEN_BOAT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WOODEN_CHEST_BOAT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POTATO_RAFT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POTATO_CHEST_RAFT.get(), ModelTemplates.FLAT_ITEM);

        this.createGlassPaneBlocks(Blocks.TINTED_GLASS, ModBlocks.TINTED_GLASS_PANE.get(), blockModels);

        createWall(ModBlocks.STONE_WALL.get(), TextureMapping.getBlockTexture(Blocks.STONE), blockModels);
        createWall(ModBlocks.POLISHED_GRANITE_WALL.get(), TextureMapping.getBlockTexture(Blocks.POLISHED_GRANITE), blockModels);
        createWall(ModBlocks.POLISHED_DIORITE_WALL.get(), TextureMapping.getBlockTexture(Blocks.POLISHED_DIORITE), blockModels);
        createWall(ModBlocks.POLISHED_ANDESITE_WALL.get(), TextureMapping.getBlockTexture(Blocks.POLISHED_ANDESITE), blockModels);
        createWall(ModBlocks.PRISMARINE_BRICK_WALL.get(), TextureMapping.getBlockTexture(Blocks.PRISMARINE_BRICKS), blockModels);
        createWall(ModBlocks.DARK_PRISMARINE_WALL.get(), TextureMapping.getBlockTexture(Blocks.DARK_PRISMARINE), blockModels);
        createWall(ModBlocks.PURPUR_WALL.get(), TextureMapping.getBlockTexture(Blocks.PURPUR_BLOCK), blockModels);
        createWall(ModBlocks.QUARTZ_WALL.get(), TextureMapping.getBlockTexture(Blocks.QUARTZ_BLOCK, "_top"), blockModels);

        blockModels.woodProvider(Blocks.BAMBOO_BLOCK).wood(ModBlocks.BAMBOO_WOOD.get());

        blockModels.createTrivialCube(ModBlocks.CHISELED_GRANITE.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_DIORITE.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_ANDESITE.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_MUD_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_PRISMARINE.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_END_STONE_BRICKS.get());

        blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_STONE).stairs(ModBlocks.SMOOTH_STONE_STAIRS.get());
        blockModels.familyWithExistingFullBlock(Blocks.NETHERITE_BLOCK).stairs(ModBlocks.NETHERITE_STAIRS.get());

        blockModels.createTrivialCube(ModBlocks.CRACKED_RED_NETHER_BRICKS.get());
        blockModels.familyWithExistingFullBlock(Blocks.RED_NETHER_BRICKS).fence(ModBlocks.RED_NETHER_BRICK_FENCE.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_RED_NETHER_BRICKS.get());

        blockModels.familyWithExistingFullBlock(ModBlocks.BLUE_NETHER_BRICKS.get()).fence(ModBlocks.BLUE_NETHER_BRICK_FENCE.get());

        blockModels.createCropBlock(ModBlocks.BLUE_NETHER_WART.get(), BlockStateProperties.AGE_3, 0, 1, 1, 2);

        blockModels.createNormalTorch(ModBlocks.ENDER_TORCH.get(), ModBlocks.ENDER_WALL_TORCH.get());
        this.createRedStoneLantern(ModBlocks.REDSTONE_LANTERN.get(), blockModels);
        blockModels.createLantern(ModBlocks.ENDER_LANTERN.get());
        blockModels.createCampfires(ModBlocks.REDSTONE_CAMPFIRE.get(), ModBlocks.COPPER_CAMPFIRE.get(), ModBlocks.ENDER_CAMPFIRE.get());
        createPumpkins(blockModels);
        createCauldrons(blockModels);
        createFire(ModBlocks.COPPER_FIRE.get(), blockModels);
        createFire(ModBlocks.REDSTONE_FIRE.get(), blockModels);
        createFire(ModBlocks.ENDER_FIRE.get(), blockModels);

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.CERULEAN_FROGLIGHT.get(), TexturedModel.COLUMN, TexturedModel.COLUMN_HORIZONTAL);
        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.CARMINE_FROGLIGHT.get(), TexturedModel.COLUMN, TexturedModel.COLUMN_HORIZONTAL);

        ModBlocks.CRAFTING_TABLES.forEach((type, block) -> blockModels.createCraftingTableLike(block.get(), WoodTypeCollection.PLANKS.pick(type), TextureMapping::craftingTable));
        ModBlocks.CARTOGRAPHY_TABLES.forEach((type, block) -> modBlockModels.createCartographyTable(block.get(), WoodTypeCollection.PLANKS.pick(type)));
        ModBlocks.FLETCHING_TABLES.forEach((type, block) -> blockModels.createCraftingTableLike(block.get(), WoodTypeCollection.PLANKS.pick(type), TextureMapping::fletchingTable));
        ModBlocks.BEEHIVES.values().forEach(block -> blockModels.createBeeNest(block.get(),TextureMapping::orientableCubeSameEnds));
        ModBlocks.BOOKSHELVES.forEach((woodType, block) -> {
            TextureMapping textures = TextureMapping.column(TextureMapping.getBlockTexture(block.get()), TextureMapping.getBlockTexture(WoodTypeCollection.PLANKS.pick(woodType)));
            MultiVariant model = plainVariant(ModelTemplates.CUBE_COLUMN.create(block.get(), textures, blockModels.modelOutput));
            blockModels.blockStateOutput.accept(createSimpleBlock(block.get(), model));
        });
        ModBlocks.CHISELED_BOOKSHELVES.values().forEach(modBlockModels::createChiseledBookshelf);
        ModBlocks.LECTERNS.forEach((woodType, block) -> modBlockModels.createLecterns(block.get(), WoodTypeCollection.PLANKS.pick(woodType)));
        ModBlocks.BARRELS.values().forEach(modBlockModels::createBarrel);
        ModBlocks.CRAFTERS.values().forEach(modBlockModels::createCrafterBlock);
        modBlockModels.createEnchantingTable(ModBlocks.CRYING_ENCHANTING_TABLE, Blocks.CRYING_OBSIDIAN);

        blockModels.createPlantWithDefaultItem(ModBlocks.RED_POPLAR_SAPLING.get(), ModBlocks.POTTED_RED_POPLAR_SAPLING.get(), PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.ORANGE_POPLAR_SAPLING.get(), ModBlocks.POTTED_ORANGE_POPLAR_SAPLING.get(), PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.YELLOW_POPLAR_SAPLING.get(), ModBlocks.POTTED_YELLOW_POPLAR_SAPLING.get(), PlantType.NOT_TINTED);
        blockModels.createCrossBlockWithDefaultItem(ModBlocks.ORANGE_SHRUB.get(), PlantType.NOT_TINTED);
        blockModels.createCrossBlockWithDefaultItem(ModBlocks.YELLOW_SHRUB.get(), PlantType.NOT_TINTED);

        modBlockModels.createLiquidBlock(ModBlocks.BEETROOT_SOUP, Identifier.fromNamespaceAndPath(NeoForgeMod.MOD_ID, "block/milk_still"));
        modBlockModels.createLiquidBlock(ModBlocks.MUSHROOM_STEW, Identifier.fromNamespaceAndPath(NeoForgeMod.MOD_ID, "block/milk_still"));
        modBlockModels.createFourLayeredCauldrons(ModBlocks.BEETROOT_SOUP_CAULDRON, Identifier.fromNamespaceAndPath(NeoForgeMod.MOD_ID, "block/milk_still"));
        modBlockModels.createFourLayeredCauldrons(ModBlocks.MUSHROOM_STEW_CAULDRON, Identifier.fromNamespaceAndPath(NeoForgeMod.MOD_ID, "block/milk_still"));

//        blockModels.createTrivialBlock(ModBlocks.WOODEN_PLANKS.get(), _ -> TexturedModel.createAllSame(new Material(Identifier.withDefaultNamespace("painting/back"))));
        blockModels.createShelf(ModBlocks.WOODEN_SHELF.get(), ModBlocks.WOODEN_PLANKS.get());
        blockModels.woodProvider(ModBlocks.WOODEN_LOG.get()).logWithHorizontal(ModBlocks.WOODEN_LOG.get()).wood(ModBlocks.WOODEN_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_WOODEN_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_WOODEN_LOG.get()).wood(ModBlocks.STRIPPED_WOODEN_WOOD.get());

        blockModels.createTrivialBlock(ModBlocks.POTATO_FRUIT.get(), TexturedModel.CUBE_BOTTOM_TOP);
        blockModels.createAxisAlignedPillarBlockCustomModel(ModBlocks.POTATO_PEDICULE.get(), plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.POTATO_PEDICULE.get())));
        blockModels.registerSimpleFlatItemModel(ModBlocks.POTATO_PEDICULE.asItem());
        blockModels.createPlantWithDefaultItem(ModBlocks.POTATO_SPROUTS.get(), ModBlocks.POTTED_POTATO_SPROUTS.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createTintedLeaves(ModBlocks.POTATO_LEAVES.get(), TexturedModel.LEAVES, FoliageColor.FOLIAGE_DEFAULT);
        blockModels.woodProvider(ModBlocks.POTATO_STEM.get()).log(ModBlocks.POTATO_STEM.get()).wood(ModBlocks.POTATO_HYPHAE.get());
        blockModels.createShelf(ModBlocks.POTATO_SHELF.get(), ModBlocks.POTATO_PLANKS.get());
    }

    public BlockModelGenerators.BlockFamilyProvider family(Block block, BlockModelGenerators blockModels) {
        TexturedModel texturedmodel = this.texturedModels.getOrDefault(block, TexturedModel.CUBE.get(block));
        return new ModBlockFamilyProvider(texturedmodel.getMapping(), blockModels).fullBlock(block, texturedmodel.getTemplate());
    }

    public void createWall(Block wallBlock, Material texture, BlockModelGenerators blockModels) {
        TextureMapping mapping = new TextureMapping().put(TextureSlot.WALL, texture);
        Identifier post = ModelTemplates.WALL_POST.create(wallBlock, mapping, blockModels.modelOutput);
        Identifier low = ModelTemplates.WALL_LOW_SIDE.create(wallBlock, mapping, blockModels.modelOutput);
        Identifier high = ModelTemplates.WALL_TALL_SIDE.create(wallBlock, mapping, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(wallBlock, plainVariant(post), plainVariant(low), plainVariant(high)));
        Identifier inventory = ModelTemplates.WALL_INVENTORY.create(wallBlock, mapping, blockModels.modelOutput);
        blockModels.registerSimpleItemModel(wallBlock, inventory);
    }

    public void createGlassPaneBlocks(Block glassBlock, Block paneBlock, BlockModelGenerators blockModels) {
        TextureMapping texturemapping = TextureMapping.pane(glassBlock, paneBlock);
        Identifier post = ModelTemplates.STAINED_GLASS_PANE_POST.create(paneBlock, texturemapping, blockModels.modelOutput);
        Identifier side = ModelTemplates.STAINED_GLASS_PANE_SIDE.create(paneBlock, texturemapping, blockModels.modelOutput);
        Identifier sideAlt = ModelTemplates.STAINED_GLASS_PANE_SIDE_ALT.create(paneBlock, texturemapping, blockModels.modelOutput);
        Identifier noSide = ModelTemplates.STAINED_GLASS_PANE_NOSIDE.create(paneBlock, texturemapping, blockModels.modelOutput);
        Identifier noSideAlt = ModelTemplates.STAINED_GLASS_PANE_NOSIDE_ALT.create(paneBlock, texturemapping, blockModels.modelOutput);
        Item item = paneBlock.asItem();
        blockModels.registerSimpleItemModel(item, blockModels.createFlatItemModelWithBlockTexture(item, glassBlock));
        blockModels.blockStateOutput
                .accept(
                        MultiPartGenerator.multiPart(paneBlock)
                                .with(plainVariant(post))
                                .with(condition().term(BlockStateProperties.NORTH, true), plainVariant(side))
                                .with(condition().term(BlockStateProperties.EAST, true),
                                        plainVariant(side).with(Y_ROT_90)
                                )
                                .with(condition().term(BlockStateProperties.SOUTH, true), plainVariant(sideAlt))
                                .with(
                                        condition().term(BlockStateProperties.WEST, true),
                                        plainVariant(sideAlt).with(Y_ROT_90)
                                )
                                .with(condition().term(BlockStateProperties.NORTH, false), plainVariant(noSide))
                                .with(condition().term(BlockStateProperties.EAST, false), plainVariant(noSideAlt))
                                .with(
                                        condition().term(BlockStateProperties.SOUTH, false),
                                        plainVariant(noSideAlt).with(Y_ROT_90)
                                )
                                .with(
                                        condition().term(BlockStateProperties.WEST, false),
                                        plainVariant(noSide).with(Y_ROT_270)
                                )
                );
    }

    public void createPumpkins(BlockModelGenerators blockModels) {
        TextureMapping texturemapping = TextureMapping.column(Blocks.PUMPKIN);
        blockModels.createPumpkinVariant(ModBlocks.SOUL_O_LANTERN.get(), texturemapping);
        blockModels.createPumpkinVariant(ModBlocks.REDSTONE_O_LANTERN.get(), texturemapping);
        blockModels.createPumpkinVariant(ModBlocks.COPPER_O_LANTERN.get(), texturemapping);
        blockModels.createPumpkinVariant(ModBlocks.ENDER_O_LANTERN.get(), texturemapping);
    }

    public void createFire(Block fireBlock, BlockModelGenerators blockModels) {
        MultiVariant floorFireModels = blockModels.createFloorFireModels(fireBlock);
        MultiVariant sideFireModels = blockModels.createSideFireModels(fireBlock);
        blockModels.blockStateOutput
                .accept(
                        MultiPartGenerator.multiPart(fireBlock)
                                .with(floorFireModels)
                                .with(sideFireModels)
                                .with(sideFireModels.with(Y_ROT_90))
                                .with(sideFireModels.with(Y_ROT_180))
                                .with(sideFireModels.with(Y_ROT_270))
                );
    }

    public void createRedStoneLantern(Block lanternBlock, BlockModelGenerators blockModels) {
        ModelTemplate lanternTemplate = ModelTemplates.LANTERN;
        ModelTemplate hangingTemplate = ModelTemplates.HANGING_LANTERN;
        Identifier lantern = TexturedModel.LANTERN.create(lanternBlock, blockModels.modelOutput);
        Identifier hangingLantern = TexturedModel.HANGING_LANTERN.create(lanternBlock, blockModels.modelOutput);
        Identifier lanternOff = blockModels.createSuffixedVariant(lanternBlock, "_off", lanternTemplate,
                location -> new TextureMapping().put(TextureSlot.LANTERN, new Material(Identifier.parse("extension:block/redstone_lantern_off"))));
        Identifier hangingLanternOff = blockModels.createSuffixedVariant(lanternBlock, "_off", hangingTemplate,
                location -> new TextureMapping().put(TextureSlot.LANTERN, new Material(Identifier.parse("extension:block/redstone_lantern_off"))));
        blockModels.registerSimpleFlatItemModel(lanternBlock.asItem());
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(lanternBlock)
                                .with(PropertyDispatch.initial(BlockStateProperties.HANGING, BlockStateProperties.LIT)
                                        .select(false, false, plainVariant(lanternOff))
                                        .select(false, true, plainVariant(lantern))
                                        .select(true, false, plainVariant(hangingLanternOff))
                                        .select(true, true, plainVariant(hangingLantern))
                                )
                );
    }

    private void createCauldrons(BlockModelGenerators blockModels) {
        blockModels.blockStateOutput
                .accept(
                        createSimpleBlock(
                                ModBlocks.MILK_CAULDRON.get(),
                                plainVariant(
                                        ModelTemplates.CAULDRON_FULL
                                                .create(ModBlocks.MILK_CAULDRON.get(), TextureMapping.cauldron(new Material(Identifier.fromNamespaceAndPath("neoforge", "block/milk_still"))), blockModels.modelOutput)
                                )
                        )
                );
        Identifier potionLevel1 = CAULDRON_CONTENT_LEVEL1
                .create(Extension.asResource("cauldron_potion_level1").withPrefix("block/"),
                        new TextureMapping().put(TextureSlot.CONTENT, TextureMapping.getBlockTexture(Blocks.WATER, "_still")),
                        blockModels.modelOutput);
        Identifier potionLevel2 = CAULDRON_CONTENT_LEVEL2
                .create(Extension.asResource("cauldron_potion_level2").withPrefix("block/"),
                        new TextureMapping().put(TextureSlot.CONTENT, TextureMapping.getBlockTexture(Blocks.WATER, "_still")),
                        blockModels.modelOutput);
        Identifier potionLevel3 = CAULDRON_CONTENT_LEVEL3
                .create(Extension.asResource("cauldron_potion_level3").withPrefix("block/"),
                        new TextureMapping().put(TextureSlot.CONTENT, TextureMapping.getBlockTexture(Blocks.WATER, "_still")),
                        blockModels.modelOutput);
        Identifier potionFull = CAULDRON_CONTENT_FULL
                .create(Extension.asResource("cauldron_potion_full").withPrefix("block/"),
                        new TextureMapping().put(TextureSlot.CONTENT, TextureMapping.getBlockTexture(Blocks.WATER, "_still")),
                        blockModels.modelOutput);
        Identifier cauldron = ModelLocationUtils.getModelLocation(Blocks.CAULDRON);

        blockModels.createNonTemplateModelBlock(ModBlocks.POTION_CAULDRON.get(), Blocks.CAULDRON);

        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(Blocks.WATER_CAULDRON)
                                .with(
                                        PropertyDispatch.initial(LayeredCauldronBlock.LEVEL)
                                                .select(1, createLayeredCauldron(cauldron, potionLevel2))
                                                .select(2, createLayeredCauldron(cauldron, potionLevel3))
                                                .select(3, createLayeredCauldron(cauldron, potionFull))
                                )
                );
    }

    public static MultiVariant createLayeredCauldron(Identifier contentLevel, Identifier emptyCauldron) {
        CompositeBlockStateModelBuilder compositeBlockStateModelBuilder = new CompositeBlockStateModelBuilder();
        compositeBlockStateModelBuilder.addPartModel(new SingleVariant.Unbaked(plainModel(emptyCauldron)));
        compositeBlockStateModelBuilder.addPartModel(new SingleVariant.Unbaked(plainModel(contentLevel)));
        return MultiVariant.of(compositeBlockStateModelBuilder);
    }

    public class ModBlockFamilyProvider extends BlockModelGenerators.BlockFamilyProvider {
        private final BlockModelGenerators blockModels;
        public ModBlockFamilyProvider(TextureMapping mapping, BlockModelGenerators blockModels) {
            blockModels.super(mapping); // https://coderanch.com/t/588820/java/Extend-class-code-top-level https://codemia.io/knowledge-hub/path/is_not_an_enclosing_class_java
            this.blockModels = blockModels;
        }

        @Override
        public BlockModelGenerators.BlockFamilyProvider fullBlockVariant(Block block) {
            TexturedModel texturedmodel = ModModelProvider.this.texturedModels.getOrDefault(block, TexturedModel.CUBE.get(block));
            Identifier identifier = texturedmodel.create(block, blockModels.modelOutput);
            blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, plainVariant(identifier)));
            return this;
        }
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return super.getKnownBlocks().filter(holder -> !(holder.value() instanceof EnhancedIronBarsBlock));
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return super.getKnownItems()
                .filter(holder -> !(holder.value() instanceof BlockItem item && item.getBlock() instanceof EnhancedIronBarsBlock));
    }
}
