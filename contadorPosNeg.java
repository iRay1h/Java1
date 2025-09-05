import java.util.Scanner;

public class contadorPosNeg {
    
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    int positivos = 0;
    int negativos = 0;
    int ceros = 0;

    for (int i = 0; i < 10; i++) {
        System.out.println("Ingrese un numero: ");
        int numero = scanner.nextInt();

        if (numero > 0) {
            positivos++;
        } else if (numero < 0) {
            negativos++;
        } else {
            ceros++;
        }
    }

    System.out.println("Cantidad de números positivos: " + positivos);
    System.out.println("Cantidad de números negativos: " + negativos);
    System.out.println("Cantidad de ceros: " + ceros);
}
}