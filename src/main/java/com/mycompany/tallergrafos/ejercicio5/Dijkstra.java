package com.mycompany.tallergrafos.ejercicio5;

import java.util.*;

public class Dijkstra {

    public static void ejecutar(Grafo grafo, int origen) {
        int[] dist = new int[grafo.V];
        int[] padre = new int[grafo.V];
        boolean[] visitado = new boolean[grafo.V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(padre, -1);
        dist[origen] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{origen, 0});

        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int u = actual[0];
            if (visitado[u]) continue;
            visitado[u] = true;

            for (Grafo.Arista arista : grafo.adj.get(u)) {
                int v = arista.destino;
                int peso = arista.peso;

                if (dist[u] + peso < dist[v]) {
                    dist[v] = dist[u] + peso;
                    padre[v] = u;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        // Mostrar resultados
        System.out.println("\n--- Algoritmo de Dijkstra desde " + origen + " ---");
        for (int i = 0; i < grafo.V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Distancia a " + i + ": Infinito (no alcanzable)");
            } else {
                System.out.print("Distancia a " + i + ": " + dist[i] + " | Camino: ");
                mostrarCamino(padre, i);
                System.out.println();
            }
        }
    }

    private static void mostrarCamino(int[] padre, int destino) {
        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        while (actual != -1) {
            camino.add(actual);
            actual = padre[actual];
        }
        Collections.reverse(camino);
        for (int nodo : camino) {
            System.out.print(nodo + " ");
        }
    }
}
