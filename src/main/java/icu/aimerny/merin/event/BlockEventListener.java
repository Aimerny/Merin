package icu.aimerny.merin.event;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.net.KeyPacket;
import net.minecraft.world.InteractionHand;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

@EventBusSubscriber(modid = Merin.MERIN)
public class BlockEventListener {

    @SubscribeEvent
    public static void onLeftClick(@NotNull final PlayerInteractEvent.LeftClickBlock event) {
        InteractionHand hand = event.getHand();
        if (event.getEntity().getItemInHand(hand).isEmpty()) {
            PacketDistributor.sendToAllPlayers(new KeyPacket(event.getEntity().getName().getString(), 1));
            event.setCanceled(true);
        }
    }
}
