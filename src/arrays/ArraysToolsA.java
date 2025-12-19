package arrays;
//hacer documentación de la clase
public class ArraysToolsA {
    //crear constructor privado

    //hacer documentación y test
    public static Boolean findElementInArray(double[] array, double element) {
        if (array == null)
            return null;
        if (array.length == 0)
            return false;
        for (double number : array)
            if (number == element)
                return true;
        return false;
    }

    //implementar metodo que recibe un array de enteros y devuelve todos los elementos
    // multiplicados por el factor
    //hacer documentación
    public static int[] getArrayMultiplyByFactor(int[] array, int factor) {
        return null; //cambiar el valor de retorno
    }
    //hacer documentación y test
    public static Integer getFrecuencyOfItem (int[] array, int element) {
        if (array == null)
            return null;
        if (array.length == 0)
            return 0;
        int frecuency = 0;
        for (int number : array)
            if (number == element)
                frecuency++;
        return frecuency;
    }

    //metodo que recibe un array de cadenas y las devuelve en mayúscula
    //las cadenas se convierten en mayúscula con la función toUpperCase()
    //ejemplo "hola".toUpperCase() ---> "HOLA"1
    //hacer documentación
    public static String[] getArrayStringToUpperCase (String[] array){
        return null; //cambiar
    }
}
