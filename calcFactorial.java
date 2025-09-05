import java.util.Scanner;

public class calcFactorial {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner (System.in);
        System.out.println("Ingrese un numero para calcular su factorial: ");
        int numero = scanner.nextInt();
        int factorial = 1;

        for (int i = 1; i <= numero; i++) {
            factorial *= i;
        }

        System.out.println("El factorial de " + numero + " es: " + factorial);
    }
    
}
