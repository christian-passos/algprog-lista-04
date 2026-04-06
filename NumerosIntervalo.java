import java.util.Scanner;

public class NumerosIntervalo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe um numero inteiro: ");
        int num_1 = scanner.nextInt();
        System.out.print("Informe outro número inteiro: ");
        int num_2 = scanner.nextInt();

        int intervalo = Math.min(num_1, num_2);
        int fim = Math.max(num_1, num_2);

        for (int i = intervalo + 1; i < fim; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        scanner.close();
    }
}