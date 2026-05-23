/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numeros.negativos.y.positivos;

import java.util.Scanner;
public class NumerosNegativosYPositivos {

    
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        
        int numero = 0;
        int positivos = 0;
        int negativo = 0;
        
        System.out.println("Ingrese un numero ya sea positivo o negativo: ");
        numero = scan.nextInt();
        
        //!= distinto a 0, si ingreso 0 este se detiene
        while (numero != 0){
            if (numero > 0){
                positivos++;//almacenando numeros mayor a 0
                System.out.println("Ingresaste un numero positivo");
            } else{
                System.out.println("Ingresaste un numero negativo");
                negativo++;//almacenando numeros menor a 0
            }
            
            System.out.println("Ingrese otro numero: ");
            numero = scan.nextInt();
        }//fin de while
       
        System.out.println("Numeros Positivos: "+ positivos);
        System.out.println("Numeros Negativos: "+ negativo);
        
    }//fin de main
    
}//fin de class
