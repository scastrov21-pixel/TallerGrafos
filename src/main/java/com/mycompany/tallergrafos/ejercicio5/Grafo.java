package com.mycompany.tallergrafos.ejercicio5;

import java.util.*;

public class Grafo {
    int V;
    List<List<Arista>> adj;

    public Grafo(int V) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Grafo dirigido
    public void agregarArista(int origen, int destino, int peso) {
        adj.get(origen).add(new Arista(destino, peso));
    }

    static class Arista {
        int destino, peso;
        public Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }
}
