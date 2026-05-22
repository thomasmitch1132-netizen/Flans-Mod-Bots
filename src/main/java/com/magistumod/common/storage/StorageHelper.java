package com.magistumod.common.storage;

import com.magistumod.entity.EnumFactions;
import java.util.UUID;
import java.util.HashMap;
import java.util.Map;

/**
 * Helper class for managing faction and coalition data
 * Stores faction information for players and entities
 */
public class StorageHelper {
    private static Map<UUID, EnumFactions> playerFactions = new HashMap<>();

    /**
     * Set the faction for a player
     */
    public static void setFaction(UUID playerUUID, EnumFactions faction) {
        if (faction == null || faction == EnumFactions.UNDEFINED) {
            playerFactions.remove(playerUUID);
        } else {
            playerFactions.put(playerUUID, faction);
        }
    }

    /**
     * Get the faction for a player
     */
    public static EnumFactions getFaction(UUID playerUUID) {
        EnumFactions faction = playerFactions.get(playerUUID);
        return faction != null ? faction : EnumFactions.UNDEFINED;
    }

    /**
     * Check if a player is in the same faction as another
     */
    public static boolean isAlly(UUID player1, UUID player2) {
        EnumFactions faction1 = getFaction(player1);
        EnumFactions faction2 = getFaction(player2);
        return faction1.isAlliedWith(faction2);
    }

    /**
     * Clear all player faction data
     */
    public static void clear() {
        playerFactions.clear();
    }
}
