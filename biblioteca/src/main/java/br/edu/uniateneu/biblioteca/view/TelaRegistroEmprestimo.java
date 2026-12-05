
package br.edu.uniateneu.biblioteca.view;

import br.edu.uniateneu.biblioteca.controller.AcervoLivros;
import br.edu.uniateneu.biblioteca.controller.AcervoEmprestimos;
import br.edu.uniateneu.biblioteca.model.Emprestimo;
import br.edu.uniateneu.biblioteca.model.Livro;
import br.edu.uniateneu.biblioteca.model.Usuario;
import br.edu.uniateneu.biblioteca.model.PerfilUsuario;

import java.time.LocalDate;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class TelaRegistroEmprestimo {

    public void start(Stage stage) {

        Label titulo = new Label("Registro de Empréstimos");

        Usuario usuarioTeste = new Usuario(
                "Aluno Teste",
                "000.000.000-00",
                "aluno@uniateneu.edu.br",
                "1234",
                PerfilUsuario.ALUNO
        );

        Label labelUsuario = new Label(
                "Usuário: " + usuarioTeste.getNome()
        );

        ComboBox<Livro> campoLivro = new ComboBox<>();
        campoLivro.getItems().setAll(AcervoLivros.getLivros());
        campoLivro.setPromptText("Selecione um livro");
        campoLivro.setMaxWidth(Double.MAX_VALUE);

        campoLivro.setConverter(new javafx.util.StringConverter<>() {
            @Override
            public String toString(Livro livro) {
                return livro == null ? "" : livro.getTitulo();
            }

            @Override
            public Livro fromString(String texto) {
                return null;
            }
        });

        DatePicker campoDevolucao = new DatePicker();
        campoDevolucao.setPromptText("Data prevista para devolução");

        Button botaoRegistrar = new Button("Registrar empréstimo");
        botaoRegistrar.setMaxWidth(Double.MAX_VALUE);

        Button botaoVoltar = new Button("Voltar ao Menu");
        botaoVoltar.setMaxWidth(Double.MAX_VALUE);

        Label mensagem = new Label();
        mensagem.setWrapText(true);

        botaoRegistrar.setOnAction(event -> {

            Livro livroSelecionado = campoLivro.getValue();
            LocalDate dataDevolucao = campoDevolucao.getValue();

            if (livroSelecionado == null || dataDevolucao == null) {
                mensagem.setText("Selecione um livro e a data de devolução.");
                mensagem.setTextFill(Color.RED);
                return;
            }

            if (!Boolean.TRUE.equals(livroSelecionado.getDisponivel())) {
                mensagem.setText("Este livro não está disponível.");
                mensagem.setTextFill(Color.RED);
                return;
            }

            if (!dataDevolucao.isAfter(LocalDate.now())) {
                mensagem.setText("A devolução deve ser uma data futura.");
                mensagem.setTextFill(Color.RED);
                return;
            }

            Emprestimo emprestimo = new Emprestimo(
                    LocalDate.now(),
                    dataDevolucao,
                    usuarioTeste,
                    livroSelecionado
            );

            AcervoEmprestimos.adicionarEmprestimo(emprestimo);

            livroSelecionado.setDisponivel(false);

            mensagem.setText(
                    "Empréstimo registrado com sucesso para "
                    + usuarioTeste.getNome() + "!"
            );
            mensagem.setTextFill(Color.GREEN);

            campoLivro.getItems().remove(livroSelecionado);
            campoLivro.setValue(null);
            campoDevolucao.setValue(null);
        });

        botaoVoltar.setOnAction(event -> {
            TelaMenuPrincipal menu = new TelaMenuPrincipal();
            menu.start(stage);
        });

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(25));

        layout.getChildren().addAll(
                titulo,
                labelUsuario,
                new Label("Livro:"),
                campoLivro,
                new Label("Data prevista para devolução:"),
                campoDevolucao,
                botaoRegistrar,
                mensagem,
                botaoVoltar
        );

        Scene cena = new Scene(layout, 420, 450);

        stage.setTitle("Registro de Empréstimos");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
