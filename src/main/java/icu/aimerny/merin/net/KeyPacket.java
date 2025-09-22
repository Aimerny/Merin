package icu.aimerny.merin.net;

import icu.aimerny.merin.Merin;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import org.jetbrains.annotations.NotNull;

public record KeyPacket(String playerName, int key) implements CustomPacketPayload {
    public static final Type<KeyPacket> TYPE = new Type<>(Merin.of("key_packet"));
    public static final IPayloadHandler<KeyPacket> HANDLER = KeyPacket::clientHandler;
    public static final StreamCodec<FriendlyByteBuf, KeyPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, KeyPacket::playerName,
            ByteBufCodecs.VAR_INT, KeyPacket::key,
            KeyPacket::new);

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void clientHandler(IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            System.out.println("player " + playerName + " key " + key);
        });
    }
}
