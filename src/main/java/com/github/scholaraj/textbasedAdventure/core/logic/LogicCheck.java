package com.github.scholaraj.textbasedAdventure.core.logic;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.GameState;

public interface LogicCheck {

    public void playerLook();
    public void playerTake();

    public default void playerMove(String input, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();

        // If player uses move command, check for valid directional input
        if (input.toLowerCase().contains("move")) {

            // If player moves north and next room exists, change room
            if ((input.toUpperCase().contains("N") || input.toLowerCase().contains("north")) && currRoom.getNorth() != null) {
                
                // Change's player's current room
                state.moveRoom(state.getMap().get(currRoom.getNorth()));

                // Assigns currRoom with next room entered
                currRoom = player.getLastRoom();

                System.out.println("\n" + currRoom.getRoomDesc() + "\n");
            }

            // Otherwise, if direction or room are invalid, notify player
            else {
                System.out.println("\n" + "You can't move in this direction." + "\n");
            }

        }
    }

    public default void playerUse(String input, GameState state) {

        Player player = state.getCurrPlayer();

        // If player uses use command, check for item in inventory
        if (input.toLowerCase().contains("use")) {

            String usedItem = input.replace("use ", "").trim();

            if (usedItem.equalsIgnoreCase("diary") && player.getInv().containsKey("Lckd_Diary")) {
                System.out.println("\n" + "The diary is locked!" + "\n");
            }

            else if (usedItem.equalsIgnoreCase("spellbook") && player.getInv().containsKey("Spellbook")) {
                System.out.println("\n" + "Within the book, you can make out one spell of interest: \"Light as a feather.\"" + "\n");
            }

            else {
                System.out.println("\n" + "You do not have this item!" + "\n");
            }

        }

    }


}
