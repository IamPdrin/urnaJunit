package br.edu.fatecpg.tarefaJunit.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidadoresTest {
    @Test
    public void testeIsLula(){
        assertTrue(Validadores.isLula("Lula"));
        assertFalse(Validadores.isLula("bolsonaro"));
        assertFalse(Validadores.isLula(""));
    }

    @Test
    public void testeIsBolsonaro(){
        assertTrue(Validadores.isBolsonaro("Bolsonaro"));
        assertFalse(Validadores.isBolsonaro("lula"));
        assertFalse(Validadores.isBolsonaro(""));
    }

    @Test
    public void testeIsNumeroCandidatoValido(){
        assertTrue(Validadores.isNumeroCandidatoValido(22));
        assertTrue(Validadores.isNumeroCandidatoValido(13));
        assertFalse(Validadores.isNumeroCandidatoValido(0));
    }

    @Test
    public void testeIdentificarPolitico(){
        assertEquals("Lula", Validadores.identificarPolitico(13));
        assertEquals("Bolsonaro", Validadores.identificarPolitico(22));
        assertEquals("desconhecido", Validadores.identificarPolitico(33));
    }
}
