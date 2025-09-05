import java.util.Scanner;
import java.util.Random;

public class adivinarRandom {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numeroSecreto = random.nextInt(50) + 1;
        int intento = 0;

        System.out.println("Adivina el número secreto entre 1 y 50:");

        do {
            System.out.print("Ingresa tu número: ");
            intento = scanner.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("El número secreto es mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("El número secreto es menor.");
            } else {
                System.out.println("¡Felicidades! Has adivinado el número.");
            }
        } while (intento != numeroSecreto);

        scanner.close();
    }
    
}
