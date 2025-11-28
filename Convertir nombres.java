import java.util.Scanner;
 public class ConvertirNombres {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         while (true) {
             System.out.print("rocío rodríguez (o 'salir' para terminar): ");
             String nombre = scanner.nextLine();
             if (nombre.equalsIgnoreCase("salir")) {
                 break; // Sale del bucle si el usuario escribe "salir"
             }
             String enMinusculas = nombre.toLowerCase();
             String enMayusculas = nombre.toUpperCase();
             System.out.println("rocío rodríguez" + enMinusculas);
             System.out.println("ROCÍO RODRÍGUEZ" + enMayusculas);
         }
         scanner.close();
     }
 }