package com.mycompany.tallergrafos.ejercicio4;

import java.util.*;

public class Grafo {
    int V;
    List<List<Integer>> adj;

    public Grafo(int V) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Grafo no dirigido
    public void agregarArista(int origen, int destino) {
        adj.get(origen).add(destino);
        adj.get(destino).add(origen);
    }
}
