import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays com logins e senhas
        String[] usuarios = {"user"};
        String[] senhasUsuarios = {"123"};

        String[] admins = {"admin"};
        String[] senhasAdmins = {"1234"};

        System.out.print("Digite seu login: ");
        String login = sc.nextLine();

        System.out.print("Digite sua senha: ");
        String senha = sc.nextLine();

        boolean logado = false;
        boolean isAdmin = false;

        // Verifica se é usuário
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i].equals(login) && senhasUsuarios[i].equals(senha)) {
                logado = true;
                isAdmin = false;
            }
        }

        // Verifica se é admin
        for (int i = 0; i < admins.length; i++) {
            if (admins[i].equals(login) && senhasAdmins[i].equals(senha)) {
                logado = true;
                isAdmin = true;
            }
        }

        if (logado) {
            if (isAdmin) {
                System.out.println("\nBem-vindo ADMIN " + login + "!");
                menuAdmin(sc);
            } else {
                System.out.println("\nBem-vindo USUÁRIO " + login + "!");
                menuUsuario(sc);
            }
        } else {
            System.out.println("Login ou senha incorretos!");
        }

        sc.close();
    }

    public static void menuUsuario(Scanner sc) {
        System.out.println("===== MENU USUÁRIO =====");
        System.out.println("1 - Ver produtos");
        System.out.println("2 - Sair");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Lista de produtos: Arroz, Feijão, Macarrão");
                break;
            case 2:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    public static void menuAdmin(Scanner sc) {
        System.out.println("===== MENU ADMIN =====");
        System.out.println("1 - Adicionar produto");
        System.out.println("2 - Remover produto");
        System.out.println("3 - Ver produtos");
        System.out.println("4 - Sair");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Produto adicionado!");
                break;
            case 2:
                System.out.println("Produto removido!");
                break;
            case 3:
                System.out.println("Lista de produtos: Arroz, Feijão, Macarrão");
                break;
            case 4:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}