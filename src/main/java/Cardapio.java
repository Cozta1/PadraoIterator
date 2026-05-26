package main.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Cardapio implements Iterable<Hamburguer> {

    private List<Hamburguer> hamburgueres = new ArrayList<Hamburguer>();

    public Cardapio(Hamburguer... hamburgueres) {
        this.hamburgueres = Arrays.asList(hamburgueres);
    }

    @Override
    public Iterator<Hamburguer> iterator() {
        return hamburgueres.iterator();
    }

}