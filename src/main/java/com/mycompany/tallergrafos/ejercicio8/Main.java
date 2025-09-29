package com.mycompany.tallergrafos.ejercicio8;

public class Main {
    public static void main(String[] args) {
        RedComputadoras red = new RedComputadoras(6);

        // Crear algunas conexiones
        red.agregarConexion(0, 1);
        red.agregarConexion(0, 2);
        red.agregarConexion(1, 3);
        red.agregarConexion(2, 3);
        red.agregarConexion(3, 4);
        red.agregarConexion(4, 5);

        // 1. Probar comunicación
        int origen = 0, destino = 5;
        System.out.println("¿Puede comunicarse " + origen + " con " + destino + "? " +
                (red.puedeComunicarse(origen, destino) ? "Sí" : "No"));

        // 2. Camino más corto
        red.caminoMasCorto(origen, destino);
    }
}
