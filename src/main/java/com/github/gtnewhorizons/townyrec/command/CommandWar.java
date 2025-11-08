package com.github.gtnewhorizons.townyrec.command;

import java.util.UUID;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;

import com.github.gtnewhorizons.townyrec.data.War;
import com.github.gtnewhorizons.townyrec.manager.TownyManager;
import com.github.gtnewhorizons.townyrec.manager.WarManager;

public class CommandWar extends CommandBase {

    @Override
    public String getCommandName() {
        return "war";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/war [subcommand] [args...]";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (!(sender instanceof EntityPlayer)) {
            sender.addChatMessage(new ChatComponentText("This command can only be used by players."));
            return;
        }

        EntityPlayer player = (EntityPlayer) sender;

        if (args.length == 0) {
            sendHelpMessage(player);
            return;
        }

        String subcommand = args[0].toLowerCase();

        switch (subcommand) {
            case "declarationwar":
                handleDeclarationWar(player, args);
                break;
            case "list":
                handleList(player);
                break;
            case "openwar":
                handleOpenWar(player, args);
                break;
            case "surrender":
                handleSurrender(player);
                break;
            case "armistice":
                handleArmistice(player, args);
                break;
            default:
                player.addChatMessage(new ChatComponentText("Unknown subcommand: " + subcommand));
                break;
        }
    }

    private void handleDeclarationWar(EntityPlayer player, String[] args) {
        player.addChatMessage(new ChatComponentText("Declaration war system not yet implemented."));
    }

    private void handleList(EntityPlayer player) {
        TownyManager manager = TownyManager.getInstance();
        player.addChatMessage(new ChatComponentText("§6=== Active Wars ==="));

        for (War war : manager.getAllWars().values()) {
            long remaining = war.getRemainingJustificationTime();
            String state = war.getState().toString();

            if (remaining > 0) {
                player.addChatMessage(
                    new ChatComponentText("War: " + war.getAttacker() + " vs " + war.getDefender() + " - Justifying"));
            } else {
                player.addChatMessage(
                    new ChatComponentText("War: " + war.getAttacker() + " vs " + war.getDefender() + " - " + state));
            }
        }
    }

    private void handleOpenWar(EntityPlayer player, String[] args) {
        player.addChatMessage(new ChatComponentText("Open war system not yet implemented."));
    }

    private void handleSurrender(EntityPlayer player) {
        player.addChatMessage(new ChatComponentText("Surrender system not yet implemented."));
    }

    private void handleArmistice(EntityPlayer player, String[] args) {
        if (args.length < 2) {
            player.addChatMessage(new ChatComponentText("Usage: /war armistice [accept|deny]"));
            return;
        }

        String action = args[1].toLowerCase();
        if (action.equals("accept")) {
            player.addChatMessage(new ChatComponentText("Armistice accepted."));
        } else if (action.equals("deny")) {
            player.addChatMessage(new ChatComponentText("Armistice denied."));
        }
    }

    private void sendHelpMessage(EntityPlayer player) {
        player.addChatMessage(new ChatComponentText("§6=== War Commands ==="));
        player.addChatMessage(new ChatComponentText("/war declarationwar <target> <casus> - Declare justification"));
        player.addChatMessage(new ChatComponentText("/war list - List active wars"));
        player.addChatMessage(new ChatComponentText("/war openwar <target> - Open war"));
        player.addChatMessage(new ChatComponentText("/war surrender - Surrender in a war"));
        player.addChatMessage(new ChatComponentText("/war armistice [accept|deny] - Handle armistice requests"));
    }
}
