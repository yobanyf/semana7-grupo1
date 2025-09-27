package org.example;

import org.example.biblioteca.*;

public class Main {
    public static void main(String[] args) {
        // Crear arreglo de MaterialBiblioteca de tamaño 3
        MaterialBiblioteca[] inventario = new MaterialBiblioteca[3];

        inventario[0] = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo mágico");
        inventario[1] = new Revista("National Geographic", "Varios", 2023, 12);
        inventario[2] = new Tesis("Diseño de compiladores", "Ana Pérez", 2020, "Universidad Nacional");

        // Recorrer e invocar mostrarInfo() (polimorfismo)
        for (MaterialBiblioteca m : inventario) {
            m.mostrarInfo();
            System.out.println("---");
        }
    }
}