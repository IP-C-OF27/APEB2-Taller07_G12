
import java.util.Arrays;
import java.util.Scanner;

/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un
 * arreglo de cadenas. El arreglo almacena el número de elementos que el usuario
 * lo disponga. Se puede plantear el escenario que se ingresen nombres de marcas
 * de vehículos. Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo
 * solo debe permitir ingresar ese número de elementos. Considerar las
 * siguientes excepciones, no se contabilizan dentro del número de elementos,
 * marcas que empiecen con las letras A, C, T.
 *
 * "
 *
 * @author Alejandro, Ariel
 * @version 1.0
 */
public class Ejercicio03_ArregVehi {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        //sintax:
        //DECLARACION DEL ARREGLO       INICIALIZACION DEL ARREGLO
        // tipoArreglo nombArr [] = new tipoArreglo[cantidadValores];
        int cont = 1, lim;
        System.out.println("Deme limite: ");
        lim = tcl.nextInt();
        String marcas[] = new String[lim + 1];
        String marca;
        while (cont < lim) {
            while (true) {
                System.out.println("Deme la marca: ");
                marca = tcl.next();
                if (marca.charAt(0) != 'A' && marca.charAt(0) != 'C'
                        && marca.charAt(0) != 'T') {
                    break;
                }
            }
            marcas[cont] = marca;
            cont++;
        }
        System.out.println("MARCAS INGRESADAS: " + Arrays.toString(marcas));
        for (int i = 1; i <= lim; i++) {
            System.out.println(i + ". " + marcas[i]);
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Deme limite: 
4
Deme la marca: 
Ford
Deme la marca: 
Axon
Deme la marca: 
Susuki
Deme la marca: 
Porsche
MARCAS INGRESADAS: [null, Ford, Susuki, Porsche, null]
1. Ford
2. Susuki
3. Porsche
4. null
BUILD SUCCESSFUL (total time: 17 seconds)
 */