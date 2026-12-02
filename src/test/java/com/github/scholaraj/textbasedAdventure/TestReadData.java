package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.scholaraj.textbasedAdventure.core.logic.ReadData;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

public class TestReadData {
    
    @Test 
    void testReadItem() {

        assertAll("Valid item input", 

            () -> {

                Item testItem = ReadData.readItem("Dagger");

                assertNotNull(testItem);

            }

        );

        assertAll("Invalid item input", 

            () -> {

                Item testItem = ReadData.readItem("Dummy");

                assertNull(testItem);

            }

        );

    }

    @Test 
    void testReadObj() {

        Obj expectedObj;
        Obj actualObj;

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
