package ej_03;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ConexionSQLite conexionSQLite = new ConexionSQLite();
        conexionSQLite.conexionCorrecta();

        ProductoDAO productoDAO = new ProductoDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();

        productoDAO.crearTablaProducto();
        pedidoDAO.crearTablaPedido();

        System.out.println("--- Gestión de Pedidos y Productos ---");
        System.out.println("1. Agregar producto");
        System.out.println("2. Agregar pedido");
        System.out.println("3. Mostrar productos");
        System.out.println("4. Mostrar pedidos");
        System.out.println("5. Actualizar producto");
        System.out.println("6. Eliminar producto");
        System.out.println("7. Eliminar pedido");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opción: ");

        Scanner sc = new Scanner(System.in);
        int opcion = sc.nextInt();

        while(opcion > 0 && opcion <=8) {

            switch (opcion) {
                case 1 :
                    System.out.println("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.println("Descripción: ");
                    String desc = sc.nextLine();
                    System.out.println("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.println("Stock: ");
                    int stock = sc.nextInt();
                    sc.nextLine();

                    productoDAO.insertarProducto(new Producto(1,nombre, desc, precio, stock));
                break;

                case 2 :
                    System.out.println("ID producto: ");
                    int idp = sc.nextInt();
                    System.out.println("Cantidad: ");
                    int cant = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Fecha: ");
                    String fecha = sc.nextLine();

                    pedidoDAO.insertarPedido(new Pedido(1,idp,fecha, cant));
                break;

                case 3 :productoDAO.mostrarProductos();
                case 4 :pedidoDAO.mostrarPedidos();

                case 5 :
                    System.out.println("ID producto: ");
                    int id = sc.nextInt();
                    System.out.println("Nuevo precio: ");
                    double precioAPr = sc.nextDouble();
                    System.out.println("Nuevo stock: ");
                    int stockAPr = sc.nextInt();
                    sc.nextLine();

                    productoDAO.actualizarProducto(id, precioAPr, stockAPr);
                break;

                case 6 :
                    System.out.println("Nombre del producto: ");
                    String nombreEPr = sc.nextLine();
                    productoDAO.eliminarProducto(nombreEPr);
                break;

                case 7 :
                    System.out.println("ID del pedido: ");
                    int idEPe = sc.nextInt();
                    sc.nextLine();
                    pedidoDAO.eliminarPedido(idEPe);
                break;

                case 8 : System.out.println("Hasta luego!");
                default : System.out.println("Opción no válida.");
            }

            System.out.println("--- Gestión de Pedidos y Productos ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Agregar pedido");
            System.out.println("3. Mostrar productos");
            System.out.println("4. Mostrar pedidos");
            System.out.println("5. Actualizar producto");
            System.out.println("6. Eliminar producto");
            System.out.println("7. Eliminar pedido");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

        }

        sc.close();
    }

}
