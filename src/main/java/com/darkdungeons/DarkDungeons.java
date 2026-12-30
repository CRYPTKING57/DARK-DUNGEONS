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

import com.darkdungeons.commands.DungeonCommand;

public class DarkDungeons extends JavaPlugin {

    @Override
    public void onEnable() {

        // Register the dungeon command
        getCommand("dungeon").setExecutor(new DungeonCommand());

        getLogger().info("Dark Dungeons has been enabled!");
        getLogger().info("Minecraft compatibility: 1.12.2");
    }

    @Override
    public void onDisable() {
        getLogger().info("Dark Dungeons has been disabled.");
    }
}
