package com.github.scholaraj.textbasedAdventure.core.logic;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// Class for reading files
public class ReadData {

    /*public static Room readLvData() {

    }*/

    // Method to read item data
    public static Item readItem(String itemName) {

        // Try with resources block
        try (BufferedReader itemReader = new BufferedReader(new FileReader("items.txt"))) {

            // Item variable declaration
            Item item;

            // Initializes itemDesc with empty String
            String itemDesc = "";

            // Retrieves first line from itemReader
            String currLine = itemReader.readLine();

            // While loop to iterate through file
            while (currLine != null) {

                // If item name is found in file, retrieve data
                if (itemName.equals(currLine)) {

                    // Retrieves next line from itemReader
                    currLine = itemReader.readLine();

                    // While not at end of item's data, keep iterating until all data is retrieved
                    while (!currLine.equals("End")) {

                        // Concatenate itemDesc with currLine
                        itemDesc += currLine + " ";

                        // Retrieves next line from itemReader
                        currLine = itemReader.readLine();

                    }

                }

                // Retrieves next line from itemReader
                currLine = itemReader.readLine();

            }

            /* Ternary operator: if item description is not empty, create new Item object, 
            otherwise assign null to item variable */
            item = (!itemDesc.isEmpty()) ? new Item(itemName, itemDesc) : null;

            return item;

        }

        // Catch block
        catch (IOException error) {

            return null;

        }

    }

    // Method to read entity data
    public static Obj readObj(String objName) {

        // Try with resources block
        try (BufferedReader objReader = new BufferedReader(new FileReader("obj.txt"))) {

            // Entity variable declaration
            Obj obj;

            // Initializes objDesc with empty String
            String objDesc = "";
            // Initializes objType with empty String
            String objType = "";

            // Retrieves first line from objReader
            String currLine = objReader.readLine();

            // While loop to iterate through file
            while (currLine != null) {

                // If entity name is found in file, retrieve data
                if (objName.equals(currLine)) {

                    // Retrieves next line from objReader
                    currLine = objReader.readLine();

                    // While not at end of entity's data, keep iterating until all data is retrieved
                    while (currLine.equals("End")) {

                        // If currLine is type, remove "Type: " String and assign data to objType 
                        if (currLine.contains("Type: ")) {
                            currLine.replace("Type: ", "");
                            objType = currLine;
                        }

                        // Otherwise, concatenate objDesc with currLine
                        else {
                            objDesc += currLine + " ";
                        }

                        // Retrieves next line from objReader
                        objReader.readLine();

                    }

                }

                // Retrieves next line from objReader
                currLine = objReader.readLine();

            }

            /* Ternary operator: if entity description and type are not empty, create 
            new Obj object, otherwise assign null to obj variable */
            obj = (!objDesc.isEmpty() && !objType.isEmpty()) ? new Obj(objName, objDesc, objType) : null;

            return obj;

        }

        // Catch block
        catch (IOException error) {

            return null;

        }

    }

}
