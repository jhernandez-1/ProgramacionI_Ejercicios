/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlaccesso;
import java.util.Scanner;

/**
 *
 * @author josue
 */
public class ControlAccesso {
   

    /**
     * Control de acceso a un edificio
        Un sistema de seguridad debe controlar el acceso a un edificio según la edad y la
        autorización de una persona.
        En la primera etapa, el sistema debe verificar si la persona es mayor de edad (18 años o
        más).
        En la segunda etapa, el sistema debe indicar si la persona puede ingresar o no, considerando
        que solo pueden ingresar las personas mayores de edad; en caso contrario, se debe mostrar
        un mensaje indicando que el acceso está restringido.
        En la tercera etapa, el sistema debe realizar una evaluación más detallada:
        • Si la persona es menor de 18 años, el acceso es denegado.
        • Si la persona es mayor o igual a 18 años y tiene autorización, el acceso es permitido.
        • Si la persona es mayor o igual a 18 años, pero no tiene autorización, el acceso es
            denegado por falta de permiso.
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        Scanner input = new Scanner (System.in);
        
        int edad = 0;
        int Acceso = 0;
        
        System.out.println("Bienvenidos al punto de control de Accesso");
        System.out.println("Cuentame cuantos anios tienes?");
        edad = input.nextInt();
        
        if (edad >= 18){
            System.out.println("Eres mayor de edad");
            System.out.println("Dime cuentas con un permiso para ingresar: 1.(SI) O 2.(NO)");
            Acceso = input.nextInt();
        }
        
        else {
            System.out.println("Aun eres menor de edad: Accesso Restringido");
        }
        
       if (Acceso == 1){
           System.out.println("Cuentas con un permiso y eres mayor de edad");
           System.out.println("Puedes Ingresar: Bienvenido");
       }
       
       else {
           System.out.println("No tienes un permiso para ingresar: Accesso Denegado");
           
       }
  
               
              
    }//fin de main
}//fin de class

            
        
        
        
    
    

