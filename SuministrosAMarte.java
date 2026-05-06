/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package suministros.a.marte;

/**
 *
 * @author josue
 */
import java.util.Scanner;

public class SuministrosAMarte  {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // datos
        System.out.println("Numero de contenedor que aterrizo?:");
        int codigo = Integer.parseInt(scan.nextLine());

        System.out.println("cuantas raciones de comida quedan?:");
        double raciones = Double.parseDouble(scan.nextLine());

        System.out.println("Litros de agua que quedan?:");
        double agua = Double.parseDouble(scan.nextLine());

        // procedimiento
        double comidaPorColono = raciones / 12;

        String estadoAgua;
        if (agua >= 500) {
            estadoAgua = "Suficiente";
        } else {
            estadoAgua = "Insuficiente";
        }

        // resultado
        
        System.out.println("Suministros");
        System.out.println("Contenedor: " + codigo);
        System.out.println("Raciones totales: " + raciones);
        System.out.println("Comida por colono: " + comidaPorColono);
        System.out.println("Estado del agua: " + estadoAgua);

        scan.close();
    }
}



