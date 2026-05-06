/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package operaciones.aritmeticas.y.logicas;

import java.util.Scanner;

/**
 *
 * @author josue
 */
public class OperacionesAritmeticasYLogicas {


    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        
        /*Datos del usuario*/ 
        /*solicitar el nombre del usuario*/
        System.out.print("Ingrese su nombre: ");
        String nombre = scan.nextLine();
        
        /*solicitar marca de electrodomestico*/
        System.out.print("Ingrese la marca del electrodomestico: ");
        String marca = scan.nextLine();
        
        /*Pedir consumo de watts del aparato*/
        System.out.print("Ingrese el consumo en Watts: ");
        double watts = scan.nextDouble();
        
        /*cantidad de horas que se usa al dia*/
        System.out.print("Ingrese horas de uso al dia: ");
        double horas = scan.nextDouble();
        
        /*Procesamiento*/
        /*Calcular el consumo diario en KiloWatts-hora (kWh = (Watts *  horas) / 1000).*/
        double consumoDiario = (watts * horas) / 1000;
        
        /*Calcular el consumo mensual (considerando 30 días)*/
        double consumoMensual = consumoDiario * 30;
        
        /*Calcular el costo mensual (multiplicando el consumo mensual por un precio fijo de $0.15 por kWh).*/
        double costo = consumoMensual * 0.15;
        
        /*Impresion*/
        /*Mostrar un resumen usando printf para que el costo aparezca con dos decimales.*/
        System.out.println("\n Resultados");
        System.out.println("Usuario: " + nombre);
        System.out.println("Electrodomestico: " + marca);
        System.out.println("Consumo diario kWh: " + consumoDiario);
        System.out.println("Consumo mensual kWh: " + consumoMensual);
        System.out.printf("Costo mensual: $%.2f \n", costo);
    }
   }
