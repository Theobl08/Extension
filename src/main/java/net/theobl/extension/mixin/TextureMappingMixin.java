package net.theobl.extension.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.theobl.extension.block.ModBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TextureMapping.class)
public class TextureMappingMixin {
    ///Just a simple mixin that correct the texture [id][Identifier] of [ModBlocks#WOODEN_PLANKS] from {@code extension:block/wooden_planks} to {@code minecraft:painting/back},
    /// because the block uses the painting back texture (of course)
    @ModifyReturnValue(method = "getBlockTexture(Lnet/minecraft/world/level/block/Block;)Lnet/minecraft/client/resources/model/sprite/Material;", at = @At("RETURN"))
    private static Material getBlockTexture(Material original, Block block) {
        if(block == ModBlocks.WOODEN_PLANKS.get()) {
            return new Material(Identifier.withDefaultNamespace("painting/back"));
        }
        return original;
    }
}
