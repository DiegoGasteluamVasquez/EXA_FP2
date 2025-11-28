/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package examen_2_25550361;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class EXAMEN_2_25550361 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un numero entero: ");
        int valor;
        int numero = scanner.nextInt();
        boolean esPrimo = true;

        if (numero <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo) {
            System.out.println(numero + " es un numero primo.");
             for(int i = 1; i <= valor; i++){
        for(int j = 1; j <= i; j++){
         System.out.print("*");
        }
        System.out.println();
    }
        } else {
            System.out.println(numero + " NO es un numero primo.");
        }

    }
}
