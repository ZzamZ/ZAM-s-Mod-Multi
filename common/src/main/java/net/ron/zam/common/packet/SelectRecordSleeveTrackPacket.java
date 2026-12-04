package net.ron.zam.common.packet;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.item.RecordSleeveItem;

public record SelectRecordSleeveTrackPacket(int containerId, int slotIndex, int trackIndex) implements CustomPacketPayload {
    public static final Type<SelectRecordSleeveTrackPacket> TYPE = new Type<>(ZAMMod.id("select_record_sleeve_track"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SelectRecordSleeveTrackPacket> STREAM_CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, SelectRecordSleeveTrackPacket::containerId,
                    ByteBufCodecs.VAR_INT, SelectRecordSleeveTrackPacket::slotIndex,
                    ByteBufCodecs.VAR_INT, SelectRecordSleeveTrackPacket::trackIndex,
                    SelectRecordSleeveTrackPacket::new);

    @Override
    public Type<SelectRecordSleeveTrackPacket> type() {
        return TYPE;
    }

    public static void handle(SelectRecordSleeveTrackPacket packet, ServerPlayer player) {
        if (player.containerMenu.containerId != packet.containerId() ||
                !player.containerMenu.isValidSlotIndex(packet.slotIndex())) {
            return;
        }

        ItemStack sleeve = player.containerMenu.slots.get(packet.slotIndex()).getItem();
        if (!(sleeve.getItem() instanceof RecordSleeveItem))
            return;

        RecordSleeveItem.selectTrack(sleeve, packet.trackIndex());
        player.containerMenu.broadcastChanges();
    }
}
