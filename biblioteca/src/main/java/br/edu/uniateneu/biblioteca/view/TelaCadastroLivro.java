
package br.edu.uniateneu.biblioteca.view;

import br.edu.uniateneu.biblioteca.model.Categoria;
import br.edu.uniateneu.biblioteca.model.Livro;
import br.edu.uniateneu.biblioteca.controller.AcervoLivros;

import java.time.LocalDate;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class TelaCadastroLivro {

    public void start(Stage stage) {

        Label titulo = new Label("Cadastro de Livros");

        TextField campoTitulo = new TextField();
        campoTitulo.setPromptText("Título do livro");

        TextField campoAutor = new TextField();
        campoAutor.setPromptText("Nome do autor");

        TextField campoIsbn = new TextField();
        campoIsbn.setPromptText("ISBN");

        TextField campoPaginas = new TextField();
        campoPaginas.setPromptText("Número de páginas");

        DatePicker campoData = new DatePicker();
        campoData.setPromptText("Data de aquisição");

        ComboBox<Categoria> campoCategoria = new ComboBox<>();
        campoCategoria.getItems().setAll(Categoria.values());
        campoCategoria.setPromptText("Selecione a categoria");

        campoCategoria.setConverter(new StringConverter<>() {
            @Override
            public String toString(Categoria categoria) {
                return categoria == null ? "" : categoria.getDescricao();
            }

            @Override
            public Categoria fromString(String texto) {
                return Categoria.fromDescricao(texto);
            }
        });

        campoCategoria.setMaxWidth(Double.MAX_VALUE);

        Button botaoCadastrar = new Button("Cadastrar livro");
        botaoCadastrar.setMaxWidth(Double.MAX_VALUE);

        Button botaoVoltar = new Button("Voltar ao Menu");
        botaoVoltar.setMaxWidth(Double.MAX_VALUE);

        Label mensagem = new Label();
        mensagem.setWrapText(true);

        botaoCadastrar.setOnAction(event -> {

            String nomeLivro = campoTitulo.getText().trim();
            String autor = campoAutor.getText().trim();
            String isbn = campoIsbn.getText().trim();
            String paginasTexto = campoPaginas.getText().trim();

            LocalDate data = campoData.getValue();
            Categoria categoria = campoCategoria.getValue();

            if (nomeLivro.isBlank() || autor.isBlank()
                    || isbn.isBlank() || paginasTexto.isBlank()
                    || data == null || categoria == null) {

                mensagem.setText("Preencha todos os campos.");
                mensagem.setTextFill(Color.RED);
                return;
            }

            try {
                Integer paginas = Integer.parseInt(paginasTexto);

                if (paginas <= 0) {
                    mensagem.setText("O número de páginas deve ser maior que zero.");
                    mensagem.setTextFill(Color.RED);
                    return;
                }

                Livro livro = new Livro(
                        nomeLivro,
                        data,
                        true,
                        autor,
                        isbn,
                        paginas
                );

                livro.setCategoria(categoria);

                AcervoLivros.adicionarLivro(livro);

                mensagem.setText(
                        "Livro cadastrado com sucesso! Total: "
                        + AcervoLivros.getLivros().size()
                );
                mensagem.setTextFill(Color.GREEN);

            } catch (NumberFormatException erro) {
                mensagem.setText("Digite um número válido de páginas.");
                mensagem.setTextFill(Color.RED);
            }
        });

        botaoVoltar.setOnAction(event -> {
            TelaMenuPrincipal menu = new TelaMenuPrincipal();
            menu.start(stage);
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(25));

        layout.getChildren().addAll(
                titulo,
                new Label("Título:"),
                campoTitulo,
                new Label("Autor:"),
                campoAutor,
                new Label("ISBN:"),
                campoIsbn,
                new Label("Número de páginas:"),
                campoPaginas,
                new Label("Data de aquisição:"),
                campoData,
                new Label("Categoria:"),
                campoCategoria,
                botaoCadastrar,
                mensagem,
                botaoVoltar
        );

        Scene cena = new Scene(layout, 400, 680);

        stage.setTitle("Cadastro de Livros");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
