package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.ReadData;

import java.util.HashMap;

public class TestReadData {

    /* Test class for ReadData */
    
    // Method to test reading item data
    @Test 
    void testReadItems() {

        assertAll("Item data retrieval", 

            () -> {

                HashMap<String, Item> testMap = ReadData.readItems();

                assertNotNull(testMap);

                assertFalse(testMap.isEmpty());

            }

        );

    }

    // Method to test reading entity data
    @Test 
    void testReadObjs() {

        assertAll("Entity data retrieval", 
        
            () -> {

                HashMap<String, Obj> testMap = ReadData.readObjs();

                assertNotNull(testMap);

                assertFalse(testMap.isEmpty());

            }
            
        );

    }

    // Method to test reading room data
    @Test 
    void testReadRooms() {

        assertAll("Room data retrieval", 

            () -> {

                HashMap<String, Item> itemList = ReadData.readItems();
                HashMap<String, Obj> objList = ReadData.readObjs();

                HashMap<String, Room> gameMap = ReadData.readLvData(itemList, objList);

                assertNotNull(gameMap);

                assertFalse(gameMap.isEmpty());

            }
    
        );

    }


}
