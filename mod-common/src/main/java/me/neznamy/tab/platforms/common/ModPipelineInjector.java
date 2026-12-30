package me.neznamy.tab.platforms.common;

import io.netty.channel.Channel;
import me.neznamy.tab.shared.features.injection.NettyPipelineInjector;
import me.neznamy.tab.shared.platform.TabPlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Pipeline injector for Fabric.
 */
public class ModPipelineInjector extends NettyPipelineInjector {

    /**
     * Constructs new instance.
     */
    public ModPipelineInjector() {
        super("packet_handler");
    }

    @Override
    @NotNull
    protected Channel getChannel(@NotNull TabPlayer player) {
        return ((FabricTabPlayer)player).getPlayer().connection.connection.channel;
    }
}
