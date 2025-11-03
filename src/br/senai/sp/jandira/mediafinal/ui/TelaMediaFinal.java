package br.senai.sp.jandira.mediafinal.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaMediaFinal extends Application {


    @Override
    public void start(Stage stage) throws Exception {

        //criar a tela com essas medidas
        stage.setWidth(600);
        stage.setHeight(500);
        //proibir ou liberar mudar o tamanho da tela
        stage.setResizable(false);
        //colocar titulo
        stage.setTitle("Média Final");

        //criar painel principal (root)
        BorderPane root = new BorderPane();

        //criar o label com titulo da tela
        Label titulo = new Label();
        titulo.setText("Ecola SENAI \"Prof. Vicente Amato\"");
        titulo.setStyle("-fx-font-size: 22; -fx-text-fill: white");
        titulo.setPadding(new Insets(10, 0, 10, 10));

        //criando o hbox
        HBox painelSuperior = new HBox();
        painelSuperior.setStyle("-fx-background-color: #4c8dff");
        //colocando os "filhos" dentro do hbox
        painelSuperior.getChildren().addAll(titulo);

        //Criação do formulário
        VBox painelFormulario = new VBox();
        painelFormulario.setStyle("-fx-background-color: #b2ceff");
        painelFormulario.setPadding(new Insets(20));
        painelFormulario.setSpacing(4);

        Label lblNomeAluno = new Label("Nome do Aluno: ");
        Label lblNota1 = new Label("Nota 1: ");
        Label lblNota2 = new Label("Nota 2: ");
        Label lblNota3 = new Label("Nota 3: ");
        Label lblNota4 = new Label("Nota 4: ");

        TextField tfNomeAluno = new TextField();
        TextField tfNota1 = new TextField();
        TextField tfNota2 = new TextField();
        TextField tfNota3 = new TextField();
        TextField tfNota4 = new TextField();

        painelFormulario.getChildren().addAll(
                lblNomeAluno, tfNomeAluno,
                lblNota1,tfNota1,
                lblNota2,tfNota2,
                lblNota3,tfNota3,
                lblNota4, tfNota4
        );

        //cirando os botões
        VBox painelBotoes = new VBox();
        painelBotoes.setPadding(new Insets(0,15,0,0));
        painelBotoes.setSpacing(15);
        painelBotoes.setAlignment(Pos.CENTER);
        painelBotoes.setStyle("-fx-background-color: #b2ceff");

        Button btCalcularMedia = new Button("Calcular Média");
        btCalcularMedia.setPrefWidth(150);
        btCalcularMedia.setPrefHeight(90);

        Button btLimpar = new Button("Limpar");
        btLimpar.setPrefWidth(150);
        btLimpar.setPrefHeight(70);

        Button btSair = new Button("Sair");
        btSair.setPrefWidth(150);
        btSair.setPrefHeight(70);

        painelBotoes.getChildren().addAll(
                btCalcularMedia,
                btLimpar,
                btSair
        );

        //criando a saída
        VBox painelResultados = new VBox();
        painelResultados.setStyle("-fx-background-color: #4c8dff");

        Label lblResultados = new Label("Resultado: ");
        Label lblNomeResultado = new Label("Nome do aluno: ");
        Label lblMedialFinal = new Label("Média Final: ");
        Label lblSituacaoFinal = new Label("Situação: ");

        painelResultados.getChildren().addAll(
                lblResultados,
                lblNomeResultado,
                lblMedialFinal,
                lblSituacaoFinal

        );



        //adicionando conteudo ao root
        root.setTop(painelSuperior);
        root.setCenter(painelFormulario);
        root.setRight(painelBotoes);
        root.setBottom(painelResultados);

        //Criar o objeto scene
        Scene scene = new Scene(root);

        //colocar a cena no stage
        stage.setScene(scene);
        stage.show();


        stage.show();
    }
}
