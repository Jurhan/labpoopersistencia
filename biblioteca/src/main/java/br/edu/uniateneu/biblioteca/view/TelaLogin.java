
package br.edu.uniateneu.biblioteca.view;

import br.edu.uniateneu.biblioteca.model.Usuario;
import br.edu.uniateneu.biblioteca.model.PerfilUsuario;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class TelaLogin {

    public void start(Stage stage) {

        Label titulo = new Label("Acesso ao Sistema de Biblioteca");

        Label labelEmail = new Label("E-mail:");
        TextField campoEmail = new TextField();
        campoEmail.setPromptText("Digite seu e-mail");

        Label labelSenha = new Label("Senha:");
        PasswordField campoSenha = new PasswordField();
        campoSenha.setPromptText("Digite sua senha");

        Button botaoEntrar = new Button("Entrar");
        botaoEntrar.setMaxWidth(Double.MAX_VALUE);

        Label mensagem = new Label();
        mensagem.setWrapText(true);

        Usuario usuarioTeste = new Usuario(
            "Aluno Teste",
            "000.000.000-00",
            "aluno@uniateneu.edu.br",
            "1234",
            PerfilUsuario.ALUNO
        );

        botaoEntrar.setOnAction(event -> {

            String email = campoEmail.getText();
            String senha = campoSenha.getText();

            if (email.isBlank() || senha.isBlank()) {
                mensagem.setText("Por favor, preencha todos os campos.");
                mensagem.setTextFill(Color.RED);

            } else if (
                usuarioTeste.getEmail().equalsIgnoreCase(email)
                && usuarioTeste.getSenha().equals(senha)
                && Boolean.TRUE.equals(usuarioTeste.getAtivo())
            ) {

                TelaMenuPrincipal menu = new TelaMenuPrincipal();
                menu.start(stage);

            } else {
                mensagem.setText("Credenciais inválidas ou usuário inativo.");
                mensagem.setTextFill(Color.RED);
            }
        });

        VBox layout = new VBox(12);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        layout.getChildren().addAll(
            titulo,
            labelEmail,
            campoEmail,
            labelSenha,
            campoSenha,
            botaoEntrar,
            mensagem
        );

        Scene cena = new Scene(layout, 400, 350);

        stage.setTitle("Sistema de Biblioteca");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
