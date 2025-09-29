package com.mycompany.tallergrafos.ejercicio3;

import java.util.*;

public class Grafo {
    int V; // número de vértices
    List<Arista> aristas;

    public Grafo(int V) {
        this.V = V;
        aristas = new ArrayList<>();
    }

    // Método para agregar aristas
    public void agregarArista(int origen, int destino, int peso) {
        aristas.add(new Arista(origen, destino, peso));
    }

    // Clase interna para representar una arista
    static class Arista {
        int origen, destino, peso;

        public Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
    }
}
