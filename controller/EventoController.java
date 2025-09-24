package controller;

import model.EventoModel;
import view.EventoView;

public class EventoController {
    private EventoModel model;
    private EventoView view;

    public EventoController(EventoModel model, EventoView view) {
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
                    model.criar(dados[0], dados[1], dados[2]);
                    break;
                case 3:
                    int id = view.deletar();
                    model.deletar(id);
                    break;
                case 4: {
                    int[] ids = view.inscreverUsuario();
                    model.inscreverUsuario(ids[0], ids[1]);
                    break;
                }
                case 5: {
                    int[] ids = view.desinscreverUsuario();
                    model.desinscreverUsuario(ids[0], ids[1]);
                    break;
                }
                case 6: {
                    int eventoId = view.listarInscritos();
                    view.listarUsuarios(model.listarInscritos(eventoId));
                    break;
                }
            }
        } while (op != 0);
    }
}
