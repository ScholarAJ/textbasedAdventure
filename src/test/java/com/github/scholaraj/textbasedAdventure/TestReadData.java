package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.github.scholaraj.textbasedAdventure.core.logic.ReadData;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

public class TestReadData {
    
    // Method to test reading item data
    @Test 
    void testReadItem() {

        assertAll("Valid item input", 

            () -> {

                Item testItem = ReadData.readItem("Dagger");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Dagger"));

                assertTrue(testItem.getDesc().equals("A jeweled dagger you found on your person. Freshly sharpened."));

            },

            () -> {

                Item testItem = ReadData.readItem("Lckd_Diary");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Lckd_Diary"));

                assertTrue(testItem.getDesc().equals("A leather-bound diary with a keyed padlock attached to its strap."));

            },

            () -> {

                Item testItem = ReadData.readItem("Spellbook");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Spellbook"));

                assertTrue(testItem.getDesc().equals("A mysterious book you found in the forest, revealed to contain a wizard's spells and incantations."));

            },

            () -> {

                Item testItem = ReadData.readItem("Key_1");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Key_1"));

                assertTrue(testItem.getDesc().equals("A key you found underneath a fake stone in the forest."));

            },

            () -> {

                Item testItem = ReadData.readItem("Key_2");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Key_2"));

                assertTrue(testItem.getDesc().equals("A second key you found inside the rainbow fish's mouth."));

            },

            () -> {

                Item testItem = ReadData.readItem("Trident");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Trident"));

                assertTrue(testItem.getDesc().equals("A cyan trident with an elaborate design. It flows like the waves of the ocean."));

            },

            () -> {

                Item testItem = ReadData.readItem("Diamond_Tear");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Diamond_Tear"));

                assertTrue(testItem.getDesc().equals("A strange jewel fashioned in the shape of a tear."));

            },

            () -> {

                Item testItem = ReadData.readItem("Octa_Key");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Octa_Key"));

                assertTrue(testItem.getDesc().equals("An octagonal key you found inside a blank canvas."));

            },

            () -> {

                Item testItem = ReadData.readItem("Grn_Vial");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Grn_Vial"));

                assertTrue(testItem.getDesc().equals("A green potion that sizzles when you shake it."));

            },

            () -> {

                Item testItem = ReadData.readItem("Torch");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Torch"));

                assertTrue(testItem.getDesc().equals("A torch that's currently burning. You might need this to see in dark places."));

            },

            () -> {

                Item testItem = ReadData.readItem("Flame_Ruby");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Flame_Ruby"));

                assertTrue(testItem.getDesc().equals("A flame-shaped ruby that's warm to the touch."));

            }

        );

        assertAll("Invalid item input", 

            () -> {

                Item testItem = ReadData.readItem("Dummy");

                assertNull(testItem);

            }

        );

    }

    // Method to test reading entity data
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
