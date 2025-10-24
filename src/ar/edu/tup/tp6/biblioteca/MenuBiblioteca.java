package ar.edu.tup.tp6.biblioteca;

import ar.edu.tup.tp6.util.Input;

public class MenuBiblioteca {
    private final Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

    private void seed(){
        Autor a1 = new Autor("A1", "Julio Cortazar", "Argentina");
        Autor a2 = new Autor("A2", "Isabel Allende", "Chile");
        Autor a3 = new Autor("A3", "Gabriel Garcia Marquez", "Colombia");
        biblioteca.agregarLibro("ISBN-001", "Rayuela", 1963, a1);
        biblioteca.agregarLibro("ISBN-002", "Bestiario", 1951, a1);
        biblioteca.agregarLibro("ISBN-003", "La casa de los espiritus", 1982, a2);
        biblioteca.agregarLibro("ISBN-004", "Cien anios de soledad", 1967, a3);
        biblioteca.agregarLibro("ISBN-005", "El coronel no tiene quien le escriba", 1961, a3);
    }

    private void altaLibro(){
        String isbn = Input.leerLinea("ISBN: ");
        String titulo = Input.leerLinea("Titulo: ");
        int anio = Input.leerInt("Ano: ");
        String idAutor = Input.leerLinea("Autor ID: ");
        String nombre = Input.leerLinea("Autor nombre: ");
        String nac = Input.leerLinea("Autor nacionalidad: ");
        biblioteca.agregarLibro(isbn, titulo, anio, new Autor(idAutor, nombre, nac));
        System.out.println("Libro agregado.");
    }

    private void listar(){
        biblioteca.listarLibros();
    }

    private void buscarPorIsbn(){
        String isbn = Input.leerLinea("ISBN a buscar: ");
        System.out.println(biblioteca.buscarLibroPorIsbn(isbn));
    }

    private void filtrarPorAnio(){
        int anio = Input.leerInt("Ano exacto: ");
        for(Libro l : biblioteca.filtrarLibrosPorAnio(anio)){
            System.out.println(l);
        }
    }

    private void eliminar(){
        String isbn = Input.leerLinea("ISBN a eliminar: ");
        System.out.println(biblioteca.eliminarLibro(isbn) ? "Eliminado." : "No encontrado.");
    }

    private void cantidad(){
        System.out.println("Cantidad de libros: " + biblioteca.obtenerCantidadLibros());
    }

    private void autores(){
        biblioteca.mostrarAutoresDisponibles();
    }

    public void run(){
        seed();
        while(true){
            System.out.println("\n=== MENU BIBLIOTECA ===");
            System.out.println("1) Alta libro");
            System.out.println("2) Listar libros");
            System.out.println("3) Buscar por ISBN");
            System.out.println("4) Filtrar por ano");
            System.out.println("5) Eliminar por ISBN");
            System.out.println("6) Cantidad de libros");
            System.out.println("7) Autores disponibles");
            System.out.println("0) Volver");
            int op = Input.leerInt("> ");
            switch(op){
                case 1: altaLibro(); break;
                case 2: listar(); break;
                case 3: buscarPorIsbn(); break;
                case 4: filtrarPorAnio(); break;
                case 5: eliminar(); break;
                case 6: cantidad(); break;
                case 7: autores(); break;
                case 0: return;
                default: System.out.println("Opcion invalida.");
            }
        }
    }
}
