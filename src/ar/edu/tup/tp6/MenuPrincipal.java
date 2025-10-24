package ar.edu.tup.tp6;

import ar.edu.tup.tp6.util.Input;
import ar.edu.tup.tp6.stock.MenuStock;
import ar.edu.tup.tp6.biblioteca.MenuBiblioteca;
import ar.edu.tup.tp6.universidad.MenuUniversidad;

public class MenuPrincipal {
    public static void run(){
        while(true){
            System.out.println("\n=== TP6 - MENU PRINCIPAL ===");
            System.out.println("1) Sistema de Stock");
            System.out.println("2) Biblioteca");
            System.out.println("3) Universidad");
            System.out.println("0) Salir");
            int op = Input.leerInt("> ");
            switch(op){
                case 1: new MenuStock().run(); break;
                case 2: new MenuBiblioteca().run(); break;
                case 3: new MenuUniversidad().run(); break;
                case 0: System.out.println("Hasta luego!"); return;
                default: System.out.println("Opcion invalida.");
            }
        }
    }
}
