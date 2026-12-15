package com.jellypudding.goodnight.integration;

import com.jellypudding.discordRelay.DiscordRelayAPI;
import org.bukkit.Bukkit;

// See https://github.com/Jelly-Pudding/minecraft-discord-relay
public final class DiscordHook {

    private DiscordHook() {}

    public static void announceGoodnight(String playerName, String message) {
        if (!Bukkit.getPluginManager().isPluginEnabled("DiscordRelay")) return;
        try {
            if (DiscordRelayAPI.isReady()) {
                // Sent as chat for its word filter. A player may add any text to a goodnight.
                DiscordRelayAPI.sendPlayerMessage(playerName, message);
            }
        } catch (LinkageError ignored) {
        }
    }
}
