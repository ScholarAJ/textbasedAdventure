package com.github.scholaraj.textbasedAdventure;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

import com.github.scholaraj.textbasedAdventure.core.cmd.*;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.*;

public class App {
    
    public static void main(String[] args) {

        // Reading in game data...
        HashMap<String, Item> itemList = ReadData.readItems();
        HashMap<String, Obj> objList = ReadData.readObjs();
        HashMap<String, Room> gameMap = ReadData.readLvData(itemList, objList);

        Scanner scnr = new Scanner(System.in);

        // Prompt for player to enter their name
        System.out.println("Hello player. What is your name?");

        String userInput = scnr.nextLine();
        userInput = userInput.trim();

        Player currPlayer = new Player(userInput, gameMap.get("Forest"));

        // Welcome message
        System.out.println("\n" + "Welcome, " + currPlayer.getName() + "!");

        GameState state = new GameState(gameMap, currPlayer);

        // Print room's description
        System.out.println("\n" + gameMap.get("Forest").getRoomDesc() + "\n");

        System.out.print(currPlayer.getName() + " > ");
        userInput = scnr.nextLine();
        userInput = userInput.trim();

        // Read user input while command is not quit
        while (!userInput.equals("quit") && !userInput.equals("QUIT")) {

            if (validateInput(userInput)) {
                forestLogic(state, userInput);
            }

            System.out.print(currPlayer.getName() + " > ");
            userInput = scnr.nextLine();
            userInput = userInput.trim();

        }

        scnr.close();

    }

    public static boolean validateInput(String input) {
        ArrayList<Token> tokenList = InputLexer.tokenize(input);
        return InputParser.parse(tokenList);
    }

    public static void forestLogic(GameState state, String input) {

        HashMap<String, Item> itemList = state.getCurrPlayer().getLastRoom().getRoomInv();
        HashMap<String, Obj> objList = state.getCurrPlayer().getLastRoom().getRoomEnv();

        Player player = state.getCurrPlayer();
        Room currRoom = player.getLastRoom();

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

        // Else if player uses move command, check for valid directional input
        else if (input.toLowerCase().contains("move")) {

            // If player moves north and next room exists, change room
            if ((input.toUpperCase().contains("N") || input.toLowerCase().contains("north")) && currRoom.getNorth() != null) {
                
                // Change's player's current room
                state.moveRoom(state.getMap().get(currRoom.getNorth()));

                // Assigns currRoom with next room entered
                currRoom = player.getLastRoom();

                System.out.println("\n" + currRoom.getRoomDesc() + "\n");
            }

            // Otherwise, if directioin or room are invalid, notify player
            else {
                System.out.println("\n" + "You can't move in this direction." + "\n");
            }

        }

        // Else if player uses take command, check if valid item exists
        else if (input.toLowerCase().contains("take")) {
            
            // If player takes diary and item exists, add it to inventory
            if(input.equalsIgnoreCase("take diary") && itemList.containsKey("Lckd_Diary")) {
                System.out.println("\n" + "You now have the locked diary!" + "\n");
                state.getCurrPlayer().addItem(currRoom.removeRoomItem("Lckd_Diary"));
            }

            // Otherwise, notify player that item cannot be taken
            else {
                System.out.println("\n" + "You can't take this." + "\n");
            }

        }

        // Else if player uses use command, check for item in inventory
        else if (input.toLowerCase().contains("use")) {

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

        else {
            System.out.println("\n" + "Invalid command." + "\n");
        }

    }

}
