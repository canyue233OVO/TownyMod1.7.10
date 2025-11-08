package com.github.gtnewhorizons.townyrec.command;

import java.util.UUID;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;

import com.github.gtnewhorizons.townyrec.data.Nation;
import com.github.gtnewhorizons.townyrec.manager.TownyManager;

public class CommandNation extends CommandBase {

    @Override
    public String getCommandName() {
        return "n";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/n [subcommand] [args...]";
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
            case "create":
                handleCreate(player, args);
                break;
            case "info":
                handleInfo(player, args);
                break;
            case "list":
                handleList(player);
                break;
            case "policy":
                handlePolicy(player, args);
                break;
            default:
                player.addChatMessage(new ChatComponentText("Unknown subcommand: " + subcommand));
                break;
        }
    }

    private void handleCreate(EntityPlayer player, String[] args) {
        if (args.length < 3) {
            player.addChatMessage(new ChatComponentText("Usage: /n create <name> <ideology>"));
            return;
        }

        String nationName = args[1];
        String ideology = args[2];

        TownyManager manager = TownyManager.getInstance();

        if (manager.getNationByName(nationName) != null) {
            player.addChatMessage(new ChatComponentText("A nation with that name already exists."));
            return;
        }

        UUID nationUUID = UUID.randomUUID();
        Nation nation = new Nation(nationUUID, nationName, player.getUniqueID());
        nation.setIdeology(ideology);

        manager.addNation(nation);
        manager.setPlayerNation(player.getUniqueID(), nationUUID);

        player.addChatMessage(new ChatComponentText("Nation '" + nationName + "' created successfully!"));
    }

    private void handleInfo(EntityPlayer player, String[] args) {
        TownyManager manager = TownyManager.getInstance();
        UUID playerNationUUID = manager.getPlayerNation(player.getUniqueID());

        if (playerNationUUID == null) {
            player.addChatMessage(new ChatComponentText("You are not a member of any nation."));
            return;
        }

        Nation nation = manager.getNation(playerNationUUID);
        if (nation == null) {
            player.addChatMessage(new ChatComponentText("Nation not found."));
            return;
        }

        player.addChatMessage(new ChatComponentText("§6=== " + nation.getName() + " ==="));
        player.addChatMessage(new ChatComponentText("Leader: " + nation.getLeader()));
        player.addChatMessage(new ChatComponentText("Members: " + nation.getMembers().size()));
        player.addChatMessage(new ChatComponentText("Ideology: " + nation.getIdeology()));
        player.addChatMessage(new ChatComponentText("Bank: " + nation.getBankBalance()));
    }

    private void handleList(EntityPlayer player) {
        TownyManager manager = TownyManager.getInstance();
        player.addChatMessage(new ChatComponentText("§6=== Nations ==="));
        for (Nation nation : manager.getAllNations().values()) {
            player.addChatMessage(new ChatComponentText(nation.getName() + " (" + nation.getIdeology() + ")"));
        }
    }

    private void handlePolicy(EntityPlayer player, String[] args) {
        player.addChatMessage(new ChatComponentText("Policy system not yet implemented."));
    }

    private void sendHelpMessage(EntityPlayer player) {
        player.addChatMessage(new ChatComponentText("§6=== Nation Commands ==="));
        player.addChatMessage(new ChatComponentText("/n create <name> <ideology> - Create a nation"));
        player.addChatMessage(new ChatComponentText("/n info - Show nation information"));
        player.addChatMessage(new ChatComponentText("/n list - List all nations"));
        player.addChatMessage(new ChatComponentText("/n policy - Open policy system"));
    }
}
