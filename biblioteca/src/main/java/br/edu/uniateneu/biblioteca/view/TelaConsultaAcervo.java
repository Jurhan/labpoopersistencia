
package br.edu.uniateneu.biblioteca.view;

import br.edu.uniateneu.biblioteca.controller.AcervoLivros;
import br.edu.uniateneu.biblioteca.model.Livro;

import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaConsultaAcervo {

    public void start(Stage stage) {

        Label titulo = new Label("Consulta do Acervo");

        TextField campoPesquisa = new TextField();
        campoPesquisa.setPromptText("Pesquisar livro por título ou autor");

        TableView<Livro> tabela = new TableView<>();

        TableColumn<Livro, String> colunaTitulo =
                new TableColumn<>("Título");
        colunaTitulo.setCellValueFactory(
                new PropertyValueFactory<>("titulo"));

        TableColumn<Livro, String> colunaAutor =
                new TableColumn<>("Autor");
        colunaAutor.setCellValueFactory(
                new PropertyValueFactory<>("autor"));

        TableColumn<Livro, String> colunaIsbn =
                new TableColumn<>("ISBN");
        colunaIsbn.setCellValueFactory(
                new PropertyValueFactory<>("isbn"));

        TableColumn<Livro, String> colunaCategoria =
                new TableColumn<>("Categoria");
        colunaCategoria.setCellValueFactory(
                new PropertyValueFactory<>("categoria"));

        TableColumn<Livro, Boolean> colunaDisponivel =
                new TableColumn<>("Disponível");
        colunaDisponivel.setCellValueFactory(
                new PropertyValueFactory<>("disponivel"));

        tabela.getColumns().addAll(
                colunaTitulo,
                colunaAutor,
                colunaIsbn,
                colunaCategoria,
                colunaDisponivel
        );

        colunaTitulo.setPrefWidth(150);
        colunaAutor.setPrefWidth(130);
        colunaIsbn.setPrefWidth(100);
        colunaCategoria.setPrefWidth(120);
        colunaDisponivel.setPrefWidth(90);

        FilteredList<Livro> livrosFiltrados =
                new FilteredList<>(AcervoLivros.getLivros(), livro -> true);

        tabela.setItems(livrosFiltrados);

        campoPesquisa.textProperty().addListener(
                (observable, valorAntigo, novoValor) -> {

                    livrosFiltrados.setPredicate(livro -> {

                        if (novoValor == null || novoValor.isBlank()) {
                            return true;
                        }

                        String busca = novoValor.toLowerCase();

                        return livro.getTitulo().toLowerCase().contains(busca)
                                || livro.getAutor().toLowerCase().contains(busca);
                    });
                }
        );

        Button botaoVoltar = new Button("Voltar ao Menu");
        botaoVoltar.setMaxWidth(Double.MAX_VALUE);

        botaoVoltar.setOnAction(event -> {
            TelaMenuPrincipal menu = new TelaMenuPrincipal();
            menu.start(stage);
        });

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(20));

        layout.getChildren().addAll(
                titulo,
                campoPesquisa,
                tabela,
                botaoVoltar
        );

        Scene cena = new Scene(layout, 700, 490);

        stage.setTitle("Consulta do Acervo");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
