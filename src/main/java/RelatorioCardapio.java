package main.java;

import java.util.Iterator;

public class RelatorioCardapio {

    public static Integer contarHamburgueresDisponiveis(Cardapio cardapio) {
        int quantidade = 0;
        for (Hamburguer hamburguer : cardapio) {
            if (hamburguer.isDisponivel()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static Integer contarTotalHamburgueres(Cardapio cardapio) {
        int quantidade = 0;
        for (Iterator h = cardapio.iterator(); h.hasNext(); ) {
            quantidade++;
            h.next();
        }
        return quantidade;
    }

}