package net.ron.zam.common.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;


public enum PausedComponent {
    INSTANCE;

    public static final MapCodec<PausedComponent> MAP_CODEC = MapCodec.unit(INSTANCE);
    public static final Codec<PausedComponent> CODEC = MAP_CODEC.codec();
    public static final StreamCodec<ByteBuf, PausedComponent> STREAM_CODEC = StreamCodec.of((buf, value) -> {}, buf -> INSTANCE);
}
