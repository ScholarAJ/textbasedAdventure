package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.scholaraj.textbasedAdventure.App;

public class TestApp {

    @Test
    void testFormatParam() {

        assertAll("Possible Parameter Strings",

            () -> {

                assertAll("Movement Parameters", 
                    () -> {

                        String param = "n";
                        String expected = "N";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "s";
                        String expected = "S";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    }, 
                    () -> {

                        String param = "e";
                        String expected = "E";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    }, 
                    () -> {

                        String param = "w";
                        String expected = "W";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    }, 
                    () -> {

                        String param = "NORTH";
                        String expected = "north";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "SOUTH";
                        String expected = "south";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "EAST";
                        String expected = "east";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "WEST";
                        String expected = "west";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "North";
                        String expected = "North";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "South";
                        String expected = "South";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "East";
                        String expected = "East";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "West";
                        String expected = "West";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    }
                );

            }, 
            () -> {

                assertAll("Item and Obj Parameters", 
                    () -> {

                        String param = "biscuit gravy";
                        String expected = "Biscuit_Gravy";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "BISCUIT GRAVY";
                        String expected = "Biscuit_Gravy";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "biscuit 2";
                        String expected = "Biscuit_2";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "BISCUIT 2";
                        String expected = "Biscuit_2";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    }, 
                    () -> {

                        String param = "biscuit";
                        String expected = "Biscuit";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    },
                    () -> {

                        String param = "BISCUIT";
                        String expected = "Biscuit";
                        String result = App.formatParam(param);

                        assertEquals(expected, result);

                    }
                );

            }
        );

    }

    @Test
    void testMain() {

    }

}
