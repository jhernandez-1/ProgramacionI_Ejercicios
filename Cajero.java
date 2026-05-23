/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cajero;
import java.util.Scanner;
/**
 *
 * @author josue
 */
public class Cajero {

    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        double precio = 0;
        double ISV = 0;
        double subtotal = 0;
        double total = 0;
        
        System.out.println("Bienvenidos al Cajero automatico de productos");
        
        //Arreglo donde almacenamos 10 productos
        for(int i = 1; i <= 10; i++){
            System.out.println("Ingrese el precio del producto: " + i);
            precio = scan.nextDouble();
            
            subtotal = precio + subtotal;
            System.out.println("Subtotal antes de ISV: " + subtotal);
        }//fin de for 
        
        //sumatoria de impuestos y el total a pagar 
       ISV = subtotal * 0.20;
       total = subtotal + ISV;
       
        System.out.println("ISV: " + ISV);
        System.out.println("Total a pagar: " + total);
        
    }//fin de main
    
}//fin de class
