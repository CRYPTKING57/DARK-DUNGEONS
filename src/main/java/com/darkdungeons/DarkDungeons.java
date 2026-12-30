/*
 * Dark Dungeons
 * Main plugin class
 *
 * Author: CRYPTKING57
 * Version: 1.12
 * Minecraft Compatibility: 1.12.2
 */
package com.darkdungeons;

import org.bukkit.plugin.java.JavaPlugin;

public class DarkDungeons extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Dark Dungeons has been enabled!");
        getLogger().info("Minecraft compatibility: 1.12.2");
    }

    @Override
    public void onDisable() {
        getLogger().info("Dark Dungeons has been disabled.");
    }
}
