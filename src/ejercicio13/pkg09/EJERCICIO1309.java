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
public class EJERCICIO1309 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] a = new int[3];
        int[] b = new int[3];
        int[] c = new int[3];
        Scanner lector = new Scanner(System.in);
        int i;
        System.out.println("INGRESE VALORES DEL VECTOR a");
        for (i = 0; i < 3; i++) {
            a[i] = lector.nextInt();
        }
        System.out.println("INGRESE VALORES DEL VECTOR b");
        for (i = 0; i < 3; i++) {
            b[i] = lector.nextInt();
        }
        System.out.println("++++++++++++++++++++++++++++");
        for (i = 0; i < 3; i++) {
            System.out.println("|" + a[i] + "|");
        }
        System.out.println("++++++++++++++++++++++++++++");
        for (i = 0; i < 3; i++) {
            System.out.println("|" + b[i] + "|");
        }
        System.out.println("++++++++++++++SUMA++++++++++++++");
        for (i = 0; i < 3; i++) {
            c[i] = a[i] + b[i];
            System.out.println("|" + c[i] + "|");
        }
    }

}
