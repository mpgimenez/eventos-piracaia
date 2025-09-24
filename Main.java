import controller.*;
import model.*;
import view.*;

public class Main {
    public static void main(String[] args) {
        IndexView indexView = new IndexView();
        EventoModel eventoModel = new EventoModel();
        EventoView eventoView = new EventoView();
        EventoController eventoController = new EventoController(eventoModel, eventoView);

        UsuarioModel usuarioModel = new UsuarioModel();
        UsuarioView usuarioView = new UsuarioView();
        UsuarioController usuarioController = new UsuarioController(usuarioModel, usuarioView);

        IndexController indexController = new IndexController(indexView);

        int op;
        do {
            op = indexController.menu();
            switch (op) {
                case 1:
                    eventoController.menu();
                    break;
                case 2:
                    usuarioController.menu();
                    break;
            }
        } while (op != 0);

        System.out.println("Saindo...");
    }
}
