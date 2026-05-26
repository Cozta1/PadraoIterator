package test.java;

import main.java.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelatorioCardapioTest {

    @Test
    void deveContarHamburgueresDisponiveis() {
        Cardapio cardapio = new Cardapio(
                new Hamburguer("X-Bacon", true),
                new Hamburguer("X-Salada", true),
                new Hamburguer("X-Tudo", false),
                new Hamburguer("Cheeseburger", true)
        );

        assertEquals(3, RelatorioCardapio.contarHamburgueresDisponiveis(cardapio));
    }

    @Test
    void deveContarTotalHamburgueres() {
        Cardapio cardapio = new Cardapio(
                new Hamburguer("X-Bacon", true),
                new Hamburguer("X-Salada", true),
                new Hamburguer("X-Tudo", false),
                new Hamburguer("Cheeseburger", true)
        );

        assertEquals(4, RelatorioCardapio.contarTotalHamburgueres(cardapio));
    }

}