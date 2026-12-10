package net.theobl.extension.item;

import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.extension.Extension;
import net.theobl.extension.ModEnumProxy;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.block.entity.ModDecoratedPotPatterns;
import net.theobl.extension.entity.ModEntityType;
import net.theobl.extension.fluid.ModFluids;

public class ModItems {
    // Create a Deferred Register to hold Items which will all be registered under the "extension" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Extension.MODID);

    public static final DeferredItem<Item> SPAWNER_MINECART = ITEMS.registerItem("spawner_minecart",
            MinecartItem::new,
            p -> p.stacksTo(1).spawns(EntityTypes.SPAWNER_MINECART).dispensed(DispenseBehaviorIds.MINECART));

    public static final DeferredItem<Item> RED_NETHER_BRICK = ITEMS.registerSimpleItem("red_nether_brick");

    public static final DeferredItem<Item> BLUE_NETHER_BRICK = ITEMS.registerSimpleItem("blue_nether_brick");

    public static final DeferredItem<Item> BLUE_NETHER_WART = ITEMS.registerItem("blue_nether_wart",
            properties -> new BlockItem(ModBlocks.BLUE_NETHER_WART.get(), properties),
            properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));

    public static final DeferredItem<Item> ENDER_TORCH = ITEMS.registerItem("ender_torch",
            p -> new StandingAndWallBlockItem(ModBlocks.ENDER_TORCH.get(), ModBlocks.ENDER_WALL_TORCH.get(), Direction.DOWN, p),
            Item.Properties::useBlockDescriptionPrefix);

    public static final DeferredItem<Item> EMPTY_POTTERY_SHERD = ITEMS.registerSimpleItem(
            "empty_pottery_sherd", p -> p.rarity(Rarity.UNCOMMON).potPattern(ModDecoratedPotPatterns.EMPTY));

    public static final DeferredItem<Item> ILLUSIONER_SPAWN_EGG = ITEMS.registerItem("illusioner_spawn_egg",
            SpawnEggItem::new, p -> p.spawns(EntityTypes.ILLUSIONER).dispensed(DispenseBehaviorIds.SPAWN_EGG));

    public static final DeferredItem<Item> BEETROOT_SOUP_BUCKET = ITEMS.registerItem(
            "beetroot_soup_bucket",
            p -> new BucketItem(ModFluids.BEETROOT_SOUP.get(), p),
            p -> p.craftRemainder(Items.BUCKET).stacksTo(1).dispensed(DispenseBehaviorIds.FILLED_BUCKET)
    );
    public static final DeferredItem<Item> MUSHROOM_STEW_BUCKET = ITEMS.registerItem(
            "mushroom_stew_bucket",
            p -> new BucketItem(ModFluids.MUSHROOM_STEW.get(), p),
            p -> p.craftRemainder(Items.BUCKET).stacksTo(1).dispensed(DispenseBehaviorIds.FILLED_BUCKET)
    );
    public static final DeferredItem<Item> WOODEN_BOAT = ITEMS.registerItem(
            "wooden_boat",
            BoatItem::new,
            p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(ModEntityType.WOODEN_BOAT.get()).dispensed(DispenseBehaviorIds.BOAT)
    );
    public static final DeferredItem<Item> WOODEN_CHEST_BOAT = ITEMS.registerItem(
            "wooden_chest_boat",
            BoatItem::new,
            p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(ModEntityType.WOODEN_CHEST_BOAT.get()).dispensed(DispenseBehaviorIds.BOAT)
    );

    public static final DeferredItem<BlockItem> POTATO_SHELF = ITEMS.registerItem("potato_shelf",
            p -> new BlockItem(ModBlocks.POTATO_SHELF.get(), p), p -> p.rarity(ModEnumProxy.POTATO_RARITY.getValue()).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).useBlockDescriptionPrefix()
    );

    public static final DeferredItem<Item> POTATO_SIGN = ITEMS.registerItem(
            "potato_sign",
            p -> new StandingAndWallBlockItem(ModBlocks.POTATO_SIGN.get(), ModBlocks.POTATO_WALL_SIGN.get(), Direction.DOWN, p),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .stacksTo(23)
                    .useBlockDescriptionPrefix()
                    .signText()
    );
    public static final DeferredItem<Item> POTATO_HANGING_SIGN = ITEMS.registerItem(
            "potato_hanging_sign",
            p -> new HangingSignItem(ModBlocks.POTATO_HANGING_SIGN.get(), ModBlocks.POTATO_WALL_HANGING_SIGN.get(), p),
            () -> new Item.Properties()
                    .rarity(ModEnumProxy.POTATO_RARITY.getValue())
                    .stacksTo(13)
                    .useBlockDescriptionPrefix()
                    .signText()
    );
    public static final DeferredItem<Item> POTATO_RAFT = ITEMS.registerItem(
            "potato_raft",
            BoatItem::new,
            p -> p.rarity(ModEnumProxy.POTATO_RARITY.getValue()).stacksTo(1).spawns(ModEntityType.POTATO_RAFT.get()).dispensed(DispenseBehaviorIds.BOAT)
    );
    public static final DeferredItem<Item> POTATO_CHEST_RAFT = ITEMS.registerItem(
            "potato_chest_raft",
            BoatItem::new,
            p -> p.rarity(ModEnumProxy.POTATO_RARITY.getValue()).stacksTo(1).spawns(ModEntityType.POTATO_CHEST_RAFT.get()).dispensed(DispenseBehaviorIds.BOAT)
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
