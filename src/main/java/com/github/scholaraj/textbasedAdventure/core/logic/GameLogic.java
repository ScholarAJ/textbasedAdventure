package com.github.scholaraj.textbasedAdventure.core.logic;

import java.util.HashMap;
import java.util.Scanner;

import com.github.scholaraj.textbasedAdventure.App;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Item;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Obj;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Player;
import com.github.scholaraj.textbasedAdventure.core.logic.data.Room;
import com.github.scholaraj.textbasedAdventure.core.logic.state.GameState;
import com.github.scholaraj.textbasedAdventure.core.logic.state.ReadData;

public class GameLogic {

    public static String playerLook(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();
        HashMap<String, Obj> objList = currRoom.getRoomEnv(); 
        HashMap<String, Item> itemList = currRoom.getRoomInv(); 

        // Default message if no entity or item is found
        String result = "\n" + "You can't see anything like this in your surroundings." + "\n";

        // If player looks at octagonal key before it is revealed, reject action
        if (param.equals("Octagonal_Key") && itemList.containsKey("Octagonal_Key")) {
            result = "\n" + "You can't see anything like this in your surroundings." + "\n";
        }

        // else if player looks at key 2 before it is revealed, reject action
        else if (param.equals("Key_2") && itemList.containsKey("Key_2")) {
            result = "\n" + "You can't see anything like this in your surroundings." + "\n";
        }

        // Else if player looks at trident or diamond tear, continue
        else if ((param.equals("Trident") || param.equals("Diamond_Tear")) && objList.containsKey("Chest")) {

            // If player has unlocked chest, allow player to see items
            if (objList.get("Chest").getDesc().equals("Now that the padlock and chain are removed, you open the lid "
            + "of the chest. Inside, you find a large cyan trident and a small tear-shaped diamond.")) {

                // If player looks at item in room, print item's description
                if ((itemList.containsKey(param))) {
                    result = "\n" + itemList.get(param).getDesc() + "\n";
                }

                // Otherwise if player looks at item in inventory, print item's description
                else if ((player.getInv().containsKey(param))) {
                    result = "\n" + player.getInv().get(param).getDesc() + "\n";
                }

            }
            
            // Otherwise, notify player item does not exist
            else {
                result = "\n" + "You can't see anything like this in your surroundings." + "\n";
            }

        }

        // Else if player looks at chest, continue
        else if (param.equals("Chest") && objList.containsKey(param)) {

            // If chest has been unlocked, notify player of new items
            if (objList.get("Chest").getDesc().equals("Now that the padlock and chain are removed, you open the lid "
            + "of the chest. Inside, you find a large cyan trident and a small tear-shaped diamond.")) {

                result = "\n" + objList.get(param).getDesc() + "\n" + "You now have the Trident" + "!" + "\n"
                + "You now have the Diamond_Tear" + "!" + "\n";

                state.obtainItem("Trident");
                state.obtainItem("Diamond_Tear");

                state.updateObj(param, "The chest is now empty.");

            }

            // Otherwise, print normal description of chest
            else {
                result = "\n" + objList.get(param).getDesc() + "\n";
            }

        }

        // Else if player looks at key 1 before it is revealed, reject action
        else if (param.equals("Key_1") && itemList.containsKey("Key_1")) {
            result = "\n" + "You can't see anything like this in your surroundings." + "\n";
        }

        // Else if player looks at stone, print stone's description and give player key 1
        else if (param.equals("Stone") && (objList.containsKey(param)) && !(objList.get("Stone").getDesc().equals("You have removed the key from beneath the stone."))) {
            result = "\n" + objList.get(param).getDesc() + "\n" + "You now have the Key_1" + "!" + "\n";
            state.obtainItem("Key_1");
            state.updateObj(param, "You have removed the key from beneath the stone.");
        }

        // Else if player looks at existing entity, print entity's description
        else if ((objList.containsKey(param))) {
            result = "\n" + objList.get(param).getDesc() + "\n";
        }

        // Else if player looks at item in room, print item's description
        else if ((itemList.containsKey(param))) {
            result = "\n" + itemList.get(param).getDesc() + "\n";
        }

        // Else if player looks at item in inventory, print item's description
        else if ((player.getInv().containsKey(param))) {
            result = "\n" + player.getInv().get(param).getDesc() + "\n";
        }

        return result;
        
    }

    public static String playerTake(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();
        HashMap<String, Obj> objList = currRoom.getRoomEnv(); 
        HashMap<String, Item> itemList = currRoom.getRoomInv();
        
        String result;

        // If player takes octagonal key before cutting canvas, reject action
        if (param.equals("Octagonal_Key") && objList.containsKey("Blank_Canvas")) {
            result = "\n" + "You can't take this." + "\n";
        }

        // Else if player takes trident or diamond before digging up chest or unlocking it, reject action
        else if ((param.equals("Trident") || param.equals("Diamond_Tear")) && objList.containsKey("Chest")) {
            result = "\n" + "You can't take this." + "\n";
        }

        // Else if player takes key 1 before checking stone, reject action
        else if (param.equals("Key_1") && objList.containsKey("Stone")) {
            result = "\n" + "You can't take this." + "\n";
        }

        // Else if player takes key 2 before spearing fish, reject action
        else if (param.equals("Key_2") && objList.containsKey("Fish")) {
            result = "\n" + "You can't take this." + "\n";
        }

        // Else if player takes item and item exists, add it to inventory
        else if(itemList.containsKey(param)) {
            result = "\n" + "You now have the " + param + "!" + "\n";
            state.obtainItem(param);
        }

        // Otherwise, notify player that item cannot be taken
        else {
            result = "\n" + "You can't take this." + "\n";
        }

        return result;

    }

    public static String playerMove(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();

        String result;

        // If player attempts to move west in Courtyard, print death message
        if ((param.equals("W") || param.equals("west")) && currRoom.getRoomName().equals("Courtyard")) {
            result = "\n" + "As soon as you attempt to cross the bridge, the fragile cobblestone crumbles from beneath your feet!" + 
            "\n" + "\n" + "You have died!" + "\n";
        }

        else if ((param.equals("N") || param.equals("north")) && currRoom.getRoomName().equals("1st_Floor")) {
            result = "\n" + "The spruce door is locked." + "\n";
        }

        else if ((param.equals("W") || param.equals("west")) && currRoom.getRoomName().equals("1st_Floor")) {
            result = "\n" + "The star doors are tightly shut. You attempt to pry them open, but it looks like you need a key." + "\n";
        }

        // Else if player moves north and next room exists, change room
        else if ((param.equals("N") || param.equals("north")) && currRoom.getNorth() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getNorth()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // Else if player moves south and next room exists, change room
        else if ((param.equals("S") || param.equals("south")) && currRoom.getSouth() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getSouth()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // Else if player moves east and next room exists, change room
        else if ((param.equals("E") || param.equals("east")) && currRoom.getEast() != null) {
            
            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getEast()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            result = "\n" + currRoom.getRoomDesc() + "\n";
        }

        // Else if player moves west and next room exists, change room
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

    // Version of use without target
    public static String playerUse(String param, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();

        // Default message if no branch is entered
        String result = "\n" + "You do not have this item!" + "\n";

        // If player uses diary and item exists, print following message
        if (param.equals("Diary") && player.getInv().containsKey(param)) {
            result = "\n" + "The diary is locked!" + "\n";
        }

        // Else if player uses spellbook at castle bridge, print following message
        else if (param.equals("Spellbook") && player.getInv().containsKey(param) && currRoom.getRoomName().equals("Courtyard")) {

            result = "\n" + "You utter the words \"Light as a feather...\"" + " With a sudden woosh, you find yourself flying! " + 
            "You float straight over the crumbling bridge and enter through the castle doors!" + "\n";

            // Change's player's current room
            state.moveRoom(state.getMap().get(currRoom.getWest()));

            // Assigns currRoom with next room entered
            currRoom = player.getLastRoom();

            // Concatenate next room's description to result
            result += currRoom.getRoomDesc() + "\n";

        }

        // Else if player uses spellbook outside of usable area, print following message
        else if (param.equals("Spellbook") && player.getInv().containsKey(param)) {
            result = "\n" + "You see no need to cast a spell here." + "\n";
        }

        return result;

    }

    // Version of use with target
    public static String playerUse(String param, Scanner scnr, GameState state) {

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();

        // Default message if no branch is entered
        String result = "\n" + "You do not have this item!" + "\n";

        // Else if player uses trident and item exists, continue
        if (param.equals("Trident") && player.getInv().containsKey(param)) {

            // Ask player for target
            System.out.println("\n" + "What target do you wish to use this on?" + "\n");
            System.out.print(player.getName() + " > ");

            // Get user's response
            String userInput = scnr.nextLine();
            userInput = userInput.trim();
            userInput = App.formatParam(userInput);

            // If player uses trident on themselves, print warning message
            if (userInput.equals("Self")) {
                result = "\n" + "This course of action would be counterproductive." + "\n";
            }

            // Else if player uses trident on fish, print success message
            else if (userInput.equals("Fish") && currRoom.getRoomEnv().containsKey("Fish")) {
                result = "\n" + "As you attempt to spear the fish with the trident, something miraculous happens!" + 
                " The moment the three-pronged weapon touched the surface of the lake, the waters parted beneath it! " 
                + "The fish you were aiming for, now rendered motionless, was pierced by the trident easily." + 
                "You catch a glimpse of a golden key in the fish's mouth. Scooping it up, you pluck the key from " + 
                "The fish's mouth." + "\n" + "You now have the Key_2!" + "\n";
                state.obtainItem("Key_2");
                state.updateObj(userInput, "The fish floats dead in the water, no longer carrying a key in its mouth.");
            }

            // Else if player uses trident on troll, print death message
            else if (userInput.equals("Troll") && currRoom.getRoomEnv().containsKey("Troll")) {
                result = "\n" + "As you prepare to attack the troll, its eyes snap open suddenly! It grabs your arm and crushes your wrist painfully!"
                + " You barely have the chance to process what has happened before it smashes your head with its club!!" + "\n" + "\n" + "You have died!" + 
                "\n";
            }

            // Else if no valid target exists, notify player
            else if (!currRoom.getRoomEnv().containsKey(userInput)) {
                result = "\n" + "There is no such target in the immediate vicinity." + "\n";
            }

            // Otherwise, the trident yields no effect
            else {
                result = "\n" + "The " + param + " has no effect." + "\n";
            }

        }

        // Else if player uses shovel and item exists, continue
        else if (param.equals("Shovel") && player.getInv().containsKey(param)) {

            // Ask player for target
            System.out.println("\n" + "What target do you wish to use this on?" + "\n");
            System.out.print(player.getName() + " > ");

            // Get user's response
            String userInput = scnr.nextLine();
            userInput = userInput.trim();
            userInput = App.formatParam(userInput);

            if (userInput.equals("Chest") && currRoom.getRoomEnv().containsKey(userInput)) {

                String chestDesc = currRoom.getRoomEnv().get("Chest").getDesc();

                if (chestDesc.equals("There is a corner of a buried chest visible. You would have to dig it out "
                + "from the sand to inspect it closer.")) {

                    result = "\n" + "You dig deep, shoveling for a few minutes. " + 
                    "As you uncover the last patch of sand, you can clearly make out " + 
                    "a locked chest before you." + "\n";

                    String updatedDesc = "You can now see a locked chest unearthed from the sand. There is a "
                    + "heavy iron chain attached to the padlock, firmly constricting the lid. The chain appears rusted. " 
                    + "You could probably break it off with enough force."; 

                    state.updateObj(userInput, updatedDesc);

                }

                else if (chestDesc.equals("You can now see a locked chest unearthed from the sand. There is a "
                + "heavy iron chain attached to the padlock, firmly constricting the lid. The chain appears rusted. " 
                + "You could probably break it off with enough force.")) {

                    result = "\n" + "You bash the spade of your shovel against the rusted chain. With the applied force, " 
                    + "the chain breaks in two, sliding off the lid." + "\n";

                    String updatedDesc = "Now that the padlock and chain are removed, you open the lid " +
                    "of the chest. Inside, you find a large cyan trident and a small tear-shaped diamond.";
                    
                    state.updateObj(userInput, updatedDesc);

                }

                else {
                    result = "\n" + "The lock on the chest is already broken." + "\n";
                }

            }

            // Else if no valid target exists, notify player
            else if (!currRoom.getRoomEnv().containsKey(userInput)) {
                result = "\n" + "There is no such target in the immediate vicinity." + "\n";
            }

            // Otherwise, the shovel yields no effect
            else {
                result = "\n" + "The " + param + " has no effect." + "\n";
            }

        }

        // Else if player uses dagger and item exists, continue
        else if (param.equals("Dagger") && player.getInv().containsKey(param)) {

            // Ask player for target
            System.out.println("\n" + "What target do you wish to use this on?" + "\n");
            System.out.print(player.getName() + " > ");

            // Get user's response
            String userInput = scnr.nextLine();
            userInput = userInput.trim();
            userInput = App.formatParam(userInput);

            // If player uses dagger on themselves, print warning message
            if (userInput.equals("Self")) {
                result = "\n" + "This course of action would be counterproductive." + "\n";
            }

            // Else if player uses dagger on troll, print death message
            else if (userInput.equals("Troll") && currRoom.getRoomEnv().containsKey("Troll")) {
                result = "\n" + "As you prepare to attack the troll, its eyes snap open suddenly! It grabs your arm and crushes your wrist painfully!"
                + " You barely have the chance to process what has happened before it smashes your head with its club!!" + "\n" + "\n" + "You have died!" + 
                "\n";
            }

            // Else if no valid target exists, notify player
            else if (!currRoom.getRoomEnv().containsKey(userInput)) {
                result = "\n" + "There is no such target in the immediate vicinity." + "\n";
            }

            // Otherwise, the dagger yields no effect
            else {
                result = "\n" + "The " + param + " has no effect." + "\n";
            }

        }

        // Else if player uses key 1 and item exists, continue
        else if (param.equals("Key_1") && player.getInv().containsKey(param)) {

            // Ask player for target
            System.out.println("\n" + "What target do you wish to use this on?" + "\n");
            System.out.print(player.getName() + " > ");

            // Get user's response
            String userInput = scnr.nextLine();
            userInput = userInput.trim();
            userInput = App.formatParam(userInput);

            // If player uses key on diary, print success message
            if (userInput.equals("Diary")) {

                result = "\n" + "The key unlocks the diary with a click! It appears what you have found is actually a spellbook!" + "\n";

                // After player unlocks diary, replace diary item with spellbook
                player.removeItem("Diary");
                HashMap<String, Item> loadedItems = ReadData.readItems();
                player.addItem(loadedItems.get("Spellbook"));
            }

            // Else if player uses key on object without lock, print failure message
            else if (player.getInv().containsKey(userInput) || currRoom.getRoomEnv().containsKey(userInput)) {
                result = "\n" + "It won't open!" + "\n";
            }

            // Otherwise, if no valid target exists, notify player
            else {
                result = "\n" + "There is no such target in the immediate vicinity." + "\n";
            }

        }

        return result;

    }

}
