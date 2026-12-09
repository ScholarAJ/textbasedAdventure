package com.github.scholaraj.textbasedAdventure.core.logic;

import java.util.HashMap;

import com.github.scholaraj.textbasedAdventure.core.logic.data.Item;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Obj;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Player;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Room;
import com.github.scholaraj.textbasedAdventure.core.logic.state.GameState;

public class Forest {

    public static void playerLook(String input, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();
        HashMap<String, Obj> objList = currRoom.getRoomEnv(); 
        HashMap<String, Item> itemList = currRoom.getRoomInv(); 
        
        // If player uses look command, check for valid entity
        if (input.toLowerCase().contains("look") || input.toLowerCase().contains("look at")) {

            // If player looks at troll, print troll's description
            if ((input.equalsIgnoreCase("look troll") || input.equalsIgnoreCase("look at troll")) && objList.containsKey("Troll")) {
                System.out.println("\n" + objList.get("Troll").getDesc() + "\n");
            }

            // Else if player looks at tree, print tree's description
            else if ((input.equalsIgnoreCase("look tree") || input.equalsIgnoreCase("look at tree")) && objList.containsKey("Tree")) {
                System.out.println("\n" + objList.get("Tree").getDesc() + "\n");
            }

            // Else if player looks at stone, print stone's description
            else if ((input.equalsIgnoreCase("look stone") || input.equalsIgnoreCase("look at stone")) && objList.containsKey("Stone")) {
                System.out.println("\n" + objList.get("Stone").getDesc() + "\n");
            }

            // Else if player looks at diary, prompt player to take it
            else if ((input.equalsIgnoreCase("look diary") || input.equalsIgnoreCase("look at diary")) && itemList.containsKey("Lckd_Diary")) {
                System.out.println("\n" + "You can see a diary lying on the ground. Perhaps you should take it?" + "\n");
            }

            // Otherwise, if no valid entity exists, notify player
            else {
                System.out.println("\n" + "You can't see anything like this in your surroundings." + "\n");
            }

        } 
    }

    public static void playerTake(String input, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();
        HashMap<String, Item> itemList = currRoom.getRoomInv(); 

        // If player uses take command, check if valid item exists
        if (input.toLowerCase().contains("take")) {
            
            // If player takes diary and item exists, add it to inventory
            if(input.equalsIgnoreCase("take diary") && itemList.containsKey("Lckd_Diary")) {
                System.out.println("\n" + "You now have the locked diary!" + "\n");
                state.obtainItem("Lckd_Diary");
            }

            // Otherwise, notify player that item cannot be taken
            else {
                System.out.println("\n" + "You can't take this." + "\n");
            }

        }

        else {
            System.out.println("\n" + "Invalid command." + "\n");
        }

    }

    public static void playerMove(String input, GameState state) {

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

    public static void playerUse(String input, GameState state) {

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
