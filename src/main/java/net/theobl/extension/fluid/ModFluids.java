package net.theobl.extension.fluid;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.extension.Extension;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.client.particle.ModDripParticle;
import net.theobl.extension.gamerules.ModGameRules;
import net.theobl.extension.item.ModItems;
import net.theobl.extension.particles.ModParticleTypes;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, Extension.MODID);

    public static final DeferredHolder<Fluid, FlowingFluid> BEETROOT_SOUP = FLUIDS.register(
            "beetroot_soup",
            () -> new BaseFlowingFluid(
                    Fluid.Properties.of()
                            .bucketItem(ModItems.BEETROOT_SOUP_BUCKET.key())
                            .soundEvent(SoundEvents.BUCKET_FILL)
                            .explosionResistance(100.0F)
                            .drag(0.8F)
                            .fallDistanceMultiplier(0.0F)
                            .descriptionId("item.minecraft.beetroot_soup")
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                            .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
                            .dripstoneTransfer(
                                    PointedDripstoneBlock.MINIMUM_TRANSFER_PROBABILITY_PER_RANDOM_TICK / 3F,
                                    (ParticleOptions) ModParticleTypes.DRIPPING_DRIPSTONE_BEETROOT_SOUP.get(),
                                    ModBlocks.BEETROOT_SOUP_CAULDRON,
                                    SoundEvents.POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON
                            ),
                    ModBlocks.BEETROOT_SOUP
            ) {
                @Override
                protected boolean canConvertToSource(ServerLevel level) {
                    return level.getGameRules().get(ModGameRules.BEETROOT_SOUP_SOURCE_CONVERSION.get());
                }
                @Override
                public double getFlowScale(Level level) {
                    return 0.014;
                }
            }
    );

    public static final DeferredHolder<Fluid, FlowingFluid> MUSHROOM_STEW = FLUIDS.register(
            "mushroom_stew",
            () -> new BaseFlowingFluid(
                    Fluid.Properties.of()
                            .bucketItem(ModItems.MUSHROOM_STEW_BUCKET.key())
                            .soundEvent(SoundEvents.BUCKET_FILL)
                            .explosionResistance(100.0F)
                            .drag(0.8F)
                            .fallDistanceMultiplier(0.0F)
                            .descriptionId("item.minecraft.mushroom_stew")
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                            .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
                            .dripstoneTransfer(
                                    PointedDripstoneBlock.MINIMUM_TRANSFER_PROBABILITY_PER_RANDOM_TICK / 3F,
                                    (ParticleOptions) ModParticleTypes.DRIPPING_DRIPSTONE_MUSHROOM_STEW.get(),
                                    ModBlocks.MUSHROOM_STEW_CAULDRON,
                                    SoundEvents.POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON
                            ),
                    ModBlocks.MUSHROOM_STEW
            ) {
                @Override
                protected boolean canConvertToSource(ServerLevel level) {
                    return level.getGameRules().get(ModGameRules.MUSHROOM_STEW_SOURCE_CONVERSION.get());
                }
                @Override
                public double getFlowScale(Level level) {
                    return 0.014;
                }
            }
    );

    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}
