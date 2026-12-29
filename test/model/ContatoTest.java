package model;

import org.junit.Test;

import static org.junit.Assert.*;

public class ContatoTest {

    @Test
    public void deveCriarContato() {

        Contato contato = new Contato(
                1,
                "Ana Silva",
                "85999998888",
                "ana@email.com"
        );

        assertEquals(
                1,
                contato.getId()
        );

        assertEquals(
                "Ana Silva",
                contato.getNome()
        );

        assertEquals(
                "85999998888",
                contato.getTelefone()
        );

        assertEquals(
                "ana@email.com",
                contato.getEmail()
        );
    }

    @Test
    public void deveAlterarDadosDoContato() {

        Contato contato = new Contato(
                1,
                "Ana Silva",
                "85999998888",
                "ana@email.com"
        );

        contato.setNome(
                "Ana Paula Silva"
        );

        contato.setTelefone(
                "85988887777"
        );

        contato.setEmail(
                "anapaula@email.com"
        );

        assertEquals(
                "Ana Paula Silva",
                contato.getNome()
        );

        assertEquals(
                "85988887777",
                contato.getTelefone()
        );

        assertEquals(
                "anapaula@email.com",
                contato.getEmail()
        );
    }

    @Test
    public void deveAlterarIdDoContato() {

        Contato contato = new Contato(
                1,
                "Ana Silva",
                "85999998888",
                "ana@email.com"
        );

        contato.setId(10);

        assertEquals(
                10,
                contato.getId()
        );
    }

    @Test
    public void deveRepresentarContatoComoTexto() {

        Contato contato = new Contato(
                1,
                "Ana Silva",
                "85999998888",
                "ana@email.com"
        );

        String resultado = contato.toString();

        assertTrue(
                resultado.contains("Ana Silva")
        );

        assertTrue(
                resultado.contains("85999998888")
        );

        assertTrue(
                resultado.contains("ana@email.com")
        );
    }

    @Test
    public void deveCriarEModelarContatoComercial() {

        ContatoComercial comercial = new ContatoComercial(
                2,
                "Carlos Souza",
                "85977776666",
                "carlos@empresa.com",
                "Tech Solutions"
        );

        assertEquals(
                "Tech Solutions",
                comercial.getEmpresa()
        );

        assertTrue(
                comercial.toString().contains("Tech Solutions")
        );
    }

    @Test
    public void deveValidarFormatoDeEmailInvalido() {

        String emailInvalido = "email_sem_arrouba.com";

        assertFalse(
                utils.ValidadorEmail.validar(emailInvalido)
        );
    }

    @Test
    public void deveValidarFormatoDeEmailValido() {

        String emailValido = "contato@dominio.com";

        assertTrue(
                utils.ValidadorEmail.validar(emailValido)
        );
    }
}