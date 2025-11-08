package com.github.gtnewhorizons.townyrec.command;

import java.util.UUID;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;

import com.github.gtnewhorizons.townyrec.data.Spy;
import com.github.gtnewhorizons.townyrec.manager.TownyManager;
import com.github.gtnewhorizons.townyrec.manager.SpyManager;

public class CommandSpy extends CommandBase {

    @Override
    public String getCommandName() {
        return "spy";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/spy [player] [action]";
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

        String action = args[0].toLowerCase();

        switch (action) {
            case "action":
                handleAction(player);
                break;
            case "status":
                handleStatus(player);
                break;
            default:
                player.addChatMessage(new ChatComponentText("Unknown command: " + action));
                break;
        }
    }

    private void handleAction(EntityPlayer player) {
        TownyManager manager = TownyManager.getInstance();
        Spy spy = manager.getSpyByPlayer(player.getUniqueID());

        if (spy == null) {
            player.addChatMessage(new ChatComponentText("You are not a spy."));
            return;
        }

        if (!spy.canPerformAction()) {
            player.addChatMessage(new ChatComponentText("You must wait 3 hours before performing another action."));
            return;
        }

        SpyManager spyManager = SpyManager.getInstance();
        spyManager.processSpy(spy.getUUID());

        player.addChatMessage(new ChatComponentText("Spy action performed."));
    }

    private void handleStatus(EntityPlayer player) {
        TownyManager manager = TownyManager.getInstance();
        Spy spy = manager.getSpyByPlayer(player.getUniqueID());

        if (spy == null) {
            player.addChatMessage(new ChatComponentText("You are not a spy."));
            return;
        }

        player.addChatMessage(new ChatComponentText("§6=== Spy Status ==="));
        player.addChatMessage(new ChatComponentText("Status: " + spy.getStatus()));
        player.addChatMessage(new ChatComponentText("Activity Count: " + spy.getActivityCount()));
    }

    private void sendHelpMessage(EntityPlayer player) {
        player.addChatMessage(new ChatComponentText("§6=== Spy Commands ==="));
        player.addChatMessage(new ChatComponentText("/spy action - Perform spy action"));
        player.addChatMessage(new ChatComponentText("/spy status - Check spy status"));
    }
}
