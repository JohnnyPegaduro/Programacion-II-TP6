package ar.edu.tup.tp6.stock;

import java.util.ArrayList;

public class DemoStock {
    public static void run() {
        System.out.println("===== TP6 - Caso Practico 1: Sistema de Stock =====");

        Inventario inventario = new Inventario();

        // 1) Crear al menos cinco productos
        inventario.agregarProducto(new Producto("P001", "Arroz 1kg", 1200, 40, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("P002", "Auriculares BT", 25000, 15, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("P003", "Remera Algodon", 7800, 60, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("P004", "Lampara LED", 3500, 25, CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("P005", "Cafe 500g", 2100, 30, CategoriaProducto.ALIMENTOS));

        // 2) Listar todos los productos
        System.out.println("\n-- Listado de productos --");
        inventario.listarProductos();

        // 3) Buscar un producto por ID
        System.out.println("\n-- Buscar producto por ID 'P003' --");
        Producto encontrado = inventario.buscarProductoPorId("P003");
        System.out.println(encontrado != null ? encontrado : "No encontrado");

        // 4) Filtrar por categoria
        System.out.println("\n-- Filtrar por categoria ALIMENTOS --");
        ArrayList<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        for (Producto p : alimentos) System.out.println(p);

        // 5) Eliminar un producto por ID y listar restantes
        System.out.println("\n-- Eliminar producto 'P002' y listar --");
        inventario.eliminarProducto("P002");
        inventario.listarProductos();

        // 6) Actualizar stock de un producto
        System.out.println("\n-- Actualizar stock de 'P001' a 100 --");
        inventario.actualizarStock("P001", 100);
        inventario.listarProductos();

        // 7) Mostrar total de stock
        System.out.println("\n-- Total de unidades en stock --");
        System.out.println(inventario.obtenerTotalStock());

        // 8) Producto con mayor stock
        System.out.println("\n-- Producto con mayor stock --");
        System.out.println(inventario.obtenerProductoConMayorStock());

        // 9) Filtrar productos por precio
        System.out.println("\n-- Productos entre $1000 y $3000 --");
        for (Producto p : inventario.filtrarProductosPorPrecio(1000, 3000)) {
            System.out.println(p);
        }

        // 10) Mostrar categorias disponibles
        System.out.println("\n-- Categorias disponibles --");
        inventario.mostrarCategoriasDisponibles();
    }
}
