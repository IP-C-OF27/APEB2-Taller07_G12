import java.util.Arrays;
/**
 * Ejercicio 04: "Dado el arreglo; determinar cuantos elementos están arriba de
 * la media aritmética y cuantos están por debajo de la media aritmética. int[]
 * arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};"
 * @author Ariel, Alejandro
 * @version 1.0
 */

public class Ejercicio04_Media_Artitmetica {
    public static void main(String[] args) {
        int media = 0, total, mediaArr = 0, mediaAba = 0;
        int[] arreglos = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        for (int arreglo : arreglos) {
            media += arreglo;
        }
        total = media / arreglos.length;
        for (int i = 0; i < arreglos.length; i++) {
            if (arreglos[i] > total) {
                mediaArr++;
            } else {
                mediaAba++;
            }
        }
        System.out.println("Serie: " + Arrays.toString(arreglos));
        System.out.println("Por arriba de la media " + total + " hay " + mediaArr);
        System.out.println("Por debajo de la media " + total + " hay " + mediaAba);
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: 
 * Serie: [1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21]
 * Por arriba de la media 9 hay 8
 * Por debajo de la media 9 hay 5
 * BUILD SUCCESSFUL (total time: 1 second)
 */