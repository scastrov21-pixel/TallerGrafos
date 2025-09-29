package com.mycompany.tallergrafos.ejercicio2;

import java.util.*;

public class Prim {

    public static void ejecutar(grafo grafo, int inicio) {
        boolean[] visitado = new boolean[grafo.V];
        int[] minEdge = new int[grafo.V];
        int[] padre = new int[grafo.V];

        Arrays.fill(minEdge, Integer.MAX_VALUE);
        Arrays.fill(padre, -1);

        minEdge[inicio] = 0;

        for (int i = 0; i < grafo.V - 1; i++) {
            int u = minKey(minEdge, visitado);
            visitado[u] = true;

            for (grafo.Arista arista : grafo.aristas) {
                if (arista.origen == u || arista.destino == u) {
                    int v = (arista.origen == u) ? arista.destino : arista.origen;
                    if (!visitado[v] && arista.peso < minEdge[v]) {
                        minEdge[v] = arista.peso;
                        padre[v] = u;
                    }
                }
            }
        }

        int costoTotal = 0;
        System.out.println("\n--- Algoritmo de Prim (inicio en " + inicio + ") ---");
        for (int i = 0; i < grafo.V; i++) {
            if (padre[i] != -1) {
                int peso = obtenerPeso(grafo, i, padre[i]);
                System.out.println("Seleccionada: " + padre[i] + " - " + i + " (peso: " + peso + ")");
                costoTotal += peso;
            }
        }
        System.out.println("Costo total del MST con Prim = " + costoTotal);
    }

    private static int minKey(int[] key, boolean[] visitado) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < key.length; v++) {
            if (!visitado[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    private static int obtenerPeso(grafo grafo, int u, int v) {
        for (grafo.Arista arista : grafo.aristas) {
            if ((arista.origen == u && arista.destino == v) ||
                (arista.origen == v && arista.destino == u)) {
                return arista.peso;
            }
        }
        return 0;
    }
}
