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
        System.out.println("\n" + gameMap.get("Forest").getRoomDesc());

        System.out.print(currPlayer.getName() + " > ");
        userInput = scnr.nextLine();
        userInput = userInput.trim();

        // Read user input while command is not quit
        while (!userInput.equals("quit") && !userInput.equals("QUIT")) {

            if (validateInput(userInput)) {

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

        // If player uses look command, check for valid entity
        if (input.toLowerCase().contains("look") || input.toLowerCase().contains("look at")) {

            // If player looks at troll, print troll's description
            if ((input.equalsIgnoreCase("look troll") || input.equalsIgnoreCase("look at troll")) && objList.containsKey("Troll")) {
                System.out.println("\n" + objList.get("Troll").getDesc());
            }

            // Else if player looks at tree, print tree's description
            else if ((input.equalsIgnoreCase("look tree") || input.equalsIgnoreCase("look at tree")) && objList.containsKey("Tree")) {
                System.out.println("\n" + objList.get("Tree").getDesc());
            }

            // Else if player looks at stone, print stone's description
            else if ((input.equalsIgnoreCase("look stone") || input.equalsIgnoreCase("look at stone")) && objList.containsKey("Stone")) {
                System.out.println("\n" + objList.get("Stone").getDesc());
            }

            // Else if player looks at diary, prompt player to take it
            else if (input.equalsIgnoreCase("look diary") || input.equalsIgnoreCase("look at diary")) {
                System.out.println("\n" + "You can see a diary lying on the ground. Perhaps you should take it?");
            }

            // Otherwise, if no valid entity exists, notify player
            else {
                System.out.println("You can't see anything like this in your surroundings.");
            }

        }

        else if (input.toLowerCase().contains("move")) {

            if (input.toUpperCase().contains("N") || input.toLowerCase().contains("north")) {

            }

            else if (input.toUpperCase().contains("S") || input.toLowerCase().contains("south")) {
                
            }

            else if (input.toUpperCase().contains("E") || input.toLowerCase().contains("east")) {
                
            }

        }

    }

}
