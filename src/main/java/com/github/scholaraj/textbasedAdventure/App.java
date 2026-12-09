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
        ArrayList<Item> itemList = ReadData.readItems();
        ArrayList<Obj> objList = ReadData.readObjs();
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

        ArrayList<Item> itemList = state.getCurrPlayer().getLastRoom().getRoomInv();
        ArrayList<Obj> objList = state.getCurrPlayer().getLastRoom().getRoomEnv();

        if (input.toLowerCase().contains("look") || input.toLowerCase().contains("look at")) {

            if (input.equalsIgnoreCase("look troll") || input.equalsIgnoreCase("look at troll")) {
                
                Obj Troll;

                for (Obj obj : objList) {
                    if (obj.getName().equals("Troll")) {

                    }
                }

                System.out.println("\n" + );
                
            }

            else if (input.equalsIgnoreCase("look tree") || input.equalsIgnoreCase("look at tree")) {
                
            }

            else if (input.equalsIgnoreCase("look stone") || input.equalsIgnoreCase("look at stone")) {
                
            }

            else if (input.equalsIgnoreCase("look diary") || input.equalsIgnoreCase("look at diary")) {
                
            }

            else {
                System.out.println("You can't see anything like this in your surroundings.");
            }
        }

    }

}
