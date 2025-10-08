package com.mycompany.ejerciciocine;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


public class EjercicioCine {

    public static void main(String[] args) {
        String asiento;
        String persona;
        String respuesta = "Seguir";
         
    Map<String, String> reservas = new HashMap<>();
        
    
    while(!respuesta.equalsIgnoreCase("C")){
        
        // Mostrar asientos disponibles
        System.out.println("\nAsientos disponibles:");
        for (char fila = 'A'; fila <= 'J'; fila++) { // Filas A a J
            for (int columna = 1; columna <= 10; columna++) { // Columnas 1 a 10
                String asientoActual = fila + String.valueOf(columna);
                if (!reservas.containsKey(asientoActual)) {
                    System.out.print(asientoActual + " "); // Mostrar solo los disponibles
                } else {
                    System.out.print("XX "); // Opcional: marcar los reservados
                }
            }
            System.out.println(); // Salto de línea al terminar la fila
        }
        System.out.println();

    
        System.out.println("¿Que desea hacer? A: Reservar Asiento   B: Eliminar Reserva   C: Finalizar proceso");
            Scanner lectorRespuesta = new Scanner(System.in);
            respuesta = lectorRespuesta.next(); 
        
       //Respuesta mal elegida
        if (!respuesta.equals("A") && !respuesta.equals("B") && !respuesta.equals("C")) {
            System.out.println("Error: Elija una de las 3 opciones");
        }
            
       // Reserva de asientos     
       if(respuesta.equalsIgnoreCase("A")){
        System.out.println("Ingrese su nombre y su telefono");
        Scanner lectorPersona = new Scanner(System.in);
        persona = lectorPersona.nextLine();
        
        System.out.println("Ingrese la fila y asiento que quiere (Ejemplo A1)");
        Scanner lectorAsiento = new Scanner (System.in);
        asiento = lectorAsiento.next();              
        
        if(reservas.containsKey(asiento)){
            System.out.println("Ese asiento ya esta reservado por " + reservas.get(asiento));
        }else{
            reservas.put(asiento,persona);
        }
        }           
      
       // Aliminar reserva
       if (respuesta.equalsIgnoreCase("B")){
           System.out.println("Indique el asiento a remover. Ejemplo: A1");
           Scanner lectorAsiento = new Scanner (System.in);
            asiento = lectorAsiento.next();
            reservas.remove(asiento);
    }   
    }    
    }      
}
