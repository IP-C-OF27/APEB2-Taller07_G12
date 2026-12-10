
import java.util.Scanner;

/**
 * Ejercicio 01: "Con el objetivo practicar el uso del ciclo repetitivo for, 
 * se propone que dado un límite, se presenten las siguientes figuras. 
 * Por ejemplo si el límite es 4:
Figura 1:
*
**
***
****
Figura 2:
     *
    ***
   *****
  *******
Figura 3:
     *
    ***
   *****
  *******
   *****
    ***
     *"
 * @author Alejandro, Ariel
 * @version 1.0
 */

public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        System.out.print("Deme Limite: ");
        lim = tcl.nextInt();
        System.out.println("Figura 1: ");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        System.out.println("Figura 2: ");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        System.out.println("Figura 3: ");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        for (int i = lim - 1; i >= 1; i--) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Deme Limite: 4
Figura 1: 
*
**
***
****
Figura 2: 
   *
  ***
 *****
*******
Figura 3: 
   *
  ***
 *****
*******
 *****
  ***
   *
BUILD SUCCESSFUL (total time: 6 seconds)
 */
