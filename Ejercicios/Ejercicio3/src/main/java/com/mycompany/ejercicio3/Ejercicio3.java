/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio3;
import java.util.Scanner;


public class Ejercicio3 {

    public static void main(String[] args) {        
        int n = 0; 
        
        
        System.out.println("Ingrese la cantidad de productos");
        Scanner lectorN =  new Scanner(System.in);
        n = lectorN.nextInt();
        int[] cantidades = new int[n];
        int[] costos = new int[n];
        
        
         for (int i = 0; i < n; i++) {
             System.out.println("Ingrese el costo del producto " + i);
             Scanner costo = new Scanner (System.in);
             costos[i] = costo.nextInt();
             
             System.out.println("Ingrese la cantidad del producto " + i);
             Scanner cantidad = new Scanner (System.in);
             cantidades[i] = cantidad.nextInt();
             
             
            }
        
        for (int i= 0; i<n ; i++){
            System.out.println("El producto " + i + " tiene un costo de " + costos[i] + " y hay " + cantidades[i] + " en existencia");
        }
    }
}
