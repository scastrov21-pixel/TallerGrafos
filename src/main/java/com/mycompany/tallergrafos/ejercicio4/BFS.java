package com.mycompany.tallergrafos.ejercicio4;

import java.util.*;

public class BFS {

    public static void caminoMasCorto(Grafo grafo, int origen, int destino) {
        boolean[] visitado = new boolean[grafo.V];
        int[] padre = new int[grafo.V];
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            for (int vecino : grafo.adj.get(actual)) {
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
        System.out.println("No existe camino entre " + origen + " y " + destino);
    }

    private static void mostrarCamino(int[] padre, int origen, int destino) {
        List<Integer> camino = new ArrayList<>();
        int actual = destino;

        while (actual != -1) {
            camino.add(actual);
            actual = padre[actual];
        }

        Collections.reverse(camino);
        System.out.print("Camino más corto → ");
        for (int nodo : camino) {
            System.out.print(nodo + " ");
        }
        System.out.println();
    }
}
