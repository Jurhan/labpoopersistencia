
package br.edu.uniateneu.biblioteca.controller;

import br.edu.uniateneu.biblioteca.model.Emprestimo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AcervoEmprestimos {

    private static final ObservableList<Emprestimo> emprestimos =
            FXCollections.observableArrayList();

    public static ObservableList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public static void adicionarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }
}
