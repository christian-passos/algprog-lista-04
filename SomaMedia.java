import java.util.Scanner;

public class SomaMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double soma = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Insira um " + i + "º número: ");
            soma += scanner.nextDouble();
        }

        double media = soma / 5;
        System.out.println("A soma dos números digitados foi: " + soma);
        System.out.println("A média dos números digitados foi: " + media);
        scanner.close();
    }
}