import java.util.Scanner;

public class NomeSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String usuario, senha;

        while (true) {
            System.out.print("Insira o nome do usuário: ");
            usuario = scanner.nextLine();
            System.out.print("Insira sua senha: ");
            senha = scanner.nextLine();

            if (!senha.equals(usuario)) {
                break;
            } else {
                System.out.println("Erro: A senha não pode ser igual ao nome de usuário.");
            }
        }

        System.out.println("Usuário e senha cadastrados com sucesso.");
        scanner.close();
    }
}