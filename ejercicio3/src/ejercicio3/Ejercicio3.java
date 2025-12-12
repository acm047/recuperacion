/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

import java.util.Scanner;

class Ejercicio3 { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese un numero:");
        int n = sc.nextInt();
        int cantidad = String.valueOf(n).length();
        System.out.println("digitos: " + cantidad);
    }
}

