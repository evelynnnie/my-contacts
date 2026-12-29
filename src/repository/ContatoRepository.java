package repository;

import database.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Contato;
import model.ContatoComercial;

public class ContatoRepository {

    private final Connection conexao;

    public ContatoRepository() {
        try {
            this.conexao = Conexao.conectar();
        } catch (SQLException erro) {
            throw new RuntimeException(
                    "Erro ao conectar ao banco de dados.",
                    erro
            );
        }
    }

    public ContatoRepository(Connection conexao) {
        this.conexao = conexao;
    }

    public void salvar(Contato contato) throws SQLException {

        boolean autoIncrement = (contato.getId() <= 0);

        String sql;
        if (autoIncrement) {
            sql = """
                    INSERT INTO contatos (nome, telefone, email, empresa)
                    VALUES (?, ?, ?, ?)
                    """;
        } else {
            sql = """
                    INSERT INTO contatos (id, nome, telefone, email, empresa)
                    VALUES (?, ?, ?, ?, ?)
                    """;
        }

        try (PreparedStatement comando = autoIncrement
                ? conexao.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)
                : conexao.prepareStatement(sql)) {

            if (autoIncrement) {
                comando.setString(1, contato.getNome());
                comando.setString(2, contato.getTelefone());
                comando.setString(3, contato.getEmail());

                if (contato instanceof ContatoComercial comercial) {
                    comando.setString(4, comercial.getEmpresa());
                } else {
                    comando.setString(4, null);
                }
            } else {
                comando.setInt(1, contato.getId());
                comando.setString(2, contato.getNome());
                comando.setString(3, contato.getTelefone());
                comando.setString(4, contato.getEmail());

                if (contato instanceof ContatoComercial comercial) {
                    comando.setString(5, comercial.getEmpresa());
                } else {
                    comando.setString(5, null);
                }
            }

            comando.executeUpdate();

            if (autoIncrement) {
                try (ResultSet chaves = comando.getGeneratedKeys()) {
                    if (chaves.next()) {
                        contato.setId(chaves.getInt(1));
                    }
                }
            }
        }
    }

    public ArrayList<Contato> listar() throws SQLException {

        ArrayList<Contato> contatos = new ArrayList<>();

        String sql = """
                SELECT id, nome, telefone, email, empresa
                FROM contatos
                """;

        try (PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");
                String telefone = resultado.getString("telefone");
                String email = resultado.getString("email");
                String empresa = resultado.getString("empresa");

                Contato contato;
                if (empresa != null && !empresa.isBlank()) {
                    contato = new ContatoComercial(id, nome, telefone, email, empresa);
                } else {
                    contato = new Contato(id, nome, telefone, email);
                }

                contatos.add(contato);
            }
        }

        return contatos;
    }

    public void atualizar(Contato contato) throws SQLException {

        String sql = """
                UPDATE contatos
                SET nome = ?,
                    telefone = ?,
                    email = ?,
                    empresa = ?
                WHERE id = ?
                """;

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, contato.getNome());
            comando.setString(2, contato.getTelefone());
            comando.setString(3, contato.getEmail());

            if (contato instanceof ContatoComercial comercial) {
                comando.setString(4, comercial.getEmpresa());
            } else {
                comando.setString(4, null);
            }

            comando.setInt(5, contato.getId());

            comando.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM contatos WHERE id = ?";

        try (PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            comando.executeUpdate();
        }
    }

    public void salvarComTransacao(ArrayList<Contato> contatos) throws SQLException {
        boolean autoCommitOriginal = conexao.getAutoCommit();
        conexao.setAutoCommit(false);
        try {
            for (Contato contato : contatos) {
                salvar(contato);
            }
            conexao.commit();
        } catch (SQLException erro) {
            conexao.rollback();
            throw erro;
        } finally {
            conexao.setAutoCommit(autoCommitOriginal);
        }
    }
}