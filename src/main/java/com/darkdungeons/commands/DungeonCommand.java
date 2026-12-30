
package com.darkdungeons.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class DungeonCommand implements CommandExecutor {

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args) {

        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sender.sendMessage("§8§m--------------------------------");
            sender.sendMessage("§6§lDark Dungeons §7- Help");
            sender.sendMessage("§e/dungeon help §7- Show this help menu");
            sender.sendMessage("§e/dungeon room §7- Room management");
            sender.sendMessage("§e/dungeon generate §7- Generate a dungeon");
            sender.sendMessage("§e/dungeon world §7- World management");
            sender.sendMessage("§8§m--------------------------------");
            return true;
        }

        sender.sendMessage("§cUnknown subcommand. Use /dungeon help.");
        return true;
    }
}
