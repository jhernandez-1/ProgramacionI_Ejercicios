/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiro.parabolico;

import java.util.Scanner;
public class TiroParabolico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        

        Scanner scan = new Scanner(System.in);

        // datos de usuario
        System.out.print("Ingrese la velocidad: ");
        double velocidad = scan.nextDouble();

        System.out.print("Ingrese angulo de lanzamiento: ");
        double angulo = scan.nextDouble();

        // Grados otorgados
        double grados = 9.81;

        // Convertir grados a radianes (forma simple)
        //El método Math.toRadians(double angdeg) toma un ángulo en grados (tipo double) y devuelve su valor aproximado en radianes.
        double rad = angulo * Math.PI / 180;

        // Formula otorgada
        double d = (velocidad * velocidad * Math.sin(2 * rad)) / grados;

        // Imprimir
        System.out.println("Distancia: " + d + " metros recorridos por el paquete");

 
       
    }//fin de class
    
}//fin de main 
