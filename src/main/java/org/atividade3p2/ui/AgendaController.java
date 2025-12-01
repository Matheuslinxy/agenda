package org.atividade3p2.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.atividade3p2.dao.ContatoDAO;
import org.atividade3p2.model.Contato;

public class AgendaController {


    @FXML private TextField campoId;


    @FXML private TextField campoNome;
    @FXML private TextField campoTelefone;
    @FXML private TextField campoEmail;


    @FXML private TableView<Contato> tabelaContatos;
    @FXML private TableColumn<Contato, Integer> colId;
    @FXML private TableColumn<Contato, String> colNome;
    @FXML private TableColumn<Contato, String> colTelefone;
    @FXML private TableColumn<Contato, String> colEmail;


    @FXML private Button btnAdicionar;
    @FXML private Button btnEditar;
    @FXML private Button btnExcluir;


    private ContatoDAO dao = new ContatoDAO();
    private ObservableList<Contato> lista = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        colNome.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colTelefone.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTelefone()));
        colEmail.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEmail()));


        lista.addAll(dao.listarContatos());
        tabelaContatos.setItems(lista);


        tabelaContatos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                campoId.setText(String.valueOf(newVal.getId()));
                campoNome.setText(newVal.getNome());
                campoTelefone.setText(newVal.getTelefone());
                campoEmail.setText(newVal.getEmail());
            }
        });
    }

    @FXML
    private void onAdicionar() {
        int novoId = dao.gerarNovoId();
        Contato c = new Contato(novoId, campoNome.getText(), campoTelefone.getText(), campoEmail.getText());

        dao.salvarContato(c);
        lista.add(c);
        limparCampos();
    }

    @FXML
    private void onEditar() {
        Contato selecionado = tabelaContatos.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        selecionado.setNome(campoNome.getText());
        selecionado.setTelefone(campoTelefone.getText());
        selecionado.setEmail(campoEmail.getText());

        dao.atualizarContato(selecionado);
        tabelaContatos.refresh();
        limparCampos();
    }

    @FXML
    private void onExcluir() {
        Contato selecionado = tabelaContatos.getSelectionModel().getSelectedItem();
        if (selecionado == null) return;

        dao.excluirContato(selecionado.getId());
        lista.remove(selecionado);
        limparCampos();
    }

    private void limparCampos() {
        campoId.clear();
        campoNome.clear();
        campoTelefone.clear();
        campoEmail.clear();
    }
}
