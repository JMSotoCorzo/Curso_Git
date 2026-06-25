// Archivo: Bienvenida.java
import java.util.Scanner;

public class Bienvenida_local {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Por favor, ingresa tu nombre: ");
        String nombre = scanner.nextLine().trim();

        // Validar que el nombre no esté vacío
        if (nombre.isEmpty()) {
            System.out.println("No ingresaste un nombre.");
        } else {
            System.out.println("¡Bienvenido/a, al curso de git " + nombre + "!");
        }

        scanner.close();
    }
}