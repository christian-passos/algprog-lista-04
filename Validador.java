import java.util.Scanner;

public class Validador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome, sexo, estadoCivil;
        int idade;
        double salario;

        while (true) {
            System.out.print("Insira um nome (maior que 3 caracteres): ");
            nome = scanner.nextLine();
            if (nome.length() > 3) break;
            System.out.println("Nome inválido.");
        }

        while (true) {
            System.out.print("Insira uma idade (entre 0 e 150): ");
            idade = scanner.nextInt();
            if (idade >= 0 && idade <= 150) break;
            System.out.println("Idade inválida.");
        }

        while (true) {
            System.out.print("(Insira um valor de salário (maior que zero): ");
            salario = scanner.nextDouble();
            if (salario > 0) break;
            System.out.println("Salário inválido.");
        }

        scanner.nextLine();

        while (true) {
            System.out.print("Informe o sexo ('f' ou 'm'): ");
            sexo = scanner.nextLine().toLowerCase();
            if (sexo.equals("f") || sexo.equals("m")) break;
            System.out.println("Sexo inválido.");
        }

        while (true) {
            System.out.print("Insira o estado civil ('s', 'c', 'v', 'd'): ");
            estadoCivil = scanner.nextLine().toLowerCase();
            if (estadoCivil.equals("s") || estadoCivil.equals("c") || estadoCivil.equals("v") || estadoCivil.equals("d")) break;
            System.out.println("Estado civil inválido.");
        }

        System.out.println("Informações validadas com sucesso.");
        scanner.close();
    }
}