package org.flexswing.algorithms;

/**
 * Clase de utilidad para realizar operaciones de inversión de arrays. Proporciona métodos para
 * invertir arrays de diferentes tipos.
 */
public class OrderingArray {

    /**
     * Invierte el orden de los elementos en un array genérico.
     *
     * @param <T>   el tipo de los elementos del array
     * @param array el array que se va a invertir
     * @return un nuevo array con los elementos en orden inverso
     */
    public static <T> T[] invert(T[] array) {
        int n = array.length;
        T[] result = array.clone();
        for (int i = 0; i < n / 2; i++) {
            T temp = result[i];
            result[i] = result[n - i - 1];
            result[n - i - 1] = temp;
        }
        return result;
    }

    /**
     * Invierte el orden de los elementos en un array de doubles.
     *
     * @param array el array que se va a invertir
     * @return un nuevo array con los elementos en orden inverso
     */
    public static double[] invert(double[] array) {
        int n = array.length;
        double[] result = array.clone();
        for (int i = 0; i < n / 2; i++) {
            double temp = result[i];
            result[i] = result[n - i - 1];
            result[n - i - 1] = temp;
        }
        return result;
    }

    /**
     * Invierte el orden de los elementos en un array de enteros.
     *
     * @param array el array que se va a invertir
     * @return un nuevo array con los elementos en orden inverso
     */
    public int[] invert(int[] array) {
        int n = array.length;
        int[] result = array.clone();
        for (int i = 0; i < n / 2; i++) {
            int temp = result[i];
            result[i] = result[n - i - 1];
            result[n - i - 1] = temp;
        }
        return result;
    }

}
