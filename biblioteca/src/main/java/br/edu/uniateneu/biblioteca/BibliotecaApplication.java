
package br.edu.uniateneu.biblioteca;

import br.edu.uniateneu.biblioteca.view.TelaLogin;

import javafx.application.Application;
import javafx.stage.Stage;

public class BibliotecaApplication extends Application {

    @Override
    public void start(Stage stage) {

        TelaLogin tela = new TelaLogin();
        tela.start(stage);

    }

    public static void main(String[] args) {
        launch(args);
    }
}
