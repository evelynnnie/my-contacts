package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import javafx.stage.Modality;
import javafx.stage.Stage;

import model.Contato;
import model.ContatoComercial;
import repository.ContatoRepository;

public class ContatoController {

    @FXML
    private TableView<Contato> tabelaContatos;

    @FXML
    private TableColumn<Contato, Number> colunaId;

    @FXML
    private TableColumn<Contato, String> colunaNome;

    @FXML
    private TableColumn<Contato, String> colunaTelefone;

    @FXML
    private TableColumn<Contato, String> colunaEmail;

    @FXML
    private TableColumn<Contato, String> colunaEmpresa;

    private final ContatoRepository repository =
            new ContatoRepository();

    private final ObservableList<Contato> contatos =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        configurarTabela();

        carregarContatos();
    }

    private void configurarTabela() {

        colunaId.setCellValueFactory(
                data ->
                        new SimpleIntegerProperty(
                                data.getValue().getId()
                        )
        );

        colunaNome.setCellValueFactory(
                data ->
                        new SimpleStringProperty(
                                data.getValue().getNome()
                        )
        );

        colunaTelefone.setCellValueFactory(
                data ->
                        new SimpleStringProperty(
                                data.getValue().getTelefone()
                        )
        );

        colunaEmail.setCellValueFactory(
                data ->
                        new SimpleStringProperty(
                                data.getValue().getEmail()
                        )
        );

        colunaEmpresa.setCellValueFactory(
                data -> {
                    Contato c = data.getValue();
                    if (c instanceof ContatoComercial comercial) {
                        return new SimpleStringProperty(comercial.getEmpresa());
                    }
                    return new SimpleStringProperty("-");
                }
        );

        tabelaContatos.setItems(contatos);
    }

    @FXML
    public void carregarContatos() {

        try {

            List<Contato> lista =
                    repository.listar();

            contatos.setAll(lista);

        } catch (SQLException erro) {

            mostrarErro(
                    "Erro ao carregar contatos.",
                    erro
            );
        }
    }

    @FXML
    private void novoContato() {

        abrirFormulario(null);
    }

    @FXML
    private void editarContato() {

        Contato selecionado =
                tabelaContatos
                        .getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            mostrarAviso(
                    "Selecione um contato para editar."
            );

            return;
        }

        abrirFormulario(selecionado);
    }

    @FXML
    private void removerContato() {

        Contato selecionado =
                tabelaContatos
                        .getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            mostrarAviso(
                    "Selecione um contato para remover."
            );

            return;
        }

        Alert confirmacao =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirmacao.setTitle(
                "Remover contato"
        );

        confirmacao.setHeaderText(
                "Deseja realmente remover este contato?"
        );

        confirmacao.setContentText(
                selecionado.getNome()
        );

        if (confirmacao.showAndWait()
                .orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {

                repository.excluir(
                        selecionado.getId()
                );

                carregarContatos();

            } catch (SQLException erro) {

                mostrarErro(
                        "Erro ao remover contato.",
                        erro
                );
            }
        }
    }

    private void abrirFormulario(
            Contato contato
    ) {

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass()
                                    .getResource(
                                            "/view/ContatoForm.fxml"
                                    )
                    );

            Parent root =
                    loader.load();

            ContatoFormController controller =
                    loader.getController();

            controller.setContato(contato);

            Stage stage =
                    new Stage();

            stage.setTitle(
                    contato == null
                            ? "Novo Contato"
                            : "Editar Contato"
            );

            stage.initModality(
                    Modality.APPLICATION_MODAL
            );

            stage.setScene(
                    new Scene(root)
            );

            stage.showAndWait();

            if (controller.isSalvo()) {

                Contato contatoSalvo =
                        controller.getContato();

                try {

                    if (contato == null) {

                        repository.salvar(
                                contatoSalvo
                        );

                    } else {

                        repository.atualizar(
                                contatoSalvo
                        );
                    }

                    carregarContatos();

                } catch (SQLException erro) {

                    mostrarErro(
                            "Erro ao salvar contato.",
                            erro
                    );
                }
            }

        } catch (IOException erro) {

            mostrarErro(
                    "Erro ao abrir formulário.",
                    erro
            );
        }
    }

    private void mostrarAviso(
            String mensagem
    ) {

        Alert alerta =
                new Alert(
                        Alert.AlertType.WARNING
                );

        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }

    private void mostrarErro(
            String mensagem,
            Exception erro
    ) {

        Alert alerta =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alerta.setTitle("Erro");
        alerta.setHeaderText(mensagem);
        alerta.setContentText(
                erro.getMessage()
        );

        alerta.showAndWait();
    }
}