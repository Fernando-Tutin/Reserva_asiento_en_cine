/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reserva_asiento_en_cine;
import java.util.Scanner;
/**
 *
 * @author jfern
 */
public class Reserva_asiento_en_cine {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        // Crear la matriz de 3 filas y 4 columnas
        int[][] asientos = new int[3][4];
        
        int f, c;
        
        // Pedir datos al usuario
        System.out.println("Ingrese fila (0 a 2): ");
        f = entrada.nextInt();
        
        System.out.println("Ingrese columna (0 a 3): ");
        c = entrada.nextInt();
        
        // Reservar asiento
        asientos[f][c] = 1;
        
        // Mostrar la sala
        System.out.println("Estado de la sala:");
        
        for (int i = 0; i < 3; i++) {
            
            for (int j = 0; j < 4; j++) {
                
                System.out.print(asientos[i][j] + " ");
                
            }
            
            System.out.println();
        }
        
    }
}