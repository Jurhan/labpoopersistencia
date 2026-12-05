
package br.edu.uniateneu.biblioteca.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaMenuPrincipal {

    public void start(Stage stage) {

        Label titulo = new Label("Sistema de Biblioteca");
        Label subtitulo = new Label("Menu Principal");

        Button botaoCadastro = new Button("Cadastro de Livros");
        Button botaoConsulta = new Button("Consulta do Acervo");
        Button botaoEmprestimo = new Button("Registro de Empréstimos");

        botaoCadastro.setMaxWidth(Double.MAX_VALUE);
        botaoConsulta.setMaxWidth(Double.MAX_VALUE);
        botaoEmprestimo.setMaxWidth(Double.MAX_VALUE);

        botaoCadastro.setOnAction(event -> {
            TelaCadastroLivro tela = new TelaCadastroLivro();
            tela.start(stage);
        });

        botaoConsulta.setOnAction(event -> {
            TelaConsultaAcervo tela = new TelaConsultaAcervo();
            tela.start(stage);
        });

        botaoEmprestimo.setOnAction(event -> {
            TelaRegistroEmprestimo tela = new TelaRegistroEmprestimo();
            tela.start(stage);
        });

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(30));

        layout.getChildren().addAll(
                titulo,
                subtitulo,
                botaoCadastro,
                botaoConsulta,
                botaoEmprestimo
        );

        Scene cena = new Scene(layout, 400, 350);

        stage.setTitle("Sistema de Biblioteca");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
