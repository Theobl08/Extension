package net.theobl.extension.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.extension.Extension;
import net.theobl.extension.item.ModItems;
import org.apache.commons.lang3.function.TriFunction;

import java.util.function.BiFunction;
import java.util.function.Supplier;

public class ModEntityType {
    public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities(Extension.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> WOODEN_BOAT = ENTITY_TYPES.registerEntityType(
            "wooden_boat",
            boatFactory(ModItems.WOODEN_BOAT, Boat::new),
            MobCategory.MISC,
            b -> b.noLootTable()
                    .sized(1.375F, 0.5625F)
                    .eyeHeight(0.5625F)
                    .clientTrackingRange(10)
    );
    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> WOODEN_CHEST_BOAT = ENTITY_TYPES.registerEntityType(
            "wooden_chest_boat",
            boatFactory(ModItems.WOODEN_CHEST_BOAT, ChestBoat::new),
            MobCategory.MISC,
            b -> b.noLootTable()
                    .sized(1.375F, 0.5625F)
                    .eyeHeight(0.5625F)
                    .clientTrackingRange(10)
    );

    public static final DeferredHolder<EntityType<?>, EntityType<Raft>> POTATO_RAFT = ENTITY_TYPES.registerEntityType(
            "potato_raft",
            raftFactory(ModItems.POTATO_RAFT), MobCategory.MISC,
            b -> b.noLootTable()
                    .sized(1.375F, 0.5625F)
                    .eyeHeight(0.5625F)
                    .clientTrackingRange(10)
    );

    public static final DeferredHolder<EntityType<?>, EntityType<ChestRaft>> POTATO_CHEST_RAFT = ENTITY_TYPES.registerEntityType(
            "potato_chest_raft",
            chestRaftFactory(ModItems.POTATO_CHEST_RAFT), MobCategory.MISC,
            b -> b.noLootTable()
                    .sized(1.375F, 0.5625F)
                    .eyeHeight(0.5625F)
                    .clientTrackingRange(10)
    );

    private static <T extends AbstractBoat> EntityType.EntityFactory<T> boatFactory(Supplier<Item> dropItem, TriFunction<EntityType<T>, Level, Supplier<Item>, T> factory) {
        return (entityType, level) -> factory.apply(entityType, level, dropItem);
    }

    private static EntityType.EntityFactory<Raft> raftFactory(Supplier<Item> dropItem) {
        return (entityType, level) -> new Raft(entityType, level, dropItem);
    }

    private static EntityType.EntityFactory<ChestRaft> chestRaftFactory(Supplier<Item> dropItem) {
        return (entityType, level) -> new ChestRaft(entityType, level, dropItem);
    }

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
