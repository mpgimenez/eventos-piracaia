package view;

import java.util.*;

public class UsuarioView {
    public int menu() {
        System.out.println("==== Usuários ====");
        System.out.println("1. Listar usuários");
        System.out.println("2. Criar usuário");
        System.out.println("3. Deletar usuário");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public void listar(List<Map<String, String>> usuarios) {
        System.out.println("ID | Nome | Email");
        for (Map<String, String> u : usuarios) {
            System.out.printf("%s | %s | %s\n", u.get("id"), u.get("nome"), u.get("email"));
        }
    }

    public String[] criar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome do usuário: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        return new String[]{nome, email};
    }

    public int deletar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID do usuário para deletar: ");
        return sc.nextInt();
    }
}
