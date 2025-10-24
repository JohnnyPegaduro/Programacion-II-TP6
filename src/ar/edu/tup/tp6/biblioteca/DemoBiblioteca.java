package ar.edu.tup.tp6.biblioteca;

public class DemoBiblioteca {
    public static void run() {
        System.out.println("\n===== TP6 - Ejercicio 2: Biblioteca =====");

        Autor a1 = new Autor("A1", "Julio Cortazar", "Argentina");
        Autor a2 = new Autor("A2", "Isabel Allende", "Chile");
        Autor a3 = new Autor("A3", "Gabriel Garcia Marquez", "Colombia");

        Biblioteca b = new Biblioteca("Biblioteca Central");

        // Agregar 5 libros
        b.agregarLibro("ISBN-001", "Rayuela", 1963, a1);
        b.agregarLibro("ISBN-002", "Bestiario", 1951, a1);
        b.agregarLibro("ISBN-003", "La casa de los espiritus", 1982, a2);
        b.agregarLibro("ISBN-004", "Cien anios de soledad", 1967, a3);
        b.agregarLibro("ISBN-005", "El coronel no tiene quien le escriba", 1961, a3);

        // Listar todos los libros
        System.out.println("\n-- Listado de libros --");
        b.listarLibros();

        // Buscar libro por ISBN
        System.out.println("\n-- Buscar por ISBN 'ISBN-003' --");
        System.out.println(b.buscarLibroPorIsbn("ISBN-003"));

        // Filtrar por ano
        System.out.println("\n-- Libros del ano 1967 --");
        for (Libro l : b.filtrarLibrosPorAnio(1967)) {
            System.out.println(l);
        }

        // Eliminar por ISBN
        System.out.println("\n-- Eliminar 'ISBN-002' y listar --");
        b.eliminarLibro("ISBN-002");
        b.listarLibros();

        // Cantidad total
        System.out.println("\n-- Cantidad total de libros --");
        System.out.println(b.obtenerCantidadLibros());

        // Autores disponibles
        System.out.println("\n-- Autores disponibles --");
        b.mostrarAutoresDisponibles();
    }
}
