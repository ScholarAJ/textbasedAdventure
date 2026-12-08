package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.github.scholaraj.textbasedAdventure.core.logic.ReadData;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.util.ArrayList;
import java.util.HashMap;

public class TestReadData {

    /* Test class for ReadData */
    
    // Method to test reading item data
    @Test 
    void testReadItems() {

        assertAll("Item data retrieval", 

            () -> {

                ArrayList<Item> testList = ReadData.readItems();

                assertNotNull(testList);

                assertFalse(testList.isEmpty());

            }

        );

    }

    // Method to test reading entity data
    @Test 
    void testReadObjs() {

        assertAll("Entity data retrieval", 
        
            () -> {

                ArrayList<Obj> testList = ReadData.readObjs();

                assertNotNull(testList);

                assertFalse(testList.isEmpty());

            }
            
        );

    }

    // Method to test reading room data
    @Test 
    void testReadRooms() {

        assertAll("Room data retrieval", 

            () -> {

                ArrayList<Item> itemList = ReadData.readItems();
                ArrayList<Obj> objList = ReadData.readObjs();

                HashMap<String, Room> gameMap = ReadData.readLvData(itemList, objList);

                assertNotNull(gameMap);

                assertFalse(gameMap.isEmpty());

                String[] roomNames = new String[8];

                roomNames[0] = "Forest";
                roomNames[1] = "Courtyard";
                roomNames[2] = "Lake";
                roomNames[3] = "1st_Floor";
                roomNames[4] = "Art_Gallery";
                roomNames[5] = "Cellar";
                roomNames[6] = "2nd_Floor";
                roomNames[7] = "Mirror_Room";

                for (String name : roomNames) System.out.println(gameMap.get(name) + "\n");

            }
    
        );

    }


}
