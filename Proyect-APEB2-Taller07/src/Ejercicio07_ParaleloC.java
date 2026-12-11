
/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes, de
 * los cuales al finalizar el ciclo, la Dirección de la carrera de Computación
 * a solicitado las siguientes estadísticas en función a los promedios
 * obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices, y para el
 * promedio por estudiante, no ingrese el valor, si se debe autogenerar).
 * Promedio del ciclo, del paralelo C.
 * Listado de estudiantes con su nota por encima del promedio.
 * Listado de estudiantes con su nota por debajo del promedio.
 * Estudiante con la mejor calificación.
 * Estudiante con la calificación mas baja."
 *
 * @author Alejandro, Ariel
 * @version 1.0
 */
public class Ejercicio07_ParaleloC {
    public static void main(String[] args) {
        double[] promedios = new double[24];
        double suma = 0, promedioCiclo;
        int posMayor = 0, posMenor = 0;
        java.util.Locale loc = java.util.Locale.forLanguageTag("es-EC");
        for (int i = 0; i < promedios.length; i++) {
            promedios[i] = Math.round(Math.random() * 1000) / 100.0;
            suma = suma + promedios[i];
            if (promedios[i] > promedios[posMayor]) {
                posMayor = i;
            }
            if (promedios[i] < promedios[posMenor]) {
                posMenor = i;
            }
        }
        promedioCiclo = suma / promedios.length;
        System.out.println("PROMEDIOS GENERADOS:");
        for (int i = 0; i < promedios.length; i++) {
            System.out.printf(loc, "Estudiante %d: %.2f%n",
                    i + 1, promedios[i]);
        }
        System.out.printf(loc, "Promedio del ciclo (paralelo C): %.2f%n",
                promedioCiclo);
        System.out.println("ESTUDIANTES POR ENCIMA DEL PROMEDIO:");
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] > promedioCiclo) {
                System.out.printf(loc, "Estudiante %d: %.2f%n",
                        i + 1, promedios[i]);
            }
        }
        System.out.println("ESTUDIANTES POR DEBAJO DEL PROMEDIO:");
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] < promedioCiclo) {
                System.out.printf(loc, "Estudiante %d: %.2f%n",
                        i + 1, promedios[i]);
            }
        }
        System.out.printf(loc, "Mejor calificacion: Estudiante %d con %.2f%n",
                posMayor + 1, promedios[posMayor]);
        System.out.printf(loc, "Calificacion mas baja: Estudiante %d con %.2f%n",
                posMenor + 1, promedios[posMenor]);
    }
}

/**
 * *
 * EVIDENCIA DEL RUN: Pegue aquí la evidencia de la ejecución del .java
 */
