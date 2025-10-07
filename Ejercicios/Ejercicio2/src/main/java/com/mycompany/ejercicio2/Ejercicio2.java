/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;
import java.util.Scanner;

/**
 *
 * @author Jorge Vinuf
 */
public class Ejercicio2 {

    public static void main(String[] args) {
        
        System.out.println("Ingrese la cantidad de notas que va a cargar");
        Scanner lecturaCant = new Scanner(System.in);
        int cantidadNotas = lecturaCant.nextInt();
        int[] vectorNotas = new int [cantidadNotas];
        int nota = 0;
        int aprobados = 0;
        int desaprobados = 0;
       
         for (int i = 0; i < cantidadNotas; i++) {
             System.out.println("Ingrese la nota " + i);
             Scanner lecturaNota = new Scanner(System.in);
             nota = lecturaNota.nextInt();
             vectorNotas[i] = nota;             
            }
         
         
         for (int i = 0 ; i<cantidadNotas; i++){
         
             if (vectorNotas[i] >= 6) {
                 aprobados++;
             }
             
             else{
             desaprobados++;
                   }
         }
         
         System.out.println("La cantidad de aprobados es " + aprobados + " y la cantidad de desaprobados es " + desaprobados);
         
    }
}
