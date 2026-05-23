/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numerosparimpar;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * Generar 25 números aleatorios (Se puede usar la clase Random) que estén entre
el rango de 1 a 10. Se suman todos los números pares en una categoría, los
impares en otra categoría. Se debe mostrar el total de cada categoría y cuantos
números fueron pares e impares.
 * 
 */
public class NumerosParImpar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random rd = new Random();
        int num; 
        //Suma numeros 
        int Par = 0; 
        int Impar = 0;
        //Cantidad de numeros pares/impar
        int NumeroPar = 0;
        int NumeroImpar = 0;
       
        for (int i = 1; i<=25; i++){
            num = rd.nextInt(1, 10);
            System.out.println("Numero Aleatorio: " + num);
            
            if (num % 2 == 0){
                System.out.println("Este es un numero par");
                System.out.println("----------------------");
                Par = Par + num;
                NumeroPar = NumeroPar + 1;
            }else{
                System.out.println("Este es un numero impar");
                System.out.println("--------------------------");
                Impar = Impar + num;
                NumeroImpar = NumeroImpar + 1;
            }//fin de else
        }//fin de for
        
        System.out.println(" Suma de pares: "+ Par);
        System.out.println(" Cantidad de numeros Pares: " + NumeroPar);
        System.out.println(" Suma de Impares: "+ Impar);
        System.out.println(" Cantidad de numeros Impares: "+ NumeroImpar);
        
    }//Fin de main
    
}//Fin de class
