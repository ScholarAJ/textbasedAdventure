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
                
                if (userInput.toLowerCase().contains("look") || userInput.toLowerCase().contains("look at")) {

                }

                else if (userInput.toLowerCase().contains("take")) { 

                }

                else if (userInput.toLowerCase().contains("move")) {

                }

                else if (userInput.toLowerCase().contains("use")) {

                }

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

}
