package controller;

import model.UsuarioModel;
import view.UsuarioView;

public class UsuarioController {
    private UsuarioModel model;
    private UsuarioView view;

    public UsuarioController(UsuarioModel model, UsuarioView view) {
        this.model = model;
        this.view = view;
    }

    public void menu() {
        int op;
        do {
            op = view.menu();
            switch (op) {
                case 1:
                    view.listar(model.listar());
                    break;
                case 2:
                    String[] dados = view.criar();
                    model.criar(dados[0], dados[1]);
                    break;
                case 3:
                    int id = view.deletar();
                    model.deletar(id);
                    break;
            }
        } while (op != 0);
    }
}
