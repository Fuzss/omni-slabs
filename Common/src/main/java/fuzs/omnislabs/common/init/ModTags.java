package fuzs.omnislabs.common.init;

import fuzs.omnislabs.common.OmniSlabs;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> UNALTERED_SLABS_BLOCK_TAG = register("unaltered_slabs");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, OmniSlabs.id(name));
        }
    }
}
