package view;

import java.util.*;

public class EventoView {
    public int menu() {
        System.out.println("==== Eventos ====");
        System.out.println("1. Listar eventos");
        System.out.println("2. Criar evento");
        System.out.println("3. Deletar evento");
        System.out.println("4. Inscrever usuário em evento");
        System.out.println("5. Desinscrever usuário de evento");
        System.out.println("6. Listar inscritos em evento");
        System.out.println("0. Voltar");
        System.out.print("Escolha uma opção: ");
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public void listar(List<Map<String, String>> eventos) {
        System.out.println("ID | Nome | Data | Local");
        for (Map<String, String> e : eventos) {
            System.out.printf("%s | %s | %s | %s\n", e.get("id"), e.get("nome"), e.get("data"), e.get("local"));
        }
    }

    public String[] criar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome do evento: ");
        String nome = sc.nextLine();
        System.out.print("Data (YYYY-MM-DD): ");
        String data = sc.nextLine();
        System.out.print("Local: ");
        String local = sc.nextLine();
        return new String[]{nome, data, local};
    }

    public int deletar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID do evento para deletar: ");
        return sc.nextInt();
    }

    public int[] inscreverUsuario() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID do usuário: ");
        int usuarioId = sc.nextInt();
        System.out.print("ID do evento: ");
        int eventoId = sc.nextInt();
        return new int[]{usuarioId, eventoId};
    }

    public int[] desinscreverUsuario() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID do usuário: ");
        int usuarioId = sc.nextInt();
        System.out.print("ID do evento: ");
        int eventoId = sc.nextInt();
        return new int[]{usuarioId, eventoId};
    }

    public int listarInscritos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID do evento para listar inscritos: ");
        return sc.nextInt();
    }

    public void listarUsuarios(List<Map<String, String>> usuarios) {
        System.out.println("ID | Nome | Email");
        for (Map<String, String> u : usuarios) {
            System.out.printf("%s | %s | %s\n", u.get("id"), u.get("nome"), u.get("email"));
        }
    }
}
