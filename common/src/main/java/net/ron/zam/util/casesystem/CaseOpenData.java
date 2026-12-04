package net.ron.zam.util.casesystem;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

public record CaseOpenData(ResourceLocation caseId) {
    public static final StreamCodec<RegistryFriendlyByteBuf, CaseOpenData> STREAM_CODEC =
            StreamCodec.composite(ResourceLocation.STREAM_CODEC, CaseOpenData::caseId, CaseOpenData::new);
}
