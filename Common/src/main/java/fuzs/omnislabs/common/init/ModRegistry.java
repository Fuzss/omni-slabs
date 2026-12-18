package fuzs.omnislabs.common.init;

import fuzs.omnislabs.common.OmniSlabs;
import fuzs.omnislabs.common.attachment.SyncedSlabSettings;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.network.v4.PlayerSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypeIds;

public class ModRegistry {
    public static final DataAttachmentType<Entity, SyncedSlabSettings> SYNCED_SLAB_SETTINGS_ATTACHMENT_TYPE = DataAttachmentRegistry.<SyncedSlabSettings>entityBuilder()
            .defaultValue(EntityTypeIds.PLAYER, SyncedSlabSettings.EMPTY)
            .networkSynchronized(SyncedSlabSettings.STREAM_CODEC, PlayerSet::ofEntity)
            .build(OmniSlabs.id("synced_slab_settings"));

    public static void bootstrap() {
        // NO-OP
    }
}
