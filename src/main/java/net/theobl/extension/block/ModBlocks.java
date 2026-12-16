package net.theobl.extension.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Util;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.component.Bees;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.extension.Extension;
import net.theobl.extension.ModEnumProxy;
import net.theobl.extension.fluid.ModFluids;
import net.theobl.extension.item.ModItems;
import net.theobl.extension.particles.ModParticleTypes;
import net.theobl.extension.util.ModUtil;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;

public class ModBlocks {
    // Create a Deferred Register to hold Blocks which will all be registered under the "extension" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Extension.MODID);

    private static final List<Block> PLANKS = BuiltInRegistries.BLOCK.stream().filter(block -> ModUtil.name(block).endsWith("planks")).toList();

    public static final DeferredBlock<Block> TEST = registerBlock("polished_iron_bars", EnhancedIronBarsBlock::new, BlockBehaviour.Properties::of);

    // Creates a new Block with the id "extension:stone_wall", combining the namespace and path
    public static final DeferredBlock<Block> STONE_WALL = registerWall("stone_wall", () -> Blocks.STONE);
    public static final DeferredBlock<Block> POLISHED_GRANITE_WALL = registerWall("polished_granite_wall", () -> Blocks.POLISHED_GRANITE);
    public static final DeferredBlock<Block> POLISHED_DIORITE_WALL = registerWall("polished_diorite_wall",() -> Blocks.POLISHED_DIORITE);
    public static final DeferredBlock<Block> POLISHED_ANDESITE_WALL = registerWall("polished_andesite_wall", () -> Blocks.POLISHED_ANDESITE);
    public static final DeferredBlock<Block> PRISMARINE_BRICK_WALL = registerWall("prismarine_brick_wall", () -> Blocks.PRISMARINE);
    public static final DeferredBlock<Block> DARK_PRISMARINE_WALL = registerWall("dark_prismarine_wall", () -> Blocks.DARK_PRISMARINE);
    public static final DeferredBlock<Block> PURPUR_WALL = registerWall("purpur_wall", () -> Blocks.PURPUR_BLOCK);
    public static final DeferredBlock<Block> QUARTZ_WALL = registerWall("quartz_wall", () -> Blocks.QUARTZ_BLOCK);

    public  static final DeferredBlock<Block> BAMBOO_WOOD = registerBlock("bamboo_wood",
            RotatedPillarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_BLOCK),
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));

    public static final DeferredBlock<Block> CHISELED_BRICKS = registerBlock("chiseled_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS));

    public static final DeferredBlock<Block> CHISELED_MUD_BRICKS = registerBlock("chiseled_mud_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MUD_BRICKS));
    public static final DeferredBlock<Block> POLISHED_PACKED_MUD = registerBlock("polished_packed_mud",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD));
    public static final DeferredBlock<Block> POLISHED_PACKED_MUD_STAIRS = registerStair("polished_packed_mud_stairs", POLISHED_PACKED_MUD);
    public static final DeferredBlock<Block> POLISHED_PACKED_MUD_SLAB = registerSlab("polished_packed_mud_slab", POLISHED_PACKED_MUD);
    public static final DeferredBlock<Block> POLISHED_PACKED_MUD_WALL = registerWall("polished_packed_mud_wall", POLISHED_PACKED_MUD);

    public static final DeferredBlock<Block> CHISELED_PRISMARINE = registerBlock("chiseled_prismarine",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE_BRICKS));
    public static final DeferredBlock<Block> POLISHED_PRISMARINE = registerBlock("polished_prismarine",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD));
    public static final DeferredBlock<Block> POLISHED_PRISMARINE_STAIRS = registerStair("polished_prismarine_stairs", POLISHED_PRISMARINE);
    public static final DeferredBlock<Block> POLISHED_PRISMARINE_SLAB = registerSlab("polished_prismarine_slab", POLISHED_PRISMARINE);
    public static final DeferredBlock<Block> POLISHED_PRISMARINE_WALL = registerWall("polished_prismarine_wall", POLISHED_PRISMARINE);

    public static final DeferredBlock<Block> CHISELED_END_STONE_BRICKS = registerBlock("chiseled_end_stone_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.END_STONE_BRICKS));
    public static final DeferredBlock<Block> POLISHED_END_STONE = registerBlock("polished_end_stone",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.END_STONE));
    public static final DeferredBlock<Block> POLISHED_END_STONE_STAIRS = registerStair("polished_end_stone_stairs", POLISHED_END_STONE);
    public static final DeferredBlock<Block> POLISHED_END_STONE_SLAB = registerSlab("polished_end_stone_slab", POLISHED_END_STONE);
    public static final DeferredBlock<Block> POLISHED_END_STONE_WALL = registerWall("polished_end_stone_wall", POLISHED_END_STONE);

    public static final DeferredBlock<Block> TUFF_PILLAR = registerBlock(
            "tuff_pillar",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF)
    );

    public static final DeferredBlock<Block> TINTED_GLASS_PANE = registerBlock("tinted_glass_pane",
            IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.gray()));

    public static final DeferredBlock<Block> SMOOTH_STONE_STAIRS = registerStair("smooth_stone_stairs", Blocks.SMOOTH_STONE);
    public static final DeferredBlock<Block> NETHERITE_STAIRS = registerBlock("netherite_stairs",
            properties -> new StairBlock(Blocks.NETHERITE_BLOCK.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK),
            () -> new Item.Properties().fireResistant());

    public static final DeferredBlock<Block> POLISHED_STONE = registerBlock("polished_stone",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));
    public static final DeferredBlock<Block> POLISHED_STONE_STAIRS = registerStair("polished_stone_stairs", POLISHED_STONE);
    public static final DeferredBlock<Block> POLISHED_STONE_SLAB = registerSlab("polished_stone_slab", POLISHED_STONE);
    public static final DeferredBlock<Block> POLISHED_STONE_WALL = registerWall("polished_stone_wall", POLISHED_STONE);

    public static final DeferredBlock<Block> CHISELED_GRANITE = registerBlock("chiseled_granite",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.GRANITE));
    public static final DeferredBlock<Block> GRANITE_BRICKS = registerBlock("granite_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.GRANITE));
    public static final DeferredBlock<Block> GRANITE_BRICK_STAIRS = registerStair("granite_brick_stairs", GRANITE_BRICKS);
    public static final DeferredBlock<Block> GRANITE_BRICK_SLAB = registerSlab("granite_brick_slab", GRANITE_BRICKS);
    public static final DeferredBlock<Block> GRANITE_BRICK_WALL = registerWall("granite_brick_wall", GRANITE_BRICKS);

    public static final DeferredBlock<Block> CHISELED_DIORITE = registerBlock("chiseled_diorite",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DIORITE));
    public static final DeferredBlock<Block> DIORITE_BRICKS = registerBlock("diorite_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DIORITE));
    public static final DeferredBlock<Block> DIORITE_BRICK_STAIRS = registerStair("diorite_brick_stairs", DIORITE_BRICKS);
    public static final DeferredBlock<Block> DIORITE_BRICK_SLAB = registerSlab("diorite_brick_slab", DIORITE_BRICKS);
    public static final DeferredBlock<Block> DIORITE_BRICK_WALL = registerWall("diorite_brick_wall", DIORITE_BRICKS);

    public static final DeferredBlock<Block> CHISELED_ANDESITE = registerBlock("chiseled_andesite",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_BRICKS = registerBlock("andesite_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_BRICK_STAIRS = registerStair("andesite_brick_stairs", ANDESITE_BRICKS);
    public static final DeferredBlock<Block> ANDESITE_BRICK_SLAB = registerSlab("andesite_brick_slab", ANDESITE_BRICKS);
    public static final DeferredBlock<Block> ANDESITE_BRICK_WALL = registerWall("andesite_brick_wall", ANDESITE_BRICKS);

    public static final DeferredBlock<Block> MOSSY_DEEPSLATE_BRICKS = registerBlock("mossy_deepslate_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS));
    public static final DeferredBlock<Block> MOSSY_DEEPSLATE_BRICK_STAIRS = registerStair("mossy_deepslate_brick_stairs", MOSSY_DEEPSLATE_BRICKS);
    public static final DeferredBlock<Block> MOSSY_DEEPSLATE_BRICK_SLAB = registerSlab("mossy_deepslate_brick_slab", MOSSY_DEEPSLATE_BRICKS);
    public static final DeferredBlock<Block> MOSSY_DEEPSLATE_BRICK_WALL = registerWall("mossy_deepslate_brick_wall", MOSSY_DEEPSLATE_BRICKS);

    public static final DeferredBlock<Block> MOSSY_COBBLED_DEEPSLATE = registerBlock("mossy_cobbled_deepslate",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE));
    public static final DeferredBlock<Block> MOSSY_COBBLED_DEEPSLATE_STAIRS = registerStair("mossy_cobbled_deepslate_stairs", MOSSY_COBBLED_DEEPSLATE);
    public static final DeferredBlock<Block> MOSSY_COBBLED_DEEPSLATE_SLAB = registerSlab("mossy_cobbled_deepslate_slab", MOSSY_COBBLED_DEEPSLATE);
    public static final DeferredBlock<Block> MOSSY_COBBLED_DEEPSLATE_WALL = registerWall("mossy_cobbled_deepslate_wall", MOSSY_COBBLED_DEEPSLATE);

    public static final DeferredBlock<Block> SMOOTH_BASALT_STAIRS = registerStair("smooth_basalt_stairs", Blocks.SMOOTH_BASALT);
    public static final DeferredBlock<Block> SMOOTH_BASALT_SLAB = registerSlab("smooth_basalt_slab", () -> Blocks.SMOOTH_BASALT);

    public static final DeferredBlock<Block> QUARTZ_BRICK_STAIRS = registerStair("quartz_brick_stairs", Blocks.QUARTZ_BRICKS);
    public static final DeferredBlock<Block> QUARTZ_BRICK_SLAB = registerSlab("quartz_brick_slab", () -> Blocks.QUARTZ_BRICKS);
    public static final DeferredBlock<Block> QUARTZ_BRICK_WALL = registerWall("quartz_brick_wall", () -> Blocks.QUARTZ_BRICKS);


    public static final DeferredBlock<Block> NETHER_BRICK_TILES = registerBlock("nether_brick_tiles",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS));
    public static final DeferredBlock<Block> NETHER_BRICK_TILE_STAIRS = registerStair("nether_brick_tile_stairs", NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> NETHER_BRICK_TILE_SLAB = registerSlab("nether_brick_tile_slab", NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> NETHER_BRICK_TILE_WALL = registerWall("nether_brick_tile_wall", NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> NETHER_BRICK_PILLAR = registerBlock(
            "nether_brick_pillar",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS)
    );

    public static final DeferredBlock<Block> CRACKED_RED_NETHER_BRICKS = registerBlock("cracked_red_nether_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS));
    public static final DeferredBlock<Block> RED_NETHER_BRICK_FENCE = registerBlock("red_nether_brick_fence",
            FenceBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICK_FENCE));
    public static final DeferredBlock<Block> CHISELED_RED_NETHER_BRICKS = registerBlock("chiseled_red_nether_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS));
    public static final DeferredBlock<Block> RED_NETHER_BRICK_TILES = registerBlock("red_nether_brick_tiles",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS));
    public static final DeferredBlock<Block> RED_NETHER_BRICK_TILE_STAIRS = registerStair("red_nether_brick_tile_stairs", RED_NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> RED_NETHER_BRICK_TILE_SLAB = registerSlab("red_nether_brick_tile_slab", RED_NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> RED_NETHER_BRICK_TILE_WALL = registerWall("red_nether_brick_tile_wall", RED_NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> RED_NETHER_BRICK_PILLAR = registerBlock(
            "red_nether_brick_pillar",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS)
    );

    public static final DeferredBlock<Block> BLUE_NETHER_WART = BLOCKS.registerBlock("blue_nether_wart",
            BlueNetherWartBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_WART).mapColor(MapColor.WARPED_WART_BLOCK));

    public static final DeferredBlock<Block> BLUE_NETHER_BRICKS = registerBlock("blue_nether_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS));
    public static final DeferredBlock<Block> CRACKED_BLUE_NETHER_BRICKS = registerBlock("cracked_blue_nether_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRACKED_NETHER_BRICKS));
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_STAIRS = registerStair("blue_nether_brick_stairs", BLUE_NETHER_BRICKS);
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_SLAB = registerSlab("blue_nether_brick_slab", BLUE_NETHER_BRICKS);
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_WALL = registerWall("blue_nether_brick_wall", BLUE_NETHER_BRICKS);
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_FENCE = registerBlock("blue_nether_brick_fence",
            FenceBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICK_FENCE));
    public static final DeferredBlock<Block> CHISELED_BLUE_NETHER_BRICKS = registerBlock("chiseled_blue_nether_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_NETHER_BRICKS));
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_TILES = registerBlock("blue_nether_brick_tiles",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS));
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_TILE_STAIRS = registerStair("blue_nether_brick_tile_stairs", BLUE_NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_TILE_SLAB = registerSlab("blue_nether_brick_tile_slab", BLUE_NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_TILE_WALL = registerWall("blue_nether_brick_tile_wall", BLUE_NETHER_BRICK_TILES);
    public static final DeferredBlock<Block> BLUE_NETHER_BRICK_PILLAR = registerBlock(
            "blue_nether_brick_pillar",
            RotatedPillarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(BLUE_NETHER_BRICKS.get())
    );

    public static final DeferredBlock<Block> SOUL_SANDSTONE = registerBlock("soul_sandstone",
            Block::new, soulSandstoneProperties());
    public static final DeferredBlock<Block> SOUL_SANDSTONE_STAIRS = registerStair("soul_sandstone_stairs", SOUL_SANDSTONE);
    public static final DeferredBlock<Block> SOUL_SANDSTONE_SLAB = registerSlab("soul_sandstone_slab", SOUL_SANDSTONE);
    public static final DeferredBlock<Block> SOUL_SANDSTONE_WALL = registerWall("soul_sandstone_wall", SOUL_SANDSTONE);
    public static final DeferredBlock<Block> CHISELED_SOUL_SANDSTONE = registerBlock("chiseled_soul_sandstone",
            Block::new, soulSandstoneProperties());
    public static final DeferredBlock<Block> SMOOTH_SOUL_SANDSTONE = registerBlock("smooth_soul_sandstone",
            Block::new, soulSandstoneProperties());
    public static final DeferredBlock<Block> SMOOTH_SOUL_SANDSTONE_STAIRS = registerStair("smooth_soul_sandstone_stairs", SMOOTH_SOUL_SANDSTONE);
    public static final DeferredBlock<Block> SMOOTH_SOUL_SANDSTONE_SLAB = registerSlab("smooth_soul_sandstone_slab", SMOOTH_SOUL_SANDSTONE);
    public static final DeferredBlock<Block> CUT_SOUL_SANDSTONE = registerBlock("cut_soul_sandstone",
            Block::new, soulSandstoneProperties());
    public static final DeferredBlock<Block> CUT_SOUL_SANDSTONE_SLAB = registerSlab("cut_soul_sandstone_slab", CUT_SOUL_SANDSTONE);

    public static final DeferredBlock<Block> SOUL_O_LANTERN = registerBlock("soul_o_lantern",
            CarvedPumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.JACK_O_LANTERN).lightLevel(s -> 10));
    public static final DeferredBlock<Block> REDSTONE_O_LANTERN = registerBlock("redstone_o_lantern",
            RedstoneCarvedPumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.JACK_O_LANTERN).lightLevel(s -> 7));
    public static final DeferredBlock<Block> COPPER_O_LANTERN = registerBlock("copper_o_lantern",
            CarvedPumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.JACK_O_LANTERN).lightLevel(s -> 15));
    public static final DeferredBlock<Block> ENDER_O_LANTERN = registerBlock("ender_o_lantern",
            CarvedPumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.JACK_O_LANTERN).lightLevel(s -> 15));

    public static final DeferredBlock<Block> ENDER_TORCH = BLOCKS.registerBlock(
            "ender_torch",
            p -> new TorchBlock(ModParticleTypes.ENDER_FIRE_FLAME.get(), p),
            () -> BlockBehaviour.Properties.of().noCollision().instabreak().lightLevel(_ -> 14).sound(BlockSoundSets.WOOD).pushReaction(PushReaction.POPPED)
    );
    public static final DeferredBlock<Block> ENDER_WALL_TORCH = BLOCKS.registerBlock(
            "ender_wall_torch",
            p -> new WallTorchBlock(ModParticleTypes.ENDER_FIRE_FLAME.get(), p),
            () -> BlockBehaviour.Properties.of()
                    .overrideLootTable(ENDER_TORCH.get().getLootTable())
                    .overrideDescription(ENDER_TORCH.get().getDescriptionId())
                    .noCollision()
                    .instabreak()
                    .lightLevel(_ -> 14)
                    .sound(BlockSoundSets.WOOD)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<Block> REDSTONE_LANTERN = registerBlock("redstone_lantern",
            RedstoneLanternBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel(litBlockEmission(7)));
    public static final DeferredBlock<Block> ENDER_LANTERN = registerBlock("ender_lantern",
            LanternBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel(state -> 15));


    public static final DeferredBlock<Block> REDSTONE_CAMPFIRE = registerBlock("redstone_campfire",
            properties -> new RedstoneCampfireBlock(false, 1, properties),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE).lightLevel(litBlockEmission(7)));
    public static final DeferredBlock<Block> COPPER_CAMPFIRE = registerBlock("copper_campfire",
            properties -> new CampfireBlock(false, 1, properties),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE).lightLevel(litBlockEmission(15)));
    public static final DeferredBlock<Block> ENDER_CAMPFIRE = registerBlock("ender_campfire",
            properties -> new CampfireBlock(false, 1, properties),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE).lightLevel(litBlockEmission(15)));

    public static final DeferredBlock<Block> COPPER_FIRE = BLOCKS.registerBlock("copper_fire",
            CopperFireBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FIRE).mapColor(MapColor.COLOR_LIGHT_GREEN));
    public static final DeferredBlock<Block> REDSTONE_FIRE = BLOCKS.registerBlock("redstone_fire",
            RedstoneFireBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FIRE));
    public static final DeferredBlock<Block> ENDER_FIRE = BLOCKS.registerBlock("ender_fire",
            EnderFireBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FIRE));

    public static final DeferredBlock<Block> CERULEAN_FROGLIGHT = registerBlock(
            "cerulean_froglight",
            RotatedPillarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT).mapColor(MapColor.COLOR_CYAN)
    );
    public static final DeferredBlock<Block> CARMINE_FROGLIGHT = registerBlock(
            "carmine_froglight",
            RotatedPillarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT).mapColor(MapColor.COLOR_RED)
    );

    public static final DeferredBlock<Block> MILK_CAULDRON = BLOCKS.registerBlock("milk_cauldron",
            MilkCauldronBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
    public static final DeferredBlock<PotionCauldronBlock> POTION_CAULDRON = BLOCKS.registerBlock(
            "potion_cauldron",
        p -> new PotionCauldronBlock(ExtendedCauldronInteraction.POTION, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
    );

    public static final Map<WoodType, DeferredBlock<Block>> CRAFTING_TABLES = registerVanillaBlockVariants(
            "crafting_table",
            CraftingTableBlock::new,
            Blocks.CRAFTING_TABLE, WoodType.OAK,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> CARTOGRAPHY_TABLES = registerVanillaBlockVariants(
            "cartography_table",
            CartographyTableBlock::new,
            Blocks.CARTOGRAPHY_TABLE, WoodType.DARK_OAK,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> FLETCHING_TABLES = registerVanillaBlockVariants(
            "fletching_table",
            FletchingTableBlock::new,
            Blocks.FLETCHING_TABLE, WoodType.BIRCH,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> BEEHIVES = registerVanillaBlockVariants(
            "beehive",
            BeehiveBlock::new,
            Blocks.BEEHIVE, WoodType.OAK,
            () -> new Item.Properties()
                    .component(DataComponents.BEES, Bees.EMPTY)
                    .component(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(BeehiveBlock.HONEY_LEVEL, 0))
    );
    public static final Map<WoodType, DeferredBlock<Block>> BOOKSHELVES = registerVanillaBlockVariants(
            "bookshelf",
            Block::new,
            Blocks.BOOKSHELF, WoodType.OAK,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> CHISELED_BOOKSHELVES = registerVanillaBlockVariants(
            "chiseled_bookshelf",
            p -> new ChiseledBookShelfBlock(p.sound(BlockSoundSets.CHISELED_BOOKSHELF)),
            Blocks.CHISELED_BOOKSHELF, WoodType.OAK,
            () -> new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> LECTERNS = registerVanillaBlockVariants(
            "lectern",
            LecternBlock::new,
            Blocks.LECTERN, WoodType.OAK,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> BARRELS = registerVanillaBlockVariants(
            "barrel",
            BarrelBlock::new,
            Blocks.BARREL, WoodType.SPRUCE,
            () -> new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
    );
    public static final Map<WoodType, DeferredBlock<Block>> CRAFTERS = registerVanillaBlockVariants(
            "crafter",
            CrafterBlock::new,
            Blocks.CRAFTER, WoodType.OAK,
            () -> new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
    );
    public static final DeferredBlock<Block> CRYING_ENCHANTING_TABLE = registerBlock(
            "crying_enchanting_table",
            EnchantingTableBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ENCHANTING_TABLE)
    );
    public static final DeferredBlock<Block> RED_POPLAR_SAPLING = registerBlock(
            "red_poplar_sapling",
            p -> new SaplingBlock(ModTreeGrower.RED_POPLAR, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_SAPLING),
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW).cookingFuel(ContextIntProviders.COOKING_TIME_DRY_PLANTS)
    );
    public static final DeferredBlock<Block> ORANGE_POPLAR_SAPLING = registerBlock(
            "orange_poplar_sapling",
            p -> new SaplingBlock(ModTreeGrower.ORANGE_POPLAR, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_SAPLING),
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW).cookingFuel(ContextIntProviders.COOKING_TIME_DRY_PLANTS)
    );
    public static final DeferredBlock<Block> YELLOW_POPLAR_SAPLING = registerBlock(
            "yellow_poplar_sapling",
            p -> new SaplingBlock(ModTreeGrower.YELLOW_POPLAR, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_SAPLING),
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW).cookingFuel(ContextIntProviders.COOKING_TIME_DRY_PLANTS)
    );
    public static final DeferredBlock<Block> ORANGE_SHRUB = registerBlock(
            "orange_shrub",
            BushBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SHRUB),
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> YELLOW_SHRUB = registerBlock(
            "yellow_shrub",
            BushBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SHRUB),
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> POTTED_RED_POPLAR_SAPLING = BLOCKS.registerBlock(
            "potted_red_poplar_sapling",
            p -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, RED_POPLAR_SAPLING, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_SAPLING)
    );
    public static final DeferredBlock<Block> POTTED_ORANGE_POPLAR_SAPLING = BLOCKS.registerBlock(
            "potted_orange_poplar_sapling",
            p -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ORANGE_POPLAR_SAPLING, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_SAPLING)
    );
    public static final DeferredBlock<Block> POTTED_YELLOW_POPLAR_SAPLING = BLOCKS.registerBlock(
            "potted_yellow_poplar_sapling",
            p -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, YELLOW_POPLAR_SAPLING, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_SAPLING)
    );
    public static final DeferredBlock<LiquidBlock> BEETROOT_SOUP = BLOCKS.registerBlock(
            "beetroot_soup",
            p -> new LiquidBlock(ModFluids.BEETROOT_SOUP.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.TERRACOTTA_RED)
    );
    public static final DeferredBlock<LiquidBlock> MUSHROOM_STEW = BLOCKS.registerBlock(
            "mushroom_stew",
            p -> new LiquidBlock(ModFluids.MUSHROOM_STEW.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.TERRACOTTA_WHITE)
    );
    public static final DeferredBlock<Block> BEETROOT_SOUP_CAULDRON = BLOCKS.registerBlock(
            "beetroot_soup_cauldron",
            p -> new FourLayeredCauldronBlock(p, ExtendedCauldronInteraction.BEETROOT_SOUP),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
    );
    public static final DeferredBlock<Block> MUSHROOM_STEW_CAULDRON = BLOCKS.registerBlock(
            "mushroom_stew_cauldron",
            p -> new FourLayeredCauldronBlock(p, ExtendedCauldronInteraction.MUSHROOM_STEW),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
    );
    public static final DeferredBlock<Block> WOODEN_LOG = registerBlock(
            "wooden_log",
            RotatedPillarBlock::new,
            () -> Blocks.logProperties(MapColor.WOOD, MapColor.WOOD, BlockSoundSets.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_WOOD = registerBlock(
            "wooden_wood",
            RotatedPillarBlock::new,
            () -> Blocks.logProperties(MapColor.WOOD, MapColor.WOOD, BlockSoundSets.WOOD)
    );
    public static final DeferredBlock<Block> STRIPPED_WOODEN_LOG = registerBlock(
            "stripped_wooden_log",
            RotatedPillarBlock::new,
            () -> Blocks.logProperties(MapColor.WOOD, MapColor.WOOD, BlockSoundSets.WOOD)
    );
    public static final DeferredBlock<Block> STRIPPED_WOODEN_WOOD = registerBlock(
            "stripped_wooden_wood",
            RotatedPillarBlock::new,
            () -> Blocks.logProperties(MapColor.WOOD, MapColor.WOOD, BlockSoundSets.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_PLANKS = registerBlock(
            "wooden_planks",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_STAIRS = registerStair("wooden_stairs", WOODEN_PLANKS);
    public static final DeferredBlock<Block> WOODEN_SLAB = registerSlab("wooden_slab", WOODEN_PLANKS);
    public static final DeferredBlock<Block> WOODEN_FENCE = registerBlock("wooden_fence", FenceBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(WOODEN_PLANKS.get()));
    public static final DeferredBlock<Block> WOODEN_FENCE_GATE = registerBlock(
            "wooden_fence_gate",
            p -> new FenceGateBlock(ModWoodType.WOODEN, p),
            () -> BlockBehaviour.Properties.ofFullCopy(WOODEN_PLANKS.get())
    );
    public static final DeferredBlock<Block> WOODEN_DOOR = registerBlock(
            "wooden_door",
            p -> new DoorBlock(ModWoodType.WOODEN.setType(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_TRAPDOOR = registerBlock(
            "wooden_trapdoor",
            p -> new TrapDoorBlock(ModWoodType.WOODEN.setType(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_PRESSURE_PLATE = registerBlock(
            "wooden_pressure_plate",
            p -> new PressurePlateBlock(ModWoodType.WOODEN.setType(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_BUTTON = registerBlock(
            "wooden_button",
            p -> new ButtonBlock(ModWoodType.WOODEN.setType(), 30, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_SHELF = registerBlock(
            "wooden_shelf",
            ShelfBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SHELF).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_SIGN = BLOCKS.registerBlock(
            "wooden_sign",
            p -> new StandingSignBlock(ModWoodType.WOODEN, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_WALL_SIGN = BLOCKS.registerBlock(
            "wooden_wall_sign",
            p -> new WallSignBlock(ModWoodType.WOODEN, p),
            () -> wallVariant(WOODEN_SIGN, true)
    );
    static { ModItems.ITEMS.registerItem("wooden_sign", p -> new StandingAndWallBlockItem(WOODEN_SIGN.get(), WOODEN_WALL_SIGN.get(), Direction.DOWN, p), Item.Properties::useBlockDescriptionPrefix); }
    public static final DeferredBlock<Block> WOODEN_HANGING_SIGN = BLOCKS.registerBlock(
            "wooden_hanging_sign",
            p -> new CeilingHangingSignBlock(ModWoodType.WOODEN, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(MapColor.WOOD)
    );
    public static final DeferredBlock<Block> WOODEN_WALL_HANGING_SIGN = BLOCKS.registerBlock(
            "wooden_wall_hanging_sign",
            p -> new WallHangingSignBlock(ModWoodType.WOODEN, p),
            () -> wallVariant(WOODEN_HANGING_SIGN, true)
    );
    static { ModItems.ITEMS.registerItem("wooden_hanging_sign", p -> new HangingSignItem(WOODEN_HANGING_SIGN.get(), WOODEN_WALL_HANGING_SIGN.get(), p), Item.Properties::useBlockDescriptionPrefix); }
    public static final DeferredBlock<Block> POTATO_FRUIT = registerBlock(
            "potato_fruit",
            Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(1.0F)
                    .sound(BlockSoundSets.NETHER_WOOD)
                    .pushReaction(PushReaction.POPPED)
                    .lightLevel(blockstate -> 15),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> POTATO_PEDICULE = registerBlock(
            "potato_pedicule",
            ChainBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.2F)
                    .sound(BlockSoundSets.NETHER_WOOD)
                    .pushReaction(PushReaction.POPPED),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> POTATO_SPROUTS = registerBlock(
            "potato_sprouts",
            p -> new SaplingBlock(ModTreeGrower.POTATO, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .sound(BlockSoundSets.NETHER_SPROUTS)
                    .noOcclusion()
                    .randomTicks()
                    .instabreak()
                    .dynamicShape()
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> POTTED_POTATO_SPROUTS = BLOCKS.registerBlock(
            "potted_potato_sprouts",
            p -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, POTATO_SPROUTS, p),
            p -> p.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
    );
    public static final DeferredBlock<Block> POTATO_LEAVES = registerBlock(
            "potato_leaves",
            p -> new TintedParticleLeavesBlock(0.01F, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.2F)
                    .randomTicks()
                    .sound(BlockSoundSets.GRASS)
                    .noOcclusion()
                    .isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating(ModBlocks::never)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
                    .isRedstoneConductor(ModBlocks::never),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> POTATO_STEM = registerBlock(
            "potato_stem",
            RotatedPillarBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.EMERALD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(BlockSoundSets.STEM),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final DeferredBlock<Block> POTATO_HYPHAE = registerBlock(
            "potato_hyphae",
            RotatedPillarBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.EMERALD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(BlockSoundSets.STEM),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_PLANKS = registerBlock(
            "potato_planks",
            Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.EMERALD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(BlockSoundSets.NETHER_WOOD),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_STAIRS = registerBlock(
            "potato_stairs",
            p -> new StairBlock(POTATO_PLANKS.get().defaultBlockState(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(POTATO_PLANKS.get()),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_SLAB = registerBlock(
            "potato_slab",
            SlabBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(BlockSoundSets.NETHER_WOOD),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_FENCE = registerBlock(
            "potato_fence",
            FenceBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(BlockSoundSets.NETHER_WOOD),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_FENCE_GATE = registerBlock(
            "potato_fence_gate",
            p -> new FenceGateBlock(ModWoodType.POTATO, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_DOOR = registerBlock(
            "potato_door",
            p -> new DoorBlock(BlockSetType.CRIMSON, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(3.0F)
                    .noOcclusion()
                    .pushReaction(PushReaction.POPPED),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_TRAPDOOR = registerBlock(
            "potato_trapdoor",
            p -> new TrapDoorBlock(BlockSetType.CRIMSON, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(3.0F)
                    .noOcclusion()
                    .isValidSpawn(Blocks::never),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_PRESSURE_PLATE = registerBlock(
            "potato_pressure_plate",
            p -> new PressurePlateBlock(BlockSetType.CRIMSON, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(0.5F)
                    .pushReaction(PushReaction.POPPED),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_BUTTON = registerBlock(
            "potato_button",
            p -> new ButtonBlock(BlockSetType.CRIMSON, 30, p),
            () -> BlockBehaviour.Properties.of()
                    .noCollision()
                    .strength(0.5F)
                    .pushReaction(PushReaction.POPPED),
            () -> new Item.Properties().rarity(ModEnumProxy.POTATO_RARITY.getValue())
    );
    public static final DeferredBlock<Block> POTATO_SHELF = BLOCKS.registerBlock(
            "potato_shelf",
            ShelfBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(BlockSoundSets.SHELF)
                    .ignitedByLava()
                    .strength(2.0F, 3.0F)
    );
    public static final DeferredBlock<Block> POTATO_SIGN = BLOCKS.registerBlock(
            "potato_sign",
            p -> new StandingSignBlock(ModWoodType.POTATO, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .forceSolidOn()
                    .noCollision()
                    .strength(1.0F)
    );
    public static final DeferredBlock<Block> POTATO_WALL_SIGN = BLOCKS.registerBlock(
            "potato_wall_sign",
            p -> new WallSignBlock(ModWoodType.POTATO, p),
            () -> BlockBehaviour.Properties.of()
                    .overrideLootTable(POTATO_SIGN.get().getLootTable())
                    .overrideDescription(POTATO_SIGN.get().getDescriptionId())
                    .mapColor(POTATO_PLANKS.get().defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .forceSolidOn()
                    .noCollision()
                    .strength(1.0F)
    );
    public static final DeferredBlock<Block> POTATO_HANGING_SIGN = BLOCKS.registerBlock(
            "potato_hanging_sign",
            p -> new CeilingHangingSignBlock(ModWoodType.POTATO, p),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.EMERALD)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0F)
    );
    public static final DeferredBlock<Block> POTATO_WALL_HANGING_SIGN = BLOCKS.registerBlock(
            "potato_wall_hanging_sign",
            p-> new WallHangingSignBlock(ModWoodType.POTATO, p),
            () -> BlockBehaviour.Properties.of()
                    .overrideLootTable(POTATO_HANGING_SIGN.get().getLootTable())
                    .overrideDescription(POTATO_HANGING_SIGN.get().getDescriptionId())
                    .mapColor(MapColor.WOOD)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0F)
    );

    private static ToIntFunction<BlockState> litBlockEmission(int lightValue) {
        return state -> state.getValue(BlockStateProperties.LIT) ? lightValue : 0;
    }

    private static BlockBehaviour.Properties soulSandstoneProperties() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE).mapColor(MapColor.COLOR_BROWN);
    }

    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    @SafeVarargs
    private static  <T extends Block> Map<WoodType, DeferredBlock<T>> registerVanillaBlockVariants(String name, Function<BlockBehaviour.Properties, T> factory, Block vanillaBlock, WoodType vanillaBlockWoodType, Supplier<Item.Properties>... itemProperties) {
        return Util.make(
                new LinkedHashMap<>(),
                map -> WoodTypeCollection.TYPES.forEach(woodType -> {
                    if(!woodType.equals(vanillaBlockWoodType)) {
                        map.put(woodType, registerBlock(
                                woodType.name() + "_" + name,
                                factory,
                                BlockBehaviour.Properties.ofFullCopy(vanillaBlock)
                                        .mapColor(WoodTypeCollection.PLANKS.pick(woodType).defaultMapColor())
                                        .sound(woodType.blockSoundSet()),
                                itemProperties
                                )
                        );
                    }
                })
        );
    }

    private static BlockBehaviour.Properties wallVariant(DeferredBlock<?> standingBlock, boolean copyName) {
        BlockBehaviour.Properties wallProperties = BlockBehaviour.Properties.ofFullCopy(standingBlock.get()).overrideLootTable(standingBlock.get().getLootTable());
        if (copyName) {
            wallProperties = wallProperties.overrideDescription(standingBlock.get().getDescriptionId());
        }

        return wallProperties;
    }

    private static <T extends Block> DeferredBlock<Block> registerStair(String name, DeferredBlock<T> baseBlock) {
        return registerBlock(name, p -> new StairBlock(baseBlock.get().defaultBlockState(), p), () -> BlockBehaviour.Properties.ofFullCopy(baseBlock.get()));
    }

    private static DeferredBlock<Block> registerStair(String name, Block baseBlock) {
        return registerBlock(name, p -> new StairBlock(baseBlock.defaultBlockState(), p), BlockBehaviour.Properties.ofFullCopy(baseBlock));
    }

    private static <T extends Block> DeferredBlock<Block> registerSlab(String name, Supplier<T> base) {
        return registerBlock(name, SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(base.get()));
    }

    private static <T extends Block> DeferredBlock<Block> registerWall(String name, Supplier<T> base) {
        return registerBlock(name, WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(base.get()).forceSolidOn());
    }

    @SafeVarargs
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends T> block, Supplier<BlockBehaviour.Properties> properties, Supplier<Item.Properties>... itemProperties) {
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(name, block, properties);
        if(itemProperties.length > 0) {
            ModItems.ITEMS.registerSimpleBlockItem(deferredBlock, itemProperties[0]);
        } else {
            ModItems.ITEMS.registerSimpleBlockItem(deferredBlock);
        }
        return deferredBlock;
    }

    @SafeVarargs
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends T> block, BlockBehaviour.Properties properties, Supplier<Item.Properties>... itemProperties) {
        return registerBlock(name, block, () -> properties, itemProperties);
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
