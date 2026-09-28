package com.template.controller;

import com.template.model.AlunosDTO;
import com.template.service.AlunoService;
import com.template.validator.IAlunoValidador;
import com.template.util.DialogUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private TextField txtId;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private TextField txtEndereco;
    @FXML private TextField txtTelefone;
    @FXML private ComboBox<String> cbCidade;
    @FXML private RadioButton rbDiurno;
    @FXML private RadioButton rbNoturno;
    @FXML private ToggleGroup tgTurno;

    @FXML private Button btnSalvar;
    @FXML private Button btnExcluir;
    @FXML private Button btnLimpar;

    @FXML private TableView<AlunosDTO> tblAlunos;
    @FXML private TableColumn<AlunosDTO, Integer> colId;
    @FXML private TableColumn<AlunosDTO, String> colNome;
    @FXML private TableColumn<AlunosDTO, String> colEmail;
    @FXML private TableColumn<AlunosDTO, String> colEndereco;
    @FXML private TableColumn<AlunosDTO, String> colTelefone;
    @FXML private TableColumn<AlunosDTO, String> colCidade;
    @FXML private TableColumn<AlunosDTO, String> colTurno;

    @FXML private Label lblTotalDiurno;
    @FXML private Label lblTotalNoturno;
    @FXML private Label lblTotalGeral;

    // Dependências abstraídas por Interfaces (Inversão de Dependência - DIP)
    private final AlunoService alunoService;
    private final IAlunoValidador alunoValidador;
    private final ObservableList<AlunosDTO> alunosList = FXCollections.observableArrayList();

    // Injeção de Dependência recebida via Construtor (Requisito 6)
    public MainController(AlunoService alunoService, IAlunoValidador alunoValidador) {
        this.alunoService = alunoService;
        this.alunoValidador = alunoValidador;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarTabela();
        configurarCidades();
        carregarAlunos();

        tblAlunos.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> selecionarAluno(newSelection)
        );
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colCidade.setCellValueFactory(new PropertyValueFactory<>("cidade"));
        colTurno.setCellValueFactory(new PropertyValueFactory<>("turno"));

        tblAlunos.setItems(alunosList);
    }

    private void configurarCidades() {
        cbCidade.setItems(FXCollections.observableArrayList("Bauru", "Agudos", "Jaú", "Pirajuí", "Lins", "Lençóis Pta", "Piratininga", "Marília"));
    }

    private void carregarAlunos() {
        alunosList.clear();
        try {
            List<AlunosDTO> lista = alunoService.listarTodos();
            if (lista != null) {
                alunosList.addAll(lista);
            }
        } catch (Exception e) {
            DialogUtil.exibirAlerta("Erro", "Erro ao carregar dados do banco: " + e.getMessage());
        }
        atualizarTotais();
    }

    @FXML
    public void btnSalvarOnAction() {
        try {
            AlunosDTO aluno = new AlunosDTO();

            if (txtId.getText() != null && !txtId.getText().trim().isEmpty() && !txtId.getText().contains("Gerado")) {
                try {
                    aluno.setId(Integer.parseInt(txtId.getText().trim()));
                } catch (NumberFormatException ignored) {}
            }

            aluno.setNome(txtNome.getText());
            aluno.setEmail(txtEmail.getText());
            aluno.setEndereco(txtEndereco.getText());
            aluno.setTelefone(txtTelefone.getText());
            aluno.setCidade(cbCidade.getValue());
            aluno.setTurno(rbDiurno.isSelected() ? "Diurno" : "Noturno");

            // Utiliza a interface IAlunoValidador para validar
            alunoValidador.validar(aluno);

            // Grava via serviço
            alunoService.salvar(aluno);

            carregarAlunos();
            btnLimparOnAction();
            DialogUtil.exibirInformacao("Sucesso", "Dados salvos com sucesso!");

        } catch (IllegalArgumentException e) {
            DialogUtil.exibirAlerta("Validação", e.getMessage());
        } catch (SQLException e) {
            DialogUtil.exibirAlerta("Erro de Banco de Dados", "Não foi possível salvar os dados: " + e.getMessage());
        } catch (Exception e) {
            DialogUtil.exibirAlerta("Erro", "Ocorreu um erro inesperado: " + e.getMessage());
        }
    }

    @FXML
    public void btnExcluirOnAction() {
        AlunosDTO selecionado = tblAlunos.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            DialogUtil.exibirAlerta("Aviso", "Selecione um aluno na tabela para excluir.");
            return;
        }

        try {
            alunoService.excluir(selecionado.getId());
            carregarAlunos();
            btnLimparOnAction();
            DialogUtil.exibirInformacao("Sucesso", "Aluno excluído com sucesso!");
        } catch (Exception e) {
            DialogUtil.exibirAlerta("Erro", "Erro ao excluir aluno: " + e.getMessage());
        }
    }

    @FXML
    public void btnLimparOnAction() {
        txtId.clear();
        txtNome.clear();
        txtEmail.clear();
        txtEndereco.clear();
        txtTelefone.clear();
        cbCidade.setValue(null);
        rbDiurno.setSelected(true);
        tblAlunos.getSelectionModel().clearSelection();
    }

    private void selecionarAluno(AlunosDTO aluno) {
        if (aluno != null) {
            txtId.setText(String.valueOf(aluno.getId()));
            txtNome.setText(aluno.getNome());
            txtEmail.setText(aluno.getEmail());
            txtEndereco.setText(aluno.getEndereco());
            txtTelefone.setText(aluno.getTelefone());
            cbCidade.setValue(aluno.getCidade());

            if ("Noturno".equalsIgnoreCase(aluno.getTurno())) {
                rbNoturno.setSelected(true);
            } else {
                rbDiurno.setSelected(true);
            }
        }
    }

    private void atualizarTotais() {
        long totalDiurno = alunosList.stream().filter(a -> "Diurno".equalsIgnoreCase(a.getTurno())).count();
        long totalNoturno = alunosList.stream().filter(a -> "Noturno".equalsIgnoreCase(a.getTurno())).count();
        long totalGeral = alunosList.size();

        lblTotalDiurno.setText("Total Alunos Diurno: " + totalDiurno);
        lblTotalNoturno.setText("Total Alunos Noturno: " + totalNoturno);
        lblTotalGeral.setText("Total de Alunos Cadastrados: " + totalGeral);
    }
}