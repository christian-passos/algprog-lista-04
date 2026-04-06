import java.util.Scanner;

public class MostrarNota {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double nota;

        while (true) {
            System.out.print("Insira uma nota entre zero e dez: ");
            nota = scanner.nextDouble();

            if (nota >= 0 && nota <= 10) {
                break;
            } else {
                System.out.println("Nota inválida, insira uma nota novamente.");
            }
        }

        System.out.println("Nota válida informada: " + nota);
        scanner.close();
    }
}