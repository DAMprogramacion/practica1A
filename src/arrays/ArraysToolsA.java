package arrays;

/**
 * Clase con distintos métodos estáticos para operar sobre distinto tipos de arrays
 * @author manuel
 * @version 1.0
 */
public class ArraysToolsA {
    //crear constructor privado


    private ArraysToolsA() {
    }

    /**
     * <p>Metodo que nos dice si contiene un array de valores reales un especificado elemento</p>
     * <ol>
     *     <li>Devuelve un null si el array es null</li>
     *     <li>Devuelve false si el array está vacío</li>
     *     <li>Devuelve false si el array no contiene el elemento</li>
     *     <li>Devuelve true si el array  contiene el elemento</li>
     * </ol>
     * @param array de valores reales
     * @param element que es el elemento a bucas
     * @return null, true si contiene el elemeno, false si no lo contiene o el array está vacío
     */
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

    /**
     * xxxxxxxxxxxxxxxxxxxxx
     * @param array
     * @param factor
     * @return
     */
    public static int[] getArrayMultiplyByFactor(int[] array, int factor) {
        if (array == null || array.length == 0) return array;
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * factor;
        }
        return array; //cambiar el valor de retorno
    }

    /**
     * xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
     * @param array
     * @param element
     * @return
     */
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

    /**
     * <p>Metodo que convierte un array de cadenas en el mismo pero con los carecteres en mayúscula</p>
     * <ol>
     *     <li>Si el array es null, devuelve null</li>
     *     <li>Si el array está vacío, devuelve el array vacío</li>
     *     <li>Si el array contiene cadenas, devuelve el array con las cadenas en mayúscula</li>
     *     <li>Si el array contiene cadenas en mayúscula, devuelve todas las adenas en mayúscula</li>
     *     <li>Ejemplo ["hola"] devuelve ["HOLA"]</li>
     *     <li>Ejemplo ["hola", "adios"] devuelve ["ADIOS"]</li>
     * </ol>
     * @param array de cadenas
     * @return null, array vacío o bien un array de String con los caracteres en mayúscula
     */
    public static String[] getArrayStringToUpperCase (String[] array){
        if (array == null) return array;
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i].toUpperCase();
        }
        return array;
    }
}
