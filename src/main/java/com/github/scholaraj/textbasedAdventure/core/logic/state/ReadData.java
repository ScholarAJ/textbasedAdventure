package com.github.scholaraj.textbasedAdventure.core.logic.state;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.ArrayList;
import java.util.HashMap;

/* NOTE: When pulling data from a file, be extra cautious of trailing whitespace! 
Unnecessary whitespace can lead to unexpected output! */

// Class for reading files
public class ReadData {

    // Method to read room data

    public static HashMap<String, Room> readLvData(ArrayList<Item> itemList, ArrayList<Obj> objList) {

        try (BufferedReader roomReader = new BufferedReader(new FileReader("src/main/resources/com/github/scholaraj/textbasedAdventure/rooms.txt"))) {
            
            // HashMap to store each room's data
            HashMap<String, Room> gameMap = new HashMap<String, Room>();

            String roomName = "";
            String roomDesc = "";

            String northAdj = null;
            String southAdj = null;
            String eastAdj = null;
            String westAdj = null;

            String[] objNames = null;
            String[] itemNames = null;

            String currLine = roomReader.readLine();

            // While loop to iterate through file
            while (currLine != null) {

                if (!currLine.equals("")) {

                    roomName = currLine;

                    currLine = roomReader.readLine();

                    // While not at end of room's data, keep iterating until all data is retrieved
                    while (!currLine.equals("End")) {

                        // If currLine is adjacent rooms, remove "Adjacent_Rooms: " String and assign adjacent room data 
                        if (currLine.contains("Adjacent_Rooms: ")) {

                            currLine = currLine.replace("Adjacent_Rooms: ", "");

                            String[] adjacentRooms = currLine.split(", ");

                            for (int i = 0; i < adjacentRooms.length; i++) {

                                if (adjacentRooms[i].contains("N- ")) {
                                    adjacentRooms[i] = adjacentRooms[i].replace("N- ", "");
                                    northAdj = adjacentRooms[i];
                                }

                                else if (adjacentRooms[i].contains("S- ")) {
                                    adjacentRooms[i] = adjacentRooms[i].replace("S- ", "");
                                    southAdj = adjacentRooms[i];
                                }

                                else if (adjacentRooms[i].contains("E- ")) {
                                    adjacentRooms[i] = adjacentRooms[i].replace("E- ", "");
                                    eastAdj = adjacentRooms[i];
                                }

                                else if (adjacentRooms[i].contains("W- ")) {
                                    adjacentRooms[i] = adjacentRooms[i].replace("W- ", "");
                                    westAdj = adjacentRooms[i];
                                }

                            }

                        }

                        // Else if currLine is environment data, remove "Environment: " String and store in objNames 
                        else if (currLine.contains("Environment: ")) {

                            currLine = currLine.replace("Environment: ", "");

                            objNames = currLine.split(", ");

                        }

                        // Else if currLine is inventory data, remove "Inventory: " String and store in itemNames 
                        else if (currLine.contains("Inventory: ")) {

                            currLine = currLine.replace("Inventory: ", "");

                            if (!currLine.equals("None")) itemNames = currLine.split(", ");

                        }

                        // Otherwise, concatenate roomDesc with currLine
                        else {

                            // If room's description is not currently empty, add space for next line
                            if (!roomDesc.isEmpty()) roomDesc += " ";

                            roomDesc += currLine;
                        }

                        currLine = roomReader.readLine();

                    }

                    roomName = roomName.trim();
                    roomDesc = roomDesc.trim();

                    Room room = new Room(roomName, roomDesc);

                    // If array of item names is not null, add items to room's inventory
                    if (itemNames != null) {

                        for (String name : itemNames) {
                            for (Item item : itemList) {
                                if (item.getName().equals(name)) room.addRoomItem(item);
                            }
                        }

                    }
                    
                    // If array of obj names is not null, add entities to room's environment
                    if (objNames != null) {

                        for (String name : objNames) {
                            for (Obj obj : objList) {
                                if (obj.getName().equals(name)) room.addRoomObj(obj);
                            }
                        }

                    }

                    if (northAdj != null) room.setNorth(northAdj);

                    if (southAdj != null) room.setSouth(southAdj);

                    if (eastAdj != null) room.setEast(eastAdj);

                    if (westAdj != null) room.setWest(westAdj);

                    // Add new room data to game's map
                    gameMap.put(room.getRoomName(), room);

                    // Reset variables for next loop
                    roomName = ""; roomDesc = "";
                    northAdj = null; southAdj = null; eastAdj = null; westAdj = null; objNames = null; itemNames = null;

                }

                currLine = roomReader.readLine();

            }

            return gameMap;

        }

        catch (IOException error) {

            error.printStackTrace();

            return null;

        }

    }

    // Method to read item data
    public static ArrayList<Item> readItems() {

        // Try with resources block
        try (BufferedReader itemReader = new BufferedReader(new FileReader("src/main/resources/com/github/scholaraj/textbasedAdventure/items.txt"))) {

            // Initializes Item ArrayList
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
    public static ArrayList<Obj> readObjs() {

        // Try with resources block
        try (BufferedReader objReader = new BufferedReader(new FileReader("src/main/resources/com/github/scholaraj/textbasedAdventure/obj.txt"))) {

            // Initializes Obj ArrayList
            ArrayList<Obj> objList = new ArrayList<Obj>();

            // Initializes objName with empty String
            String objName = ""; 

            // Initializes objDesc with empty String
            String objDesc = "";

            // Initializes objType with empty String
            String objType = "";

            // Retrieves first line from objReader
            String currLine = objReader.readLine();

            // While loop to iterate through file
            while (currLine != null) {

                if (!currLine.equals("")) {

                    // Assigns name stored in currLine to objName
                    objName = currLine;

                    // Retrieves next line from objReader
                    currLine = objReader.readLine();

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

                    // Trim whitespace for objName, objDesc, and objType
                    objName = objName.trim();
                    objDesc = objDesc.trim();
                    objType = objType.trim();

                    // Create new Obj object with objName, objDesc, and objType Strings
                    Obj obj = new Obj(objName, objDesc, objType);

                    // Add new entity to ArrayList
                    objList.add(obj);

                    // Clear objDesc for next loop
                    objDesc = "";

                }

                // Retrieves next line from objReader
                currLine = objReader.readLine();

            }

            // Closes BufferedReader
            objReader.close();

            return objList;

        }

        // Catch block
        catch (IOException error) {

            error.printStackTrace();

            return null;

        }

    }

}
