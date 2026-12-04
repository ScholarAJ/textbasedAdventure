package com.github.scholaraj.textbasedAdventure.core.logic;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.ArrayList;

/* NOTE: When pulling data from a file, be extra cautious of trailing whitespace! 
Unnecessary whitespace can lead to unexpected output! */

// Class for reading files
public class ReadData {

    /*public static Room readLvData() {

    }*/

    // Method to read item data
    public static ArrayList<Item> readItems() {

        // Try with resources block
        // Note: Need to edit later to use getResourceAsStream()
        try (BufferedReader itemReader = new BufferedReader(new FileReader("src/main/resources/com/github/scholaraj/textbasedAdventure/items.txt"))) {

            // Initialize Item ArrayList
            ArrayList<Item> itemList = new ArrayList<Item>();

            // Initializes itemDesc with empty String
            String itemDesc = "";

            // Initializes itemName with empty STring
            String itemName = "";

            // Retrieves first line from itemReader
            String currLine = itemReader.readLine();

            // While loop to iterate through file
            while (currLine != null) {
                
                if (!currLine.equals("")) {

                    // Assign name stored in currLine to itemName
                    itemName = currLine;

                    // Retrieves next line from itemReader
                    currLine = itemReader.readLine();

                    // While not at end of item's data, keep iterating until all data is retrieved
                    while (!currLine.equals("End")) {

                        // If item's description is not currently empty, add space for next line
                        if (!itemDesc.isEmpty()) itemDesc += " ";

                        // Concatenate itemDesc with currLine
                        itemDesc += currLine;

                        // Retrieves next line from itemReader
                        currLine = itemReader.readLine();

                    }

                    // Trim whitespace for both itemName and itemDesc
                    itemName = itemName.trim();
                    itemDesc = itemDesc.trim();

                    // Create a new Item object with itemName and itemDesc Strings
                    Item item = new Item(itemName, itemDesc);

                    // Add new item to ArrayList
                    itemList.add(item);

                    // Clear itemDesc for next loop
                    itemDesc = "";

                }

                // Retrieves next line from itemReader
                currLine = itemReader.readLine();

            }

            // Closes BufferedReader
            itemReader.close();

            return itemList;

        }

        // Catch block
        catch (IOException error) {

            error.printStackTrace();

            return null;

        }

    }

    // Method to read entity data
    public static Obj readObj(String objName) {

        // Try with resources block
        // Note: Need to edit later to use getResourceAsStream()
        try (BufferedReader objReader = new BufferedReader(new FileReader("src/main/resources/com/github/scholaraj/textbasedAdventure/obj.txt"))) {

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
                    currLine = objReader.readLine().trim();

                    // While not at end of entity's data, keep iterating until all data is retrieved
                    while (!currLine.equals("End")) {

                        // If currLine is type, remove "Type: " String and assign data to objType 
                        if (currLine.contains("Type: ")) {
                            currLine = currLine.replace("Type: ", "");
                            objType = currLine;
                        }

                        // Otherwise, concatenate objDesc with currLine
                        else {

                            // If entity's description is not currently empty, add space for next line
                            if (!objDesc.isEmpty()) objDesc += " ";

                            objDesc += currLine;
                        }

                        // Retrieves next line from objReader
                        currLine = objReader.readLine();

                    }

                }

                // Retrieves next line from objReader
                currLine = objReader.readLine();

            }

            // Trims leading and trailing whitespace
            objDesc = objDesc.trim();

            /* Ternary operator: if entity description and type are not empty, create 
            new Obj object, otherwise assign null to obj variable */
            obj = (!objDesc.isEmpty() && !objType.isEmpty()) ? new Obj(objName, objDesc, objType) : null;

            // Closes BufferedReader
            objReader.close();

            return obj;

        }

        // Catch block
        catch (IOException error) {

            error.printStackTrace();

            return null;

        }

    }

}
