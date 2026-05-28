package util;

import model.Actividad;
import model.Usuario;

/**
 * Implementa los algoritmos de ordenamiento y búsqueda de Rodando.
 *
 * Ordenamiento:
 * - Bubble Sort → por nombre y por tipo de ciclismo
 * - Selection Sort → por edad
 * - Bubble Sort → actividades por tiempo (leaderboard)
 *
 * Búsqueda:
 * - Lineal → por ciudad o tipo (no requiere orden)
 * - Binaria → por nombre exacto (requiere arreglo ordenado)
 */
public class Algoritmos {

    // =====================================================================
    // ORDENAMIENTO DE USUARIOS
    // =====================================================================

    /**
     * Ordena usuarios por nombre alfabéticamente.
     * Algoritmo: Bubble Sort — O(n²)
     */
    public static void bubbleSortPorNombre(Usuario[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getNombre().compareToIgnoreCase(arr[j + 1].getNombre()) > 0) {
                    Usuario temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Ordena usuarios por edad de menor a mayor.
     * Algoritmo: Selection Sort — O(n²)
     */
    public static void selectionSortPorEdad(Usuario[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getEdad() < arr[minIdx].getEdad()) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Usuario temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
        }
    }

    /**
     * Ordena usuarios por tipo de ciclismo alfabéticamente.
     * Algoritmo: Bubble Sort — O(n²)
     */
    public static void bubbleSortPorTipo(Usuario[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                String tipoA = arr[j].getTipos().isEmpty() ? "z" : arr[j].getTipos().get(0);
                String tipoB = arr[j + 1].getTipos().isEmpty() ? "z" : arr[j + 1].getTipos().get(0);
                if (tipoA.compareToIgnoreCase(tipoB) > 0) {
                    Usuario temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // =====================================================================
    // ORDENAMIENTO DE ACTIVIDADES (leaderboard)
    // =====================================================================

    /**
     * Ordena actividades de menor a mayor tiempo.
     * El más rápido queda en la posición 0.
     * Algoritmo: Bubble Sort — O(n²)
     */
    public static void bubbleSortActividades(Actividad[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getTiempoMinutos() > arr[j + 1].getTiempoMinutos()) {
                    Actividad temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // =====================================================================
    // BÚSQUEDA DE USUARIOS
    // =====================================================================

    /**
     * Búsqueda lineal por nombre exacto.
     * No requiere que el arreglo esté ordenado — O(n)
     *
     * @return índice del usuario, o -1 si no existe
     */
    public static int busquedaLinealPorNombre(Usuario[] arr, String nombre) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getNombre().equalsIgnoreCase(nombre))
                return i;
        }
        return -1;
    }

    /**
     * Búsqueda binaria por nombre exacto.
     * PRECONDICIÓN: arr debe estar ordenado por nombre — O(log n)
     *
     * @return índice del usuario, o -1 si no existe
     */
    public static int busquedaBinariaPorNombre(Usuario[] arr, String nombre) {
        int izq = 0;
        int der = arr.length - 1;
        while (izq <= der) {
            int mid = (izq + der) / 2;
            int cmp = arr[mid].getNombre().compareToIgnoreCase(nombre);
            if (cmp == 0)
                return mid;
            else if (cmp < 0)
                izq = mid + 1;
            else
                der = mid - 1;
        }
        return -1;
    }
}