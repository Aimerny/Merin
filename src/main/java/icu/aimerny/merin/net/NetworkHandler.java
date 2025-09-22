package icu.aimerny.merin.net;

import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class NetworkHandler {

    public static final String PROTOCOL_VERSION = "1";

    public static void init(PayloadRegistrar registrar) {
        registrar.playBidirectional(
                KeyPacket.TYPE,
                KeyPacket.STREAM_CODEC,
                KeyPacket.HANDLER
        );
    }

}
