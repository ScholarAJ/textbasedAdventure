package com.github.scholaraj.textbasedAdventure.core.logic;

import java.util.HashMap;

import com.github.scholaraj.textbasedAdventure.core.logic.data.Item;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Obj;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Player;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Room;
import com.github.scholaraj.textbasedAdventure.core.logic.state.GameState;

public class GameLogic {

    public static String playerLook(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();
        HashMap<String, Obj> objList = currRoom.getRoomEnv(); 
        HashMap<String, Item> itemList = currRoom.getRoomInv(); 

        String result;
        
        // If player looks at existing entity, print entity's description
        if ((objList.containsKey(param))) {
            result = "\n" + objList.get(param).getDesc() + "\n";
        }

        // Else if player looks at item, print item's description
        else if ((itemList.containsKey(param))) {
            result = "\n" + itemList.get(param).getDesc() + "\n";
        }

        // Otherwise, if no valid entity exists, notify player
        else {
            result = "\n" + "You can't see anything like this in your surroundings." + "\n";
        }

        return result;
        
    }

    public static String playerTake(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();
        HashMap<String, Item> itemList = currRoom.getRoomInv();
        
        String result;

        // If player takes item and item exists, add it to inventory
        if(itemList.containsKey(param)) {
            result = "\n" + "You now have the " + itemList.get(param).getName() + "!" + "\n";
            state.obtainItem(param);
        }

        // Otherwise, notify player that item cannot be taken
        else if (!itemList.containsKey(param)) {
            result = "\n" + "You can't take this." + "\n";
        }

        else {
            result = "\n" + "You can't see any item like this" + "\n";
        }

        return result;

    }

    public static String playerMove(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();

        String result;

        // If player moves north and next room exists, change room
        if ((param.equals("N") || param.equals("north")) && currRoom.getNorth() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getNorth()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // If player moves south and next room exists, change room
        else if ((param.equals("S") || param.equals("south")) && currRoom.getSouth() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getSouth()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // If player moves east and next room exists, change room
        else if ((param.equals("E") || param.equals("east")) && currRoom.getEast() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getEast()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // If player moves west and next room exists, change room
        else if ((param.equals("W") || param.equals("west")) && currRoom.getWest() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getWest()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // Otherwise, if direction or room are invalid, notify player
        else {
            result = "\n" + "You can't move in this direction." + "\n";
        }

        return result;

    }

    public static String playerUse(String param, GameState state) {

        Player player = state.getCurrPlayer();

        String result;

        // If player uses diary and it exists, print following message
        if (param.equals("Diary") && player.getInv().containsKey(param)) {
            result = "\n" + "The diary is locked!" + "\n";
        }

        // If player uses diary and it exists, print following message
        else if (param.equals("Spellbook") && player.getInv().containsKey(param)) {
            result = "\n" + "Within the book, you can make out one spell of interest: \"Light as a feather.\"" + "\n";
        }

        else {
            result = "\n" + "You do not have this item!" + "\n";
        }

        return result;

    }

}
