package com.simplesetupmc.zelchatwarn;

import it.pino.zelchat.api.message.ChatMessage;
import it.pino.zelchat.api.message.infraction.ChatInfraction;
import it.pino.zelchat.api.module.ChatModule;
import it.pino.zelchat.api.module.annotation.ChatModuleSettings;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;

@ChatModuleSettings(pluginOwner = "ZelChatWarnAddon")
public class SwearWarnModule implements ChatModule {

    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();
    private final ZelChatWarnAddon plugin;

    public SwearWarnModule(ZelChatWarnAddon plugin) {
        this.plugin = plugin;
    }

    @Override
    public void load() {
        plugin.getLogger().info("SwearWarnModule loaded.");
    }

    @Override
    public void handleChatMessage(ChatMessage chatMessage) {
        ChatInfraction infraction = chatMessage.getInfraction();
        if (infraction == null) {
            return;
        }

        String raw = chatMessage.getRawMessage();
        String finalMessage = PLAIN.serialize(chatMessage.getMessage());

        if (raw.equals(finalMessage)) {
            return;
        }

        String words = String.join(", ", infraction.getFlaggedRules().keySet());

        String command = plugin.getConfig()
                .getString("COMMAND", "say {player} swore: {words}")
                .replace("{player}", chatMessage.getBukkitPlayer().getName())
                .replace("{message}", raw)
                .replace("{words}", words);

        Bukkit.getScheduler().runTask(plugin, () -> {
            boolean success = Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);

            if (plugin.getConfig().getBoolean("DEBUG", false)) {
                plugin.getLogger().info("Executed command: " + command + " | success=" + success);
            }
        });
    }
}