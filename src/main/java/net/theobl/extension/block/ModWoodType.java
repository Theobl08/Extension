package net.theobl.extension.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.theobl.extension.Extension;

public class ModWoodType {

    public static final WoodType POTATO = new WoodType(
                    Extension.MODID + ":potato",
                    BlockSetType.CRIMSON,
                    BlockSoundSets.NETHER_WOOD,
                    BlockSoundSets.NETHER_WOOD_HANGING_SIGN,
                    SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE,
                    SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN
    );
    public static final WoodType WOODEN = registerDefault("wooden");

    ///Register a [WoodType] with the default properties.
    /// @param name The name of the [WoodType].
    @SuppressWarnings("SameParameterValue")
    private static WoodType registerDefault(String name) {
        String id = Extension.MODID + ":" + name;
        return new WoodType(id, BlockSetType.DEFAULT_WOOD);
    }
}
