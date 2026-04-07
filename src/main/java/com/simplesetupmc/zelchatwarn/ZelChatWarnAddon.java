package com.simplesetupmc.zelchatwarn;

import it.pino.zelchat.api.ZelChatAPI;
import org.bukkit.plugin.java.JavaPlugin;

public class ZelChatWarnAddon extends JavaPlugin {

    private SwearWarnModule module;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getLogger().info("Enabling ZelChatWarnAddon...");

        module = new SwearWarnModule(this);

        getLogger().info("About to register module...");
        ZelChatAPI.get().getModuleManager().register(this, module);
        getLogger().info("Module register call finished.");
    }

    @Override
    public void onDisable() {
        if (module != null) {
            ZelChatAPI.get().getModuleManager().unregister(this, module);
        }
    }
}