package com.template.main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

/**
 * Classe responsável pela janela e ciclo de vida da interface JavaFX.
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        URL fxmlLocation = getClass().getResource("/com/template/main.fxml");

        if (fxmlLocation == null) {
            throw new IllegalStateException("Não foi possível localizar o arquivo FXML em '/com/template/main.fxml'. Verifique a pasta resources.");
        }

        Parent root = FXMLLoader.load(fxmlLocation);
        primaryStage.setTitle("Sistema de Cadastro de Alunos");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}