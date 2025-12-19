package arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArraysToolsATest {
    //hacer el test
    @Test
    void findElementInArray() {
        assertNull(ArraysToolsA.findElementInArray(null, 0));
        assertFalse(ArraysToolsA.findElementInArray(new double[]{}, 1));
        assertFalse(ArraysToolsA.findElementInArray(new double[]{2.2,2}, 1));
        assertFalse(ArraysToolsA.findElementInArray(new double[]{2}, 1.1));
        assertFalse(ArraysToolsA.findElementInArray(new double[]{2,2}, -1));
        assertTrue(ArraysToolsA.findElementInArray(new double[]{1.3,2}, 1.3));
        assertTrue(ArraysToolsA.findElementInArray(new double[]{1}, 1));
        assertTrue(ArraysToolsA.findElementInArray(new double[]{-1,2}, -1));
        assertTrue(ArraysToolsA.findElementInArray(new double[]{-1.1,2,-1.1}, -1.1));
    }
    //hacer el metodo getArrayMultiplyByFactor en clase ArraysToolsA
    @Test
    void getArrayMultiplyByFactor() {
        assertNull(ArraysToolsA.getArrayMultiplyByFactor(null, 0));
        assertArrayEquals(new int[]{}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{}, 0));
        assertArrayEquals(new int[]{}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{}, 2));
        assertArrayEquals(new int[]{2}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{1}, 2));
        assertArrayEquals(new int[]{-2,-4}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{1,2}, -2));
        assertArrayEquals(new int[]{0,0,0}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{1,2,3}, 0));
    }
    //hacer el test
    @Test
    void getFrecuencyOfItem() {
        assertNull(ArraysToolsA.getFrecuencyOfItem(null, 2));
        assertEquals(0, ArraysToolsA.getFrecuencyOfItem(new int[]{}, 2));
        assertEquals(0, ArraysToolsA.getFrecuencyOfItem(new int[]{1,3,-5,-2}, 2));
        assertEquals(0, ArraysToolsA.getFrecuencyOfItem(new int[]{1,3,-5,2}, -2));
        assertEquals(1, ArraysToolsA.getFrecuencyOfItem(new int[]{1,3,-5,-2}, -2));
        assertEquals(2, ArraysToolsA.getFrecuencyOfItem(new int[]{2, 1,3,-5,2}, 2));
        assertEquals(0, ArraysToolsA.getFrecuencyOfItem(new int[]{-5}, 2));
        assertEquals(1, ArraysToolsA.getFrecuencyOfItem(new int[]{2}, 2));
    }
    //hacer el metodo getArrayStringToUpperCase en clase ArraysToolsA
    @Test
    void getArrayStringToUpperCase() {
        assertNull(ArraysToolsA.getArrayStringToUpperCase(null));
        assertArrayEquals(new String[]{}, ArraysToolsA.getArrayStringToUpperCase(new String[]{}));
        assertArrayEquals(new String[]{""}, ArraysToolsA.getArrayStringToUpperCase(new String[]{""}));
        assertArrayEquals(new String[]{"HOLA"}, ArraysToolsA.getArrayStringToUpperCase(new String[]{"hola"}));
        assertArrayEquals(new String[]{"PEPE"}, ArraysToolsA.getArrayStringToUpperCase(new String[]{"PEPE"}));
        assertArrayEquals(new String[]{"HOLA","PEPE"}, ArraysToolsA.getArrayStringToUpperCase(new String[]{"hola","pepe"}));
    }
}