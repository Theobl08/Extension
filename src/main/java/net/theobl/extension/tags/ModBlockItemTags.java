package net.theobl.extension.tags;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTagId;

public final class ModBlockItemTags {
    public static final BlockItemTagId SANDSTONE_SOUL_BLOCKS = commonTag("sandstone/soul_blocks");
    public static final BlockItemTagId SANDSTONE_SOUL_SLABS = commonTag("sandstone/soul_slabs");
    public static final BlockItemTagId SANDSTONE_SOUL_STAIRS = commonTag("sandstone/soul_stairs");

    ///Creates a shared block-item tag that has identical names under the {@code c} namespace.
    private static BlockItemTagId commonTag(String name) {
        return BlockItemTagId.create(Identifier.fromNamespaceAndPath("c", name), Identifier.fromNamespaceAndPath("c", name));
    }
}
