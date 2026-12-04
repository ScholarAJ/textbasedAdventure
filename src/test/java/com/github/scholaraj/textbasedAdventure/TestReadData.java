package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import com.github.scholaraj.textbasedAdventure.core.logic.ReadData;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.util.ArrayList;

public class TestReadData {

    /* Test class for ReadData */
    
    // Method to test reading item data
    @Test 
    void testReadItem() {

        assertAll("Valid item input", 

            () -> {

                ArrayList<Item> testList = ReadData.readItems();

                assertNotNull(testList);

                for (int i = 0; i < testList.size(); i++) {

                    System.out.println(testList.get(i) + "\n");

                }

            }

        );

        assertAll("Invalid item input", 

            () -> {

            

            }

        );

    }

    // Method to test reading entity data
    @Test 
    void testReadObj() {

        assertAll("Valid entity input", 
        
            () -> {

                
                
            }
            
        );

        assertAll("Invalid entity input", 

            () -> {

    

            }

        );

    }

}
