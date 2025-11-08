package com.github.gtnewhorizons.townyrec.command;

import java.util.UUID;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;

import com.github.gtnewhorizons.townyrec.data.Town;
import com.github.gtnewhorizons.townyrec.manager.TownyManager;

public class CommandTown extends CommandBase {

    @Override
    public String getCommandName() {
        return "t";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/t [subcommand] [args...]";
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
            case "invite":
                handleInvite(player, args);
                break;
            case "claim":
                handleClaim(player, args);
                break;
            case "unclaim":
                handleUnclaim(player, args);
                break;
            case "storehouse":
                handleStorehouse(player, args);
                break;
            default:
                player.addChatMessage(new ChatComponentText("Unknown subcommand: " + subcommand));
                break;
        }
    }

    private void handleCreate(EntityPlayer player, String[] args) {
        if (args.length < 2) {
            player.addChatMessage(new ChatComponentText("Usage: /t create <name>"));
            return;
        }

        String townName = args[1];
        TownyManager manager = TownyManager.getInstance();

        if (manager.getTownByName(townName) != null) {
            player.addChatMessage(new ChatComponentText("A town with that name already exists."));
            return;
        }

        UUID townUUID = UUID.randomUUID();
        Town town = new Town(townUUID, townName, player.getUniqueID());
        town.getResidents().add(player.getUniqueID());

        manager.addTown(town);
        manager.setPlayerTown(player.getUniqueID(), townUUID);

        player.addChatMessage(new ChatComponentText("Town '" + townName + "' created successfully!"));
    }

    private void handleInfo(EntityPlayer player, String[] args) {
        TownyManager manager = TownyManager.getInstance();
        UUID playerTownUUID = manager.getPlayerTown(player.getUniqueID());

        if (playerTownUUID == null) {
            player.addChatMessage(new ChatComponentText("You are not a member of any town."));
            return;
        }

        Town town = manager.getTown(playerTownUUID);
        if (town == null) {
            player.addChatMessage(new ChatComponentText("Town not found."));
            return;
        }

        player.addChatMessage(new ChatComponentText("§6=== " + town.getName() + " ==="));
        player.addChatMessage(new ChatComponentText("Mayor: " + town.getMayor()));
        player.addChatMessage(new ChatComponentText("Residents: " + town.getResidents().size()));
        player.addChatMessage(new ChatComponentText("Bank: " + town.getBankBalance()));
        player.addChatMessage(new ChatComponentText("Population: " + town.getPopulation()));
        player.addChatMessage(new ChatComponentText("Chunks: " + town.getClaimedChunks().size()));
    }

    private void handleList(EntityPlayer player) {
        TownyManager manager = TownyManager.getInstance();
        player.addChatMessage(new ChatComponentText("§6=== Towns ==="));
        for (Town town : manager.getAllTowns().values()) {
            player.addChatMessage(new ChatComponentText(town.getName() + " - " + town.getResidents().size() + " residents"));
        }
    }

    private void handleInvite(EntityPlayer player, String[] args) {
        if (args.length < 2) {
            player.addChatMessage(new ChatComponentText("Usage: /t invite <player>"));
            return;
        }

        TownyManager manager = TownyManager.getInstance();
        UUID playerTownUUID = manager.getPlayerTown(player.getUniqueID());

        if (playerTownUUID == null) {
            player.addChatMessage(new ChatComponentText("You are not a member of any town."));
            return;
        }

        Town town = manager.getTown(playerTownUUID);
        if (town == null || !town.getMayor().equals(player.getUniqueID())) {
            player.addChatMessage(new ChatComponentText("Only the mayor can invite players."));
            return;
        }

        player.addChatMessage(new ChatComponentText("Invite system not yet implemented."));
    }

    private void handleClaim(EntityPlayer player, String[] args) {
        if (args.length < 2) {
            player.addChatMessage(new ChatComponentText("Usage: /t claim <region_type>"));
            return;
        }

        player.addChatMessage(new ChatComponentText("Claim system not yet implemented."));
    }

    private void handleUnclaim(EntityPlayer player, String[] args) {
        player.addChatMessage(new ChatComponentText("Unclaim system not yet implemented."));
    }

    private void handleStorehouse(EntityPlayer player, String[] args) {
        player.addChatMessage(new ChatComponentText("Storehouse system not yet implemented."));
    }

    private void sendHelpMessage(EntityPlayer player) {
        player.addChatMessage(new ChatComponentText("§6=== Towny Commands ==="));
        player.addChatMessage(new ChatComponentText("/t create <name> - Create a town"));
        player.addChatMessage(new ChatComponentText("/t info - Show town information"));
        player.addChatMessage(new ChatComponentText("/t list - List all towns"));
        player.addChatMessage(new ChatComponentText("/t invite <player> - Invite a player"));
        player.addChatMessage(new ChatComponentText("/t claim <type> - Claim a chunk"));
        player.addChatMessage(new ChatComponentText("/t unclaim - Unclaim a chunk"));
    }
}
