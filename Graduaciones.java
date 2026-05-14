/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package graduaciones;

import java.util.Scanner;
/**
 *
 * Desarrollar un algoritmo que tenga la capacidad de sacar el promedio final de 3 asignaturas diferentes
 * para cada asignatura debera de ingresar una nota acumulativa y una nota de examen 
 * 
 * 
 * ejemplo 1: Programacion => NotaAcum = 40, NotaExamen = 30
 * ejemplo 2: Base de Datos => NotaAcum = 30, NotaExamen= 35
 * ejemplo 3: Ofimatica => NotaAcum = 50, NotaExamen = 50
 * 
 * para cada nota final de la clase, determinar si esta aprobado o no 
 * se aprueba con 65 la clase 
 * 
 * una vez con las notas finales, sacar el promedio general del periodo 
 * si el promedio final es arriba de 95 => Mensaje "Suma CumLaude"
 * si el promedio final es arriba de 90 => Mensaje "MagnaCumLaude"
 * si el promedio final es arriba de 85 => Mensaje "CumLaude"
 * 
 */
public class Graduaciones {

 
    public static void main(String[] args) {
        //Scanner scan = new Scanner (System.in);
        //Declarando variables para sintaxis de ejercicio 
        Scanner input = new Scanner (System.in);
        char seleccionClase = '@';
        int NotaAcum = 0;
        int NotaExam = 0;
        int NotaFinal = 0;
        int nota1 = 0;
        int nota2 = 0;
        int nota3 = 0;
        double promedioGeneral = 0;
        
        //Bienvenida y opciones de clase
        System.out.println("Bienvenidos al programa de notas");
        System.out.println("Dime de que clase quieres ingresar las notas");
        System.out.println("1. PROGRAMACION");
        System.out.println("2. BASE DE DATOS");
        System.out.println("3. OFIMATICA");
        seleccionClase = input.nextLine(). charAt(0);
        
        //seleccion de las notas de las clases disponibles
        switch (seleccionClase) {
            case '1':
                System.out.println("Estamos en la clase de ProgramacionI");
                System.out.println("Ingresa de cuanto fue tu acumulado");
                NotaAcum = input.nextInt();
                System.out.println("Ingresa cuanto fue la nota de tu examen");
                NotaExam = input.nextInt();
                NotaFinal = NotaAcum + NotaExam;
                nota1 = NotaFinal;
                
                System.out.println("Tu nota en esta clase ha sido:" +NotaFinal);
                if (NotaFinal >= 65){
                    System.out.println("Felicidades! Tu clase esta aprobada");
                    System.out.println("========================================");
                }
                else {
                    System.out.println("Has reprobado la clase");
                    System.out.println("Suerte a la proxima");
                    System.out.println("========================================");
                }
                
                
                case '2':
                System.out.println("Estamos en la clase de Base de Datos");
                System.out.println("Ingresa de cuanto fue tu acumulado");
                NotaAcum = input.nextInt();
                System.out.println("Ingresa cuanto fue la nota de tu examen");
                NotaExam = input.nextInt();
                NotaFinal = NotaAcum + NotaExam;
                nota2 = NotaFinal;
                System.out.println("Tu nota en esta clase ha sido:" +NotaFinal);
                if (NotaFinal >= 65){
                    System.out.println("Felicidades! Tu clase esta aprobada");
                    System.out.println("========================================");
                }
                else {
                    System.out.println("Has reprobado la clase");
                    System.out.println("Suerte a la proxima");
                    System.out.println("========================================");
                }
                
                
                case '3':
                System.out.println("Estamos en la clase de Ofimatica Avanzada");
                System.out.println("Ingresa de cuanto fue tu acumulado");
                NotaAcum = input.nextInt();
                System.out.println("Ingresa cuanto fue la nota de tu examen");
                NotaExam = input.nextInt();
                NotaFinal = NotaAcum + NotaExam;
                nota3 = NotaFinal;
                System.out.println("Tu nota en esta clase ha sido:" +NotaFinal);
                if (NotaFinal >= 65){
                    System.out.println("Felicidades! Tu clase esta aprobada");
                    System.out.println("========================================");
                }
                else {
                    System.out.println("Has reprobado la clase");
                    System.out.println("Suerte a la proxima");
                    System.out.println("========================================");
                }
                
        }//fin de switch
        
        //calculando el promedio de las notas obtenidas de cada clase
                    promedioGeneral = (nota1 + nota2 + nota3)/3.0;
                    System.out.printf("Tu promedio de las clases es: %.2f \n", promedioGeneral);
                    if (promedioGeneral > 95) {
                        System.out.println("Suma Cumlaude");
                    } 
                    else if (promedioGeneral > 90) {
                        System.out.println("MagnaCumlaude");
                    } 
                    else if (promedioGeneral > 85) {
                        System.out.println("Cumlaude");
                    }
                    
        
        
    }//fin de main
    
}//fin de class
