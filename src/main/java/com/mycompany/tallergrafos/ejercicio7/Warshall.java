package com.mycompany.tallergrafos.ejercicio7;

public class Warshall {

    public static void ejecutar(int[][] grafo) {
        int V = grafo.length;
        int[][] alcanzabilidad = new int[V][V];

        // Inicializar con la matriz de adyacencia
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                alcanzabilidad[i][j] = grafo[i][j];
            }
        }

        // Algoritmo de Warshall
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    alcanzabilidad[i][j] = (alcanzabilidad[i][j] != 0 ||
                                            (alcanzabilidad[i][k] != 0 && alcanzabilidad[k][j] != 0)) ? 1 : 0;
                }
            }
        }

        // Mostrar la matriz de alcanzabilidad
        System.out.println("\n--- Matriz de alcanzabilidad (Warshall) ---");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(alcanzabilidad[i][j] + " ");
            }
            System.out.println();
        }

        // Verificar si es fuertemente conexo
        boolean fuertementeConexo = true;
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i != j && alcanzabilidad[i][j] == 0) {
                    fuertementeConexo = false;
                    break;
                }
            }
        }

        if (fuertementeConexo) {
            System.out.println("\nEl grafo es FUERTEMENTE CONEXO");
        } else {
            System.out.println("\nEl grafo NO es fuertemente conexo");
        }
    }
}
