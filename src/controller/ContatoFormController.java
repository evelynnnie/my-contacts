package controller;

import exceptions.ContatoException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Contato;
import model.ContatoComercial;

public class ContatoFormController {

    @FXML
    private TextField campoNome;

    @FXML
    private TextField campoTelefone;

    @FXML
    private TextField campoEmail;

    @FXML
    private CheckBox checkComercial;

    @FXML
    private Label labelEmpresa;

    @FXML
    private TextField campoEmpresa;

    private Contato contato;

    private boolean salvo = false;

    @FXML
    public void initialize() {
        toggleComercial();
    }

    public void setContato(Contato contato) {

        this.contato = contato;

        if (contato != null) {

            campoNome.setText(contato.getNome());
            campoTelefone.setText(contato.getTelefone());
            campoEmail.setText(contato.getEmail());

            if (contato instanceof ContatoComercial comercial) {
                checkComercial.setSelected(true);
                campoEmpresa.setText(comercial.getEmpresa());
            } else {
                checkComercial.setSelected(false);
                campoEmpresa.setText("");
            }
        } else {
            checkComercial.setSelected(false);
            campoEmpresa.setText("");
        }

        toggleComercial();
    }

    @FXML
    private void toggleComercial() {
        boolean eComercial = checkComercial.isSelected();
        labelEmpresa.setVisible(eComercial);
        campoEmpresa.setVisible(eComercial);
        
        if (!eComercial) {
            campoEmpresa.clear();
        }
    }

    public boolean isSalvo() {
        return salvo;
    }

    @FXML
    private void salvar() {

        String nome = campoNome.getText().trim();
        String telefone = campoTelefone.getText().trim();
        String email = campoEmail.getText().trim();
        String empresa = campoEmpresa.getText().trim();

        if (nome.isEmpty()) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Validação");
            alerta.setHeaderText(null);
            alerta.setContentText("Informe o nome do contato.");
            alerta.showAndWait();

            return;
        }

        int idAtual = (contato != null) ? contato.getId() : 0;

        if (checkComercial.isSelected()) {
            contato = new ContatoComercial(
                    idAtual,
                    nome,
                    telefone,
                    email,
                    empresa
            );
        } else {
            contato = new Contato(
                    idAtual,
                    nome,
                    telefone,
                    email
            );
        }

        try {

            // Roda as validações do modelo e do e-mail
            contato.validar();

        } catch (ContatoException erro) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Validação");
            alerta.setHeaderText(null);
            alerta.setContentText(erro.getMessage());
            alerta.showAndWait();

            return;
        }

        salvo = true;

        fecharJanela();
    }

    @FXML
    private void cancelar() {

        salvo = false;

        fecharJanela();
    }

    private void fecharJanela() {

        Stage stage = (Stage) campoNome
                .getScene()
                .getWindow();

        stage.close();
    }

    public Contato getContato() {
        return contato;
    }
}