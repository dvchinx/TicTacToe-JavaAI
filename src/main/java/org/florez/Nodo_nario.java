package org.florez;

import java.util.ArrayList;

public class Nodo_nario {

    public Tablero valor;
    public ArrayList<Nodo_nario> hijos;

    public Nodo_nario(Tablero valor) {
        this.valor = valor;
        this.hijos = new ArrayList<Nodo_nario>();
    }

    public void agregarHijo(Nodo_nario hijo) {
        this.hijos.add(hijo);
    }


}
