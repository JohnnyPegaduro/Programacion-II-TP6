package ar.edu.tup.tp6.stock;

import ar.edu.tup.tp6.util.Input;
import java.util.ArrayList;

public class MenuStock {

    private final Inventario inventario = new Inventario();

    private void seed(){
        inventario.agregarProducto(new Producto("P001", "Arroz 1kg", 1200, 40, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("P002", "Auriculares BT", 25000, 15, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("P003", "Remera Algodon", 7800, 60, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("P004", "Lampara LED", 3500, 25, CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("P005", "Cafe 500g", 2100, 30, CategoriaProducto.ALIMENTOS));
    }

    private CategoriaProducto leerCategoria(){
        System.out.println("Categorias:");
        CategoriaProducto[] vals = CategoriaProducto.values();
        for(int i=0;i<vals.length;i++){
            System.out.println((i+1) + ") " + vals[i] + " - " + vals[i].getDescripcion());
        }
        int idx;
        while(true){
            idx = Input.leerInt("Elija categoria (1-" + vals.length + "): ");
            if(idx>=1 && idx<=vals.length) break;
            System.out.println("Opcion invalida.");
        }
        return vals[idx-1];
    }

    private void altaProducto(){
        String id = Input.leerLinea("ID: ");
        String nombre = Input.leerLinea("Nombre: ");
        double precio = Input.leerDouble("Precio: ");
        int cant = Input.leerInt("Cantidad: ");
        CategoriaProducto cat = leerCategoria();
        inventario.agregarProducto(new Producto(id, nombre, precio, cant, cat));
        System.out.println("Producto agregado.");
    }

    private void listar(){
        inventario.listarProductos();
    }

    private void buscarPorId(){
        String id = Input.leerLinea("ID a buscar: ");
        Producto p = inventario.buscarProductoPorId(id);
        System.out.println(p != null ? p : "No encontrado.");
    }

    private void filtrarPorCategoria(){
        CategoriaProducto cat = leerCategoria();
        ArrayList<Producto> lista = inventario.filtrarPorCategoria(cat);
        if(lista.isEmpty()) System.out.println("Sin resultados.");
        for(Producto p: lista) System.out.println(p);
    }

    private void eliminarPorId(){
        String id = Input.leerLinea("ID a eliminar: ");
        System.out.println(inventario.eliminarProducto(id) ? "Eliminado." : "No se encontro el producto.");
    }

    private void actualizarStock(){
        String id = Input.leerLinea("ID a actualizar: ");
        int cant = Input.leerInt("Nueva cantidad: ");
        System.out.println(inventario.actualizarStock(id, cant) ? "Actualizado." : "No se encontro el producto.");
    }

    private void totalStock(){
        System.out.println("Total de unidades: " + inventario.obtenerTotalStock());
    }

    private void productoMayorStock(){
        System.out.println(inventario.obtenerProductoConMayorStock());
    }

    private void filtrarPorPrecio(){
        double min = Input.leerDouble("Precio minimo: ");
        double max = Input.leerDouble("Precio maximo: ");
        for(Producto p: inventario.filtrarProductosPorPrecio(min, max)){
            System.out.println(p);
        }
    }

    private void mostrarCategorias(){
        inventario.mostrarCategoriasDisponibles();
    }

    public void run(){
        seed(); // datos de ejemplo
        while(true){
            System.out.println("\n=== MENU STOCK ===");
            System.out.println("1) Alta producto");
            System.out.println("2) Listar productos");
            System.out.println("3) Buscar por ID");
            System.out.println("4) Filtrar por categoria");
            System.out.println("5) Eliminar por ID");
            System.out.println("6) Actualizar stock");
            System.out.println("7) Total de stock");
            System.out.println("8) Producto con mayor stock");
            System.out.println("9) Filtrar por precio");
            System.out.println("10) Mostrar categorias");
            System.out.println("0) Volver");
            int op = Input.leerInt("> ");
            switch(op){
                case 1: altaProducto(); break;
                case 2: listar(); break;
                case 3: buscarPorId(); break;
                case 4: filtrarPorCategoria(); break;
                case 5: eliminarPorId(); break;
                case 6: actualizarStock(); break;
                case 7: totalStock(); break;
                case 8: productoMayorStock(); break;
                case 9: filtrarPorPrecio(); break;
                case 10: mostrarCategorias(); break;
                case 0: return;
                default: System.out.println("Opcion invalida.");
            }
        }
    }
}
