import java.util.Scanner;

public class NumeroPN {
    
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Ingrese un número entero positivo: ");
    int numero = scanner.nextInt(); 

    if (numero <= 0) {
        System.out.println("El número debe ser positivo.");
        return;
    }

    else {}

    for (int i = 1; i <= numero; i++) {
        System.out.println(i);
        if (i % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
            
        }
    }
}
}

