import java.util.Scanner;

public class CalculoPopulacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            double populacao_A, populacao_B, taxa_A, taxa_B;
            int anos = 0;

            while (true) {
                System.out.print("Insira a população do país A: ");
                populacao_A = scanner.nextDouble();
                if (populacao_A > 0) break;
                System.out.println("População deve ser maior que zero.");
            }

            while (true) {
                System.out.print("Insira a taxa de crescimento do país A (%): ");
                taxa_A = scanner.nextDouble() / 100;
                if (taxa_A >= 0) break;
                System.out.println("Taxa deve ser positiva.");
            }

            while (true) {
                System.out.print("Insira a população do país B: ");
                populacao_B = scanner.nextDouble();
                if (populacao_B > 0) break;
                System.out.println("População deve ser maior que zero.");
            }

            while (true) {
                System.out.print("Insira a taxa de crescimento do país B (%): ");
                taxa_B = scanner.nextDouble() / 100;
                if (taxa_B >= 0) break;
                System.out.println("Taxa deve ser positiva.");
            }

            while (populacao_A < populacao_B) {
                populacao_A += populacao_A * taxa_A;
                populacao_B += populacao_B * taxa_B;
                anos++;
            }

            System.out.println("Serão necessários " + anos + " anos.");
            System.out.print("Deseja repetir a operação? (s/n): ");
            continuar = scanner.next().toLowerCase();
        } while (continuar.equals("s"));

        scanner.close();
    }
}