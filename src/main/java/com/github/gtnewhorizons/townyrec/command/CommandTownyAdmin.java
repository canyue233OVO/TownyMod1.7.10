package com.github.gtnewhorizons.townyrec.command;

import java.util.UUID;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;

import com.github.gtnewhorizons.townyrec.data.Town;
import com.github.gtnewhorizons.townyrec.data.Nation;
import com.github.gtnewhorizons.townyrec.manager.TownyManager;

public class CommandTownyAdmin extends CommandBase {

    @Override
    public String getCommandName() {
        return "ta";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/ta [subcommand] [args...]";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sendHelpMessage(sender);
            return;
        }

        String subcommand = args[0].toLowerCase();

        switch (subcommand) {
            case "town":
                handleTownCommand(sender, args);
                break;
            case "nation":
                handleNationCommand(sender, args);
                break;
            case "war":
                handleWarCommand(sender, args);
                break;
            case "reset":
                handleReset(sender);
                break;
            default:
                sender.addChatMessage(new ChatComponentText("Unknown subcommand: " + subcommand));
                break;
        }
    }

    private void handleTownCommand(ICommandSender sender, String[] args) {
        if (args.length < 3) {
            sender.addChatMessage(new ChatComponentText("Usage: /ta town <action> <town>"));
            return;
        }

        String action = args[1].toLowerCase();
        String townName = args[2];

        TownyManager manager = TownyManager.getInstance();
        Town town = manager.getTownByName(townName);

        if (town == null) {
            sender.addChatMessage(new ChatComponentText("Town not found: " + townName));
            return;
        }

        switch (action) {
            case "delete":
                manager.removeTown(town.getUUID());
                sender.addChatMessage(new ChatComponentText("Town deleted: " + townName));
                break;
            case "info":
                sender.addChatMessage(new ChatComponentText("§6=== " + town.getName() + " ==="));
                sender.addChatMessage(new ChatComponentText("Mayor: " + town.getMayor()));
                sender.addChatMessage(new ChatComponentText("Residents: " + town.getResidents().size()));
                sender.addChatMessage(new ChatComponentText("Bank: " + town.getBankBalance()));
                sender.addChatMessage(new ChatComponentText("Population: " + town.getPopulation()));
                break;
            default:
                sender.addChatMessage(new ChatComponentText("Unknown town action: " + action));
                break;
        }
    }

    private void handleNationCommand(ICommandSender sender, String[] args) {
        if (args.length < 3) {
            sender.addChatMessage(new ChatComponentText("Usage: /ta nation <action> <nation>"));
            return;
        }

        String action = args[1].toLowerCase();
        String nationName = args[2];

        TownyManager manager = TownyManager.getInstance();
        Nation nation = manager.getNationByName(nationName);

        if (nation == null) {
            sender.addChatMessage(new ChatComponentText("Nation not found: " + nationName));
            return;
        }

        switch (action) {
            case "delete":
                manager.removeNation(nation.getUUID());
                sender.addChatMessage(new ChatComponentText("Nation deleted: " + nationName));
                break;
            case "info":
                sender.addChatMessage(new ChatComponentText("§6=== " + nation.getName() + " ==="));
                sender.addChatMessage(new ChatComponentText("Leader: " + nation.getLeader()));
                sender.addChatMessage(new ChatComponentText("Members: " + nation.getMembers().size()));
                sender.addChatMessage(new ChatComponentText("Ideology: " + nation.getIdeology()));
                sender.addChatMessage(new ChatComponentText("Bank: " + nation.getBankBalance()));
                break;
            default:
                sender.addChatMessage(new ChatComponentText("Unknown nation action: " + action));
                break;
        }
    }

    private void handleWarCommand(ICommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.addChatMessage(new ChatComponentText("Usage: /ta war <action> <entity> [treaty]"));
            return;
        }

        String action = args[1].toLowerCase();

        if (action.equals("set") && args.length >= 4) {
            String entity = args[2];
            String outcome = args[3];
            sender.addChatMessage(new ChatComponentText("War outcome set for " + entity + " to: " + outcome));
        } else if (action.equals("over") && args.length >= 3) {
            String entity = args[2];
            boolean treaty = args.length > 3;
            sender.addChatMessage(new ChatComponentText("War ended for " + entity));
        } else {
            sender.addChatMessage(new ChatComponentText("Unknown war action: " + action));
        }
    }

    private void handleReset(ICommandSender sender) {
        sender.addChatMessage(new ChatComponentText("Are you sure you want to reset all Towny data? Type /ta reset confirm"));
    }

    private void sendHelpMessage(ICommandSender sender) {
        sender.addChatMessage(new ChatComponentText("§6=== Towny Admin Commands ==="));
        sender.addChatMessage(new ChatComponentText("/ta town <action> <town> - Manage towns"));
        sender.addChatMessage(new ChatComponentText("/ta nation <action> <nation> - Manage nations"));
        sender.addChatMessage(new ChatComponentText("/ta war <action> <entity> [treaty] - Manage wars"));
        sender.addChatMessage(new ChatComponentText("/ta reset - Reset all data"));
    }
}
