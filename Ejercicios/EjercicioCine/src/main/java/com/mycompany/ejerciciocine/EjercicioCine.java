/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciocine;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


public class EjercicioCine {

    public static void main(String[] args) {
        String asiento;
        String persona;
        String respuesta = "S";
         
    Map<String, String> reservas = new HashMap<>();
        
        while (respuesta.equalsIgnoreCase("S")){
        
        System.out.println("Ingrese su nombre y su telefono");
        Scanner lectorPersona = new Scanner(System.in);
        persona = lectorPersona.nextLine();
        
        System.out.println("Ingrese la fila y columna que quiere (Ejemplo A1)");
        Scanner lectorAsiento = new Scanner (System.in);
        asiento = lectorAsiento.next();              
        
        if(reservas.containsKey(asiento)){
            System.out.println("Ese asiento ya esta reservado por " + reservas.get(asiento));
        }else{
            reservas.put(asiento,persona);
        }
        
        System.out.println("¿Desea seguir cargando clientes? S: Si    N: No");
        Scanner lectorRespuesta = new Scanner(System.in);
        respuesta = lectorRespuesta.next(); 
        }
        
        //System.out.println("El asiento A1 esta reservado por " + reservas.get("A1"));
        
        
        
        
       
        
    }
}
