package com.mycompany.tallergrafos.ejercicio1;

import java.util.*;

public class Kruskal {

    static class Subconjunto {
        int padre, rango;
    }

    private static int find(Subconjunto[] subconjuntos, int i) {
        if (subconjuntos[i].padre != i) {
            subconjuntos[i].padre = find(subconjuntos, subconjuntos[i].padre);
        }
        return subconjuntos[i].padre;
    }

    private static void union(Subconjunto[] subconjuntos, int x, int y) {
        int raizX = find(subconjuntos, x);
        int raizY = find(subconjuntos, y);

        if (subconjuntos[raizX].rango < subconjuntos[raizY].rango) {
            subconjuntos[raizX].padre = raizY;
        } else if (subconjuntos[raizX].rango > subconjuntos[raizY].rango) {
            subconjuntos[raizY].padre = raizX;
        } else {
            subconjuntos[raizY].padre = raizX;
            subconjuntos[raizX].rango++;
        }
    }

    public static void ejecutar(Grafo grafo) {
        List<Grafo.Arista> resultado = new ArrayList<>();
        List<Grafo.Arista> descartadas = new ArrayList<>();

        grafo.aristas.sort(Comparator.comparingInt(a -> a.peso));

        Subconjunto[] subconjuntos = new Subconjunto[grafo.V];
        for (int v = 0; v < grafo.V; v++) {
            subconjuntos[v] = new Subconjunto();
            subconjuntos[v].padre = v;
            subconjuntos[v].rango = 0;
        }

        for (Grafo.Arista arista : grafo.aristas) {
            int x = find(subconjuntos, arista.origen);
            int y = find(subconjuntos, arista.destino);

            if (x != y) {
                resultado.add(arista);
                union(subconjuntos, x, y);
            } else {
                descartadas.add(arista);
            }
        }

        int costoTotal = 0;
        System.out.println("Aristas seleccionadas (Kruskal):");
        for (Grafo.Arista arista : resultado) {
            System.out.println(arista.origen + " - " + arista.destino + " (peso: " + arista.peso + ")");
            costoTotal += arista.peso;
        }

        System.out.println("Costo total del MST con Kruskal = " + costoTotal);
        System.out.println("Número de aristas descartadas por ciclo = " + descartadas.size());
    }
}
