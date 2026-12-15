package com.jellypudding.goodnight.integration;

import com.jellypudding.discordRelay.DiscordRelayAPI;
import org.bukkit.Bukkit;

import java.awt.Color;

// See https://github.com/Jelly-Pudding/minecraft-discord-relay
public final class DiscordHook {

    private static final Color NIGHT_COLOUR = new Color(65, 105, 225);

    private DiscordHook() {}

    public static void announceGoodnight(String playerName, String message) {
        if (!Bukkit.getPluginManager().isPluginEnabled("DiscordRelay")) return;
        try {
            if (DiscordRelayAPI.isReady()) {
                // An event and not chat. Anyone can type the same words in chat.
                DiscordRelayAPI.sendPlayerEvent(playerName, message, NIGHT_COLOUR);
            }
        } catch (LinkageError ignored) {
        }
    }
}
