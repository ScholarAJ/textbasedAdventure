package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.github.scholaraj.textbasedAdventure.core.logic.ReadData;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.util.ArrayList;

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

        assertAll("Valid entity input", 
        
            () -> {

                ArrayList<Obj> testList = ReadData.readObjs();

                assertNotNull(testList);

                assertFalse(testList.isEmpty());

            }
            
        );

    }

}
