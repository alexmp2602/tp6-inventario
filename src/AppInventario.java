public class AppInventario {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        inv.agregarProducto(new Producto("P1", "Arroz", 1500, 20, CategoriaProducto.ALIMENTOS));
        inv.agregarProducto(new Producto("P2", "Televisor", 250000, 5, CategoriaProducto.ELECTRONICA));
        inv.agregarProducto(new Producto("P3", "Remera", 8000, 15, CategoriaProducto.ROPA));
        inv.agregarProducto(new Producto("P4", "Silla", 12000, 12, CategoriaProducto.HOGAR));
        inv.agregarProducto(new Producto("P5", "Auriculares", 30000, 9, CategoriaProducto.ELECTRONICA));

        System.out.println("== Listado de productos ==");
        inv.listarProductos();

        System.out.println("\n== Buscar P3 ==");
        Producto p3 = inv.buscarProductoPorId("P3");
        if (p3 != null) p3.mostrarInfo();

        System.out.println("\n== Electrónica ==");
        inv.filtrarPorCategoria(CategoriaProducto.ELECTRONICA).forEach(Producto::mostrarInfo);

        System.out.println("\n== Eliminar P1 ==");
        inv.eliminarProducto("P1");
        inv.listarProductos();

        System.out.println("\n== Actualizar stock P2 a 8 ==");
        inv.actualizarStock("P2", 8);
        inv.buscarProductoPorId("P2").mostrarInfo();

        System.out.println("\nTotal de unidades en stock: " + inv.obtenerTotalStock());

        System.out.println("Producto con mayor stock: " + inv.obtenerProductoConMayorStock());

        System.out.println("\n== Precio entre 1000 y 30000 ==");
        inv.filtrarProductosPorPrecio(1000, 30000).forEach(Producto::mostrarInfo);

        System.out.println("\n== Categorías disponibles ==");
        inv.mostrarCategoriasDisponibles();
    }
}
