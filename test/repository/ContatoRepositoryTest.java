package repository;

import database.Conexao;
import java.sql.Connection;
import java.sql.Statement;
import java.util.List;
import model.Contato;
import model.ContatoComercial;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ContatoRepositoryTest {

    private ContatoRepository repository;

    @Before
    public void setUp() throws Exception {
        Connection conexao = Conexao.conectarTeste();
        
        try (Statement stmt = conexao.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS contatos;");
            stmt.execute("""
                CREATE TABLE contatos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL,
                    telefone TEXT NOT NULL,
                    email TEXT NOT NULL,
                    empresa TEXT
                );
            """);
        }

        repository = new ContatoRepository(conexao);
    }

    @Test
    public void deveSalvarContato() throws Exception {
        // Passa 0 ou construtor sem ID para o AUTOINCREMENT do SQLite gerar o ID
        Contato contato = new Contato("Ana Silva", "85999998888", "ana@email.com");
        repository.salvar(contato);

        List<Contato> contatos = repository.listar();
        assertEquals(1, contatos.size());
        assertEquals("Ana Silva", contatos.get(0).getNome());
    }

    @Test
    public void deveSalvarContatoComercial() throws Exception {
        ContatoComercial comercial = new ContatoComercial("Carlos Souza", "85988887777", "carlos@empresa.com", "Tech Solutions");
        repository.salvar(comercial);

        List<Contato> contatos = repository.listar();
        assertEquals(1, contatos.size());
        assertTrue(contatos.get(0) instanceof ContatoComercial);
    }

    @Test
    public void deveAtualizarContato() throws Exception {
        Contato contato = new Contato("Maria Lima", "85977776666", "maria@email.com");
        repository.salvar(contato);

        List<Contato> lista = repository.listar();
        Contato salvo = lista.get(0);
        salvo.setNome("Maria Lima Editada");

        repository.atualizar(salvo);

        List<Contato> listaAtualizada = repository.listar();
        assertEquals("Maria Lima Editada", listaAtualizada.get(0).getNome());
    }

    @Test
    public void deveExcluirContato() throws Exception {
        Contato contato = new Contato("João Pedro", "85966665555", "joao@email.com");
        repository.salvar(contato);

        List<Contato> lista = repository.listar();
        int idSalvo = lista.get(0).getId();

        repository.excluir(idSalvo);

        List<Contato> listaAposExclusao = repository.listar();
        assertEquals(0, listaAposExclusao.size());
    }
}