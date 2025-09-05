import java.util.Scanner;

public class sumaDePares {
    
 public static void main(String[] args) {
    
    Scanner scanner = new Scanner (System.in);
    int numero = 0;
    int suma = 0;

    System.out.println("Ingrese un numero positivo para sumar los pares hasta ese numero: ");
    numero = scanner.nextInt();

    for (int i = 0; i <= numero; i += 2) {
        suma += i;
    }

    System.out.println("La suma de los numeros pares hasta " + numero + " es: " + suma);
 }

}
