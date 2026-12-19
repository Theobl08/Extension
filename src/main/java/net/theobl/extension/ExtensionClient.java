package net.theobl.extension;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.gui.screens.worldselection.PresetEditor;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.model.object.boat.RaftModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.RaftRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.extension.block.ModBlocks;
import net.theobl.extension.block.entity.ModBlockEntityType;
import net.theobl.extension.client.ModModelLayers;
import net.theobl.extension.client.fluid.ModClientFluidTypeExtensions;
import net.theobl.extension.client.gui.screens.worldselection.ModPresetEditors;
import net.theobl.extension.client.particle.ModDripParticle;
import net.theobl.extension.client.renderer.blockentity.PotionCauldronRenderer;
import net.theobl.extension.compat.jei.ExtensionJeiPlugin;
import net.theobl.extension.entity.ModEntityType;
import net.theobl.extension.fluid.ModFluids;
import net.theobl.extension.inventory.FletchingScreen;
import net.theobl.extension.inventory.ModMenuType;
import net.theobl.extension.particles.ModParticleTypes;
import net.theobl.extension.util.ModUtil;
import net.theobl.extension.worldgen.presets.ModWorldPresets;

import java.util.List;
import java.util.Optional;
import java.util.function.IntConsumer;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Extension.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = Extension.MODID, value = Dist.CLIENT)
public class ExtensionClient {
    public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(Extension.MODID);
    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Extension.MODID);
    public static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Extension.MODID);
    public static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS = DependentDeferredRegister.createParticleProviders(Extension.MODID);
    public static final DeferredRegister<PresetEditor> WORLD_PRESET_EDITORS = DeferredRegister.create(NeoForgeClientRegistries.Keys.WORLD_PRESET_EDITOR, Extension.MODID);

    public ExtensionClient(IEventBus modEventBus, ModContainer modContainer) {
        // This will use NeoForge's ConfigurationScreen to display this mod's configs
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        if(ModList.get().isLoaded("jei")) {
            NeoForge.EVENT_BUS.addListener(ExtensionJeiPlugin::recipesReceived);
            NeoForge.EVENT_BUS.addListener(ExtensionJeiPlugin::clientLogOut);
        }

        registerRenderers(modEventBus);
        registerMenuScreens(modEventBus);
        registerParticleProviders(modEventBus);
        registerPresetEditors(modEventBus);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
    }

    public static void registerMenuScreens(IEventBus eventBus) {
        MENU_SCREENS.registerScreen(ModMenuType.FLETCHING, FletchingScreen::new);
        MENU_SCREENS.register(eventBus);
    }

    @SubscribeEvent
    public static void registerClientExtension(RegisterClientExtensionsEvent event) {
        // Fix https://bugs.mojang.com/browse/MC/issues/MC-132734
        event.registerFluid(ModClientFluidTypeExtensions.BEETROOT_SOUP_FLUID_TYPE_EXTENSION, ModFluids.BEETROOT_SOUP);
        event.registerFluid(ModClientFluidTypeExtensions.MUSHROOM_STEW_SOUP_FLUID_TYPE_EXTENSION, ModFluids.MUSHROOM_STEW);
    }

    @SubscribeEvent
    public static void registerColorHandlers(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.foliage()), ModBlocks.POTATO_LEAVES.get());
        event.register(List.of(BlockTintSources.grassBlock()), Blocks.MOSS_BLOCK);
        event.register(List.of(BlockTintSources.constant(ARGB.opaque(ModUtil.BEETROOT_SOUP_COLOR))), ModBlocks.BEETROOT_SOUP_CAULDRON.get());
        event.register(List.of(BlockTintSources.constant(ModUtil.MUSHROOM_STEW_COLOR)), ModBlocks.MUSHROOM_STEW_CAULDRON.get());
    }

    @SubscribeEvent
    public static void addPackFinders(AddPackFindersEvent event) {
        event.addPackFinders(Extension.asResource("resourcepacks/biome_tinted_moss_blocks"), PackType.CLIENT_RESOURCES,
                Component.literal("Biome Tinted Moss Blocks"), PackSource.DEFAULT, false, Pack.Position.TOP);
    }

    @SubscribeEvent
    public static void renderBlockScreenEffect(ExtractBlockScreenEffectEvent event) {
        Player player = event.getPlayer();
        BlockState blockState = event.getState();
        MobEffectInstance mobEffectInstance = player.getEffect(MobEffects.FIRE_RESISTANCE);
        if(player.isCreative()) {
            event.setCanceled(true);
        } else if (Config.noFireOverlay &&
                player.hasEffect(MobEffects.FIRE_RESISTANCE) &&
                mobEffectInstance != null && !mobEffectInstance.endsWithin(400) &&
                !player.isHolding(Items.MILK_BUCKET) &&
                blockState == Blocks.FIRE.defaultBlockState()) {
            event.setCanceled(true);
        } else if(!Extension.gamerule_fire_damage && Config.noFireOverlay && blockState.is(Blocks.FIRE))
            event.setCanceled(true);
    }

    @SubscribeEvent
    private static void clientLevelTick(LevelTickEvent.Post event) {
        if(event.getLevel() instanceof ClientLevel level && Minecraft.getInstance().player instanceof Player player && Config.fallingLeafParticlesOnSpruceLeaves) {
            //We will restore the falling particle on Spruce Leaves, removed in 26.3 by Mojang
            var xt = player.getBlockX();
            var yt = player.getBlockY();
            var zt = player.getBlockZ();

            // Copy of ClientLevel#animateTick
            int r = 32;
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            RandomSource random = level.getRandom();

            //This IntConsumer mimic the call of ClientLevel#doAnimateTick in the "for" loop of ClientLevel#animateTick
            IntConsumer doAnimateTick = i -> {
                // Partial copy of ClientLevel#doAnimateTick
                int x = xt + random.nextInt(i) - random.nextInt(i);
                int y = yt + random.nextInt(i) - random.nextInt(i);
                int z = zt + random.nextInt(i) - random.nextInt(i);
                pos.set(x, y, z);
                BlockState state = level.getBlockState(pos);
                // Partial copy ends here
                if(!state.is(Blocks.SPRUCE_LEAVES)) {
                    return;
                }

                // Copy of FallingParticleLeavesBlock#makeFallingLeavesParticles,
                // called from Block#animateTick,
                // called from ClientLevel#doAnimateTick (as "state.getBlock().animateTick(state, this, pos, animateRandom);")
                BlockPos below = pos.below();
                BlockState belowState = level.getBlockState(below);
                if (!(random.nextFloat() >= 0.01)) {
                    if (!Block.isFaceFull(belowState.getCollisionShape(level, below), Direction.UP)) {

                        // Copy of TintedParticleLeavesBlock#spawnFallingLeavesParticle
                        ColorParticleOption particle = ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, level.getClientLeafTintColor(pos));
                        ParticleUtils.spawnParticleBelow(level, pos, random, particle);
                    }
                }
            };

            // This is a copy of said "for" loop
            for (int i = 0; i < 667; i++) {
                doAnimateTick.accept(r / 2);
                doAnimateTick.accept(r);
            }
        }
    }

    public static void registerParticleProviders(IEventBus eventBus) {
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.ENDER_FIRE_FLAME, FlameParticle.Provider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.LANDING_BEETROOT_SOUP, ModDripParticle.BeetrootSoupLandProvider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.DRIPPING_DRIPSTONE_BEETROOT_SOUP, ModDripParticle.DripstoneBeetrootSoupHangProvider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.FALLING_DRIPSTONE_BEETROOT_SOUP, ModDripParticle.DripstoneBeetrootSoupFallProvider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.LANDING_MUSHROOM_STEW, ModDripParticle.MushroomStewLandProvider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.DRIPPING_DRIPSTONE_MUSHROOM_STEW, ModDripParticle.DripstoneMushroomStewHangProvider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(ModParticleTypes.FALLING_DRIPSTONE_MUSHROOM_STEW, ModDripParticle.DripstoneMushroomStewFallProvider::new);
        PARTICLE_PROVIDERS.register(eventBus);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.WOODEN_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.WOODEN_CHEST_BOAT, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(ModModelLayers.POTATO_RAFT, RaftModel::createRaftModel);
        event.registerLayerDefinition(ModModelLayers.POTATO_CHEST_RAFT, RaftModel::createChestRaftModel);
    }

    public static void registerRenderers(IEventBus eventBus) {
        ENTITY_RENDERERS.registerRenderer(ModEntityType.WOODEN_BOAT, context -> new BoatRenderer(context, ModModelLayers.WOODEN_BOAT));
        ENTITY_RENDERERS.registerRenderer(ModEntityType.WOODEN_CHEST_BOAT, context -> new BoatRenderer(context, ModModelLayers.WOODEN_CHEST_BOAT));
        ENTITY_RENDERERS.registerRenderer(ModEntityType.POTATO_RAFT, context -> new RaftRenderer(context, ModModelLayers.POTATO_RAFT));
        ENTITY_RENDERERS.registerRenderer(ModEntityType.POTATO_CHEST_RAFT, context -> new RaftRenderer(context, ModModelLayers.POTATO_CHEST_RAFT));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModBlockEntityType.POTION_CAULDRON, context -> new PotionCauldronRenderer());
        BLOCK_ENTITY_RENDERERS.register(eventBus);
        ENTITY_RENDERERS.register(eventBus);
    }

    private static void registerPresetEditors(IEventBus eventBus) {
        WORLD_PRESET_EDITORS.register(ModWorldPresets.SINGLE_BIOME_CAVES.identifier().getPath(), () -> ModPresetEditors.SINGLE_BIOME_CAVE);
        WORLD_PRESET_EDITORS.register(ModWorldPresets.SINGLE_BIOME_FLOATING_ISLANDS.identifier().getPath(), () -> ModPresetEditors.SINGLE_BIOME_FLOATING_ISLANDS);
        WORLD_PRESET_EDITORS.register(eventBus);
    }

    public static final double BRIGHTNESS_MIN = -1;
    public static final double BRIGHTNESS_MAX = 12;
    public static final double BRIGHTNESS_STEP = 0.05;

    public enum BetterSlider implements OptionInstance.SliderableValueSet<Double> {
        INSTANCE;

        @Override
        public double toSliderValue(Double value) {
            return (value - BRIGHTNESS_MIN) / (BRIGHTNESS_MAX - BRIGHTNESS_MIN);
        }

        @Override
        public Double fromSliderValue(double value) {
            return value * (BRIGHTNESS_MAX - BRIGHTNESS_MIN) + BRIGHTNESS_MIN;
        }

        @Override
        public Optional<Double> validateValue(Double value) {
            return value >= BRIGHTNESS_MIN && value <= BRIGHTNESS_MAX ? Optional.of(value) : Optional.empty();
        }

        @Override
        public Codec<Double> codec() {
            return Codec.either(Codec.doubleRange(BRIGHTNESS_MIN, BRIGHTNESS_MAX), Codec.BOOL)
                    .xmap(either -> either.map(value -> value, value -> value ? 1.0 : 0.0), Either::left);
        }
    }
}
