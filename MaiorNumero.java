import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double maior = Double.MIN_VALUE;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Insira um " + i + "º número: ");
            double numero = scanner.nextDouble();
            if (numero > maior) {
                maior = numero;
            }
        }

        System.out.println("O maior número digitado foi: " + maior);
        scanner.close();
    }
}