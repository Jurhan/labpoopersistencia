
package br.edu.uniateneu.biblioteca.controller;

import br.edu.uniateneu.biblioteca.model.Livro;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AcervoLivros {

    private static final ObservableList<Livro> livros =
            FXCollections.observableArrayList();

    public static ObservableList<Livro> getLivros() {
        return livros;
    }

    public static void adicionarLivro(Livro livro) {
        livros.add(livro);
    }
}
