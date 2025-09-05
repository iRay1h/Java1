import java.util.Scanner;

public class fibonacci {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner (System.in);
        System.out.println("Ingrese un numero para calcular su serie de Fibonacci: ");
        int numero = scanner.nextInt();
        int a = 0, b = 1;

        System.out.print("Serie de Fibonacci hasta " + numero + ": ");
        while (a <= numero) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

    }

}
