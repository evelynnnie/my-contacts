package model;

import exceptions.ContatoException;
import utils.ValidadorEmail;

public class Contato {
    private int id;
    private String nome;
    private String telefone;
    private String email;

    public Contato(int id, String nome, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public void validar() throws ContatoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new ContatoException("O nome do contato é obrigatório.");
        }
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new ContatoException("O telefone do contato é obrigatório.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new ContatoException("O e-mail do contato é obrigatório.");
        }
        if (!ValidadorEmail.validar(email)) {
            throw new ContatoException("O e-mail informado é inválido.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + "\nNome: " + nome
                + "\nTelefone: " + telefone
                + "\nE-mail: " + email;
    }
}