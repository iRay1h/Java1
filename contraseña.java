import java.util.Scanner;

public class contraseña {
    public static void main(String[] args) {
        final String CONTRASENA_CORRECTA = "sena2025";
        Scanner scanner = new Scanner(System.in);
        String entrada;

        do {
            System.out.print("Introduce la contraseña: ");
            entrada = scanner.nextLine();
            if (!entrada.equals(CONTRASENA_CORRECTA)) {
                System.out.println("Contraseña incorrecta. Intenta de nuevo.");
            }
        } while (!entrada.equals(CONTRASENA_CORRECTA));

        System.out.println("¡Contraseña correcta!");
    }
}
