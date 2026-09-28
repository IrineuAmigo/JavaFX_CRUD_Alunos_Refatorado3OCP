package com.template.main;

import com.template.controller.MainController;
import com.template.dao.AlunosDAO;
import com.template.service.AlunoService;
import com.template.service.AlunoServiceImpl;
import com.template.validator.AlunoValidatorComposite;
import com.template.validator.IAlunoValidador;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

/**
 * Configuração e inicialização da aplicação JavaFX (Bootstrapper/Main).
 * Utiliza a Fábrica de Controladores (setControllerFactory) para injetar as dependências no MainController.
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // 1. Instanciação das dependências concretas fora do Controller
        AlunosDAO alunosDAO = new AlunosDAO();
        IAlunoValidador alunoValidador = new AlunoValidatorComposite();
        AlunoService alunoService = new AlunoServiceImpl(alunosDAO, alunoValidador);

        // 2. Configuração do FXMLLoader
        FXMLLoader loader = new FXMLLoader();
        URL fxmlLocation = getClass().getResource("/com/template/main.fxml");

        if (fxmlLocation == null) {
            throw new IllegalStateException("Não foi possível localizar o arquivo FXML em '/com/template/main.fxml'. Verifique a pasta resources.");
        }

        loader.setLocation(fxmlLocation);

        // 3. Fábrica de Controladores (Controller Factory) - Injeção de Dependência no Controller
        loader.setControllerFactory(controllerClass -> {
            if (controllerClass == MainController.class) {
                return new MainController(alunoService, alunoValidador);
            }
            try {
                return controllerClass.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException("Erro ao instanciar controller via fábrica: " + e.getMessage(), e);
            }
        });

        Parent root = loader.load();
        primaryStage.setTitle("Notre Vie - Sistema de Cadastro de Alunos");
        primaryStage.setScene(new Scene(root, 850, 680));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
