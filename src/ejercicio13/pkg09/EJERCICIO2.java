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
public class EJERCICIO2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a[] = new int[4];
        int b[] = new int[4];
        int c[] = new int[4];
        int d[] = new int[4];
        int e[] = new int[4];
        int i;
        Scanner lector = new Scanner(System.in);
        System.out.println("INGRESE VALORES DEL VECTOR a");
        for (i = 0; i < 4; i++) {
            a[i] = lector.nextInt();
        }
        System.out.println("INGRESE VALORES DEL VECTOR b");
        for (i = 0; i < 4; i++) {
            b[i] = lector.nextInt();
        }
        System.out.println("+++++++++++++++++++++++++++++++");

        for (i = 0; i < 4; i++) {
            c[i] = 2 * a[i];
            System.out.println("|" + c[i] + "|");
        }
        System.out.println("+++++++++++++++++++++++++++++++");

        for (i = 0; i < 4; i++) {
            d[i] = 3 * b[i];
            System.out.println("|" + d[i] + "|");
        }
        System.out.println("+++++++++++++++++++++++++++++++");

        for (i = 0; i < 4; i++) {
            e[i] = c[i] - d[i];
            System.out.println("|" + e[i] + "|");
        }
    }

}
