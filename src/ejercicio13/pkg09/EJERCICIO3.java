/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio13.pkg09;

import java.util.Scanner;

/**
 *
 * @author castillo
 */
public class EJERCICIO3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a[] = new int[3];
        int b[] = new int[3];
        int c[] = new int[3];
        int i, acum = 0;
        Scanner lector = new Scanner(System.in);
        System.out.println("INGRESE LOS VALORES DEL VECTAR a");
        for (i = 0; i < 3; i++) {
            a[i] = lector.nextInt();
        }
        System.out.println("INGRESE LOS VALORES DEL VECTAR b");
        for (i = 0; i < 3; i++) {
            b[i] = lector.nextInt();
        }
        System.out.println("+++++++++++++++++++++++++++++++");
        for (i = 0; i < 3; i++) {
            c[i] = a[i] * b[i];
            acum = acum + c[i];
            System.out.println("|" + c[i] + "|");
        }
        System.out.println("LA RESPUESTA DE LA MULTIPLICACION ES= " + acum);
    }

}
