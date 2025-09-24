package view;

import java.util.Scanner;

public class IndexView {
    public int menu() {
        System.out.println("==== Sistema de Eventos ====");
        System.out.println("1. Gerenciar Eventos");
        System.out.println("2. Gerenciar Usuários");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }
}
