package com.github.scholaraj.textbasedAdventure;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

import com.github.scholaraj.textbasedAdventure.core.cmd.*;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.*;
import com.github.scholaraj.textbasedAdventure.core.logic.GameLogic;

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

        if (!userInput.equalsIgnoreCase("quit")) {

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
            while (!userInput.equalsIgnoreCase("quit")) {

                String result = "";

                if (validateInput(userInput)) {
                    
                    // Response to player's look at command
                    if (userInput.toLowerCase().contains("look at")) {
                        String param = userInput.toLowerCase().replace("look at ", "");
                        param = formatParam(param);
                        result = GameLogic.playerLook(param, state);
                    }

                    // Response to player's look command
                    else if (userInput.toLowerCase().contains("look")) {
                        String param = userInput.toLowerCase().replace("look ", "");
                        param = formatParam(param);
                        result = GameLogic.playerLook(param, state);
                    }

                    // Response to player's take command
                    else if (userInput.toLowerCase().contains("take")) { 
                        String param = userInput.toLowerCase().replace("take ", "");
                        param = formatParam(param);
                        result = GameLogic.playerTake(param, state);
                    }

                    // Response to player's move command
                    else if (userInput.toLowerCase().contains("move")) {
                        String param = userInput.toLowerCase().replace("move ", "");
                        param = formatParam(param);
                        result = GameLogic.playerMove(param, state);
                    }

                    // Response to player's use command
                    else if (userInput.toLowerCase().contains("use")) {

                        String param = userInput.toLowerCase().replace("use ", "");
                        param = formatParam(param);

                        // If player uses item for which target is not required, invoke playerUse(param, state)
                        if (param.equals("Diary") || param.equals("Spellbook") || param.equals("Torch")) {
                            result = GameLogic.playerUse(param, state);
                        }

                        // Otherwise, invoke playerUse(param, scnr, state)
                        else {
                            result = GameLogic.playerUse(param, scnr, state);
                        }

                    }

                }

                // Response to player's invalid command
                else {
                    result = "\n" + "Invalid command." + "\n";
                }

                System.out.println(result);

                if (result.contains("You have died!")) {

                    System.out.println("Would you like to try again? (y/n)" + "\n");

                    userInput = scnr.nextLine();
                    userInput = userInput.trim();

                    // Loop until user provides correct input, otherwise print error message
                    while (!userInput.equalsIgnoreCase("y") && !userInput.equalsIgnoreCase("n")) {

                        if (userInput.equalsIgnoreCase("y") || userInput.equalsIgnoreCase("n")) {
                            break;
                        }

                        else {
                            System.out.println("\n" + "Invalid command" + "\n");
                        }

                        userInput = scnr.nextLine();
                        userInput = userInput.trim();

                    }

                    if (userInput.equalsIgnoreCase("n")) {
                        break;
                    }

                    else {
                        System.out.println("\n" + currPlayer.getLastRoom().getRoomDesc() + "\n");
                    }
                    
                }

                // Retrieve user's next command
                System.out.print(currPlayer.getName() + " > ");
                userInput = scnr.nextLine();
                userInput = userInput.trim();

            }

        }

        // Important to close Scanner to avoid resource leak
        scnr.close();

    }

    // Method to process user input String through lexer and parser
    public static boolean validateInput(String input) {
        ArrayList<Token> tokenList = InputLexer.tokenize(input);
        return InputParser.parse(tokenList);
    }

    // Formats command parameters before sending to GameLogic
    public static String formatParam(String param) {

        if (param.length() == 1) {

            if (param.equals("n")) {
                param = param.toUpperCase();
            }

            else if (param.equals("s")) {
                param = param.toUpperCase();
            }

            else if (param.equals("e")) {
                param = param.toUpperCase();
            }

            else if (param.equals("w")) {
                param = param.toUpperCase();
            }

        }

        else {

            if (param.equals("NORTH")) {
                param = param.toLowerCase();
            }

            else if (param.equals("SOUTH")) {
                param = param.toLowerCase();
            }

            else if (param.equals("EAST")) {
                param = param.toLowerCase();
            }

            else if (param.equals("WEST")) {
                param = param.toLowerCase();
            }

            else if (!param.equals("north") && !param.equals("south") && !param.equals("east") && !param.equals("west")) {

                // If param contains whitespace, replace with underscores
                if (param.contains(" ")) {

                    param = param.replace(" ", "_");

                    // If param is all lowercase, capitalize both words 
                    if (param.matches("[a-z]+_[a-z]+")) {

                        int firstLetter = 0;
                        int secondLetter = param.indexOf("_") + 1;

                        // Create capitalized version of first word
                        String capitalized = param.substring(firstLetter, firstLetter + 1);
                        capitalized = capitalized.toUpperCase();

                        // Replace first word with capitalized version
                        param = param.replaceFirst(param.substring(firstLetter, firstLetter + 1), capitalized);

                        // Create capitalized version of second word
                        capitalized = param.substring(secondLetter, secondLetter + 1);
                        capitalized = capitalized.toUpperCase();

                        // Replace second word with capitalized version
                        param = param.replaceFirst(param.substring(secondLetter, secondLetter + 1), capitalized);

                    }

                    // If param is all uppercase, turn remaining letters of both words lowercase 
                    else if (param.matches("[A-Z]+_[A-Z]+")) {

                        int firstLetter = 0;
                        int secondLetter = param.indexOf("_") + 1;

                        // Create capitalized version of first word
                        String lowercase = param.substring(firstLetter + 1, param.indexOf("_"));
                        lowercase = lowercase.toLowerCase();

                        // Replace remaining letters of first word with lowercase version
                        param = param.replaceFirst(param.substring(firstLetter + 1, param.indexOf("_")), lowercase);

                        // Create capitalized version of second word
                        lowercase = param.substring(secondLetter + 1);
                        lowercase = lowercase.toLowerCase();

                        // Replace second word with capitalized version
                        param = param.replaceFirst(param.substring(secondLetter + 1), lowercase);

                    }

                    // If param is uppercase with number, turn remaining letters of word lowercase 
                    else if (param.matches("[A-Z]+_[0-9]+")) {

                        int firstLetter = 0;

                        // Create capitalized version of word
                        String lowercase = param.substring(firstLetter + 1, param.indexOf("_"));
                        lowercase = lowercase.toLowerCase();

                        // Replace remaining letters of word with lowercase version
                        param = param.replaceFirst(param.substring(firstLetter + 1, param.indexOf("_")), lowercase);

                    }

                    // If param is lowercase with number, capitalize word 
                    else if (param.matches("[a-z]+_[0-9]+")) {

                        int firstLetter = 0;

                        // Create capitalized version of word
                        String capitalized = param.substring(firstLetter, firstLetter + 1);
                        capitalized = capitalized.toUpperCase();

                        // Replace word with capitalized version
                        param = param.replaceFirst(param.substring(firstLetter, firstLetter + 1), capitalized);

                    }

                }

                // Otherwise, capitalize only first letter of first word
                else {

                    // If param is uppercase, turn remaining letters lowercase 
                    if (param.matches("[A-Z]+")) {

                        int firstLetter = 0;

                        // Create capitalized version of word
                        String lowercase = param.substring(firstLetter + 1);
                        lowercase = lowercase.toLowerCase();

                        // Replace remaining letters of word with lowercase version
                        param = param.replaceFirst(param.substring(firstLetter + 1), lowercase);

                    }

                    // If param is lowercase, capitalize
                    else if (param.matches("[a-z]+")) {

                        int firstLetter = 0;

                        // Create capitalized version of word
                        String capitalized = param.substring(firstLetter, firstLetter + 1);
                        capitalized = capitalized.toUpperCase();

                        // Replace word with capitalized version
                        param = param.replaceFirst(param.substring(firstLetter, firstLetter + 1), capitalized);

                    }

                }

            }

        }

        return param;

    }

}
