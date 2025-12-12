/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package juegorecuperacion;

import java.util.Random;
import java.util.Scanner;


public class Juegorecuperacion {
 public static void main(String[] args) {
     Random rnd = new Random();
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                matriz[i][j] = rnd.nextInt(10);
        int numero = rnd.nextInt(10);
        System.out.println("adivina el número :) (0-9)");
        System.out.print("fila (0-9): ");
        int fila = sc.nextInt();
        System.out.print("columna (0-9): ");
        int columna = sc.nextInt();
        if (matriz[fila][columna] == numero)
            System.out.println("acertado");
        else
            System.out.println("es incorrecto, el numero era: " + numero);
        System.out.println("matriz generada:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
                System.out.print(matriz[i][j] + " ");
            System.out.println();
        }
    }
}
