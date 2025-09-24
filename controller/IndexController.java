package controller;

import view.IndexView;

public class IndexController {
    private IndexView view;

    public IndexController(IndexView view) {
        this.view = view;
    }

    public int menu() {
        return view.menu();
    }
}
