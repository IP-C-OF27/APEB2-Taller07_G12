import java.util.Scanner;

/**
 * Ejercicio 06: "Analice el siguiente código: Scanner entrada = new
 * Scanner(System.in); String[] estudiantes = {"Kimberly", "Hogan", "Teresa",
 * "Luis", "Mark", "Jennifer", "Alcides"}; String inicial; boolean bandera =
 * true; while(bandera){ System.out.println("Ingrese una letra"); inicial =
 * entrada.nextLine(); } Modifique el ciclo repetitivo para que salga del mismo,
 * cuando el usuario ingrese por teclado una letra que coincida con la primera
 * letra de los "nombres" contenidos en el arreglo estudiantes . Debe usar un
 * ciclo repetitivo para recorrer el arreglo estudiantes , y no quemar de forma
 * constante dichos iniciales, imagine que los estudiantes podrían contener
 * millones de nombres, por lo que fijar iniciales, es ineficiente.e.
 *
 * @author Ariel, Alejandro
 * @version 1.0
 */

public class Ejercicio06_Modificaciones {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Scanner entrada = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark",
            "Jennifer", "Alcides"};
        String inicial;
        boolean bandera = true;
        while (bandera) {
            System.out.print("Ingrese una letra: ");
            inicial = entrada.nextLine();
            for (String estudiante : estudiantes) {
                if (inicial.charAt(0) == estudiante.charAt(0)) {
                    System.out.printf("La inicial coincide con el estudiante: "
                            + "%s\n", estudiante);
                    bandera = false;
                    break;
                }
            }
            if (bandera) {
                System.out.println("La inicial NO coincide con ningun "
                        + "estudiante");
            }
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
 * Ingrese una letra: Eren
La inicial NO coincide con ningun estudiante
Ingrese una letra: Pancho
La inicial NO coincide con ningun estudiante
Ingrese una letra: Erwin
La inicial NO coincide con ningun estudiante
Ingrese una letra: Ariel
La inicial coincide con el estudiante: Alcides
BUILD SUCCESSFUL (total time: 1 minute 13 seconds)
 */