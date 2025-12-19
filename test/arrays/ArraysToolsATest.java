package arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArraysToolsATest {
    //hacer el test
    @Test
    void findElementInArray() {
    }
    //hacer el metodo getArrayMultiplyByFactor en clase ArraysToolsA
    @Test
    void getArrayMultiplyByFactor() {
        assertNull(ArraysToolsA.getArrayMultiplyByFactor(null, 0));
        assertArrayEquals(new int[]{}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{}, 0));
        assertArrayEquals(new int[]{2}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{1}, 2));
        assertArrayEquals(new int[]{-2,-4}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{1,2}, -2));
        assertArrayEquals(new int[]{0,0,0}, ArraysToolsA.getArrayMultiplyByFactor(new int[]{1,2,3}, 0));
    }
    //hacer el test
    @Test
    void getFrecuencyOfItem() {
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