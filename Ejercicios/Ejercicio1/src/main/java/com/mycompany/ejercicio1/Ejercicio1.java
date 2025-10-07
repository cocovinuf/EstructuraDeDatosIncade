/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        
        System.out.println("¿Cuantas notas va a cargar?");
        Scanner lecturaCantidad = new Scanner(System.in);
        int cantNotas = lecturaCantidad.nextInt();
        int[] vectorNotas = new int[cantNotas];
        float sum = 0;
        float prom = 0;
        int contFor = 0;
        int masAlta = 0;
        
        
        for (int i = 0; i < cantNotas; i++) {
            System.out.println("Cargue las notas");
            Scanner Notas = new Scanner(System.in);
            int nota = Notas.nextInt();
            vectorNotas[i] = nota;
            
            sum = sum + nota;
            contFor++;
            prom = sum/contFor;
            
            if(nota > masAlta) {
                masAlta = nota;
                
            }
            
            
            System.out.println("El indice " + i + " tiene el valor: " + vectorNotas[i]);            
            
    }
        
        System.out.println("El promedio es: " + prom);
        System.out.println("La nota mas alta es " + masAlta);
        
        
    }
}
