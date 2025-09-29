package com.mycompany.tallergrafos.ejercicio8;

import java.util.*;

public class RedComputadoras {
    int V;
    List<List<Integer>> adj;

    public RedComputadoras(int V) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // 1. Agregar conexión entre dos nodos (no dirigido)
    public void agregarConexion(int origen, int destino) {
        adj.get(origen).add(destino);
        adj.get(destino).add(origen);
    }

    // 2. Verificar si hay comunicación (usando BFS)
    public boolean puedeComunicarse(int origen, int destino) {
        boolean[] visitado = new boolean[V];
        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) return true;

            for (int vecino : adj.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return false;
    }

    // 3. Camino más corto en número de saltos (BFS)
    public void caminoMasCorto(int origen, int destino) {
        boolean[] visitado = new boolean[V];
        int[] padre = new int[V];
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            for (int vecino : adj.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    padre[vecino] = actual;
                    cola.add(vecino);
                    if (vecino == destino) {
                        mostrarCamino(padre, origen, destino);
                        return;
                    }
                }
            }
        }
        System.out.println("No existe un camino entre " + origen + " y " + destino);
    }

    private void mostrarCamino(int[] padre, int origen, int destino) {
        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        while (actual != -1) {
            camino.add(actual);
            actual = padre[actual];
        }
        Collections.reverse(camino);
        System.out.print("Camino más corto: ");
        for (int nodo : camino) {
            System.out.print(nodo + " ");
        }
        System.out.println();
    }
}
    