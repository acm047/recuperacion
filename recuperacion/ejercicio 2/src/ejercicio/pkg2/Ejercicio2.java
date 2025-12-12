/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg2;

import java.util.Scanner;

public class Ejercicio2 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese un texto:");
        String texto = sc.nextLine();
        String invertido = "";
        for(int i = texto.length() - 1; i >= 0; i--) {
        invertido += texto.charAt(i);
        }
        if(texto.equalsIgnoreCase(invertido)) {
            System.out.println("es palindromo");
        } else {
            System.out.println("no es palindromo");
        }
    }
}       
