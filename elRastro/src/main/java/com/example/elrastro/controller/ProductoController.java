package com.example.elrastro.controller;

import com.example.elrastro.repository.ProductoDAO;
import com.example.elrastro.model.Producto;
import com.example.elrastro.repository.VentaDAO;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoDAO productoDAO;

    public ProductoController(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoDAO.listarProductos();
    }

    @GetMapping("/{num_ref}")
    public Producto mostrarDatosProducto(@PathVariable int num_ref) {
        return productoDAO.mostrarDatosProducto(num_ref);
    }

    @PostMapping
    public Producto insertarProducto(@RequestBody Producto producto) {
        return productoDAO.insertarProducto(producto);
    }

    @PostMapping("/importar")
    public List<Producto> importarCSVProducto (@RequestBody String ruta) {

        ruta = ruta.replace("\"", "");
        ruta = ruta.replace("\\\\", "\\");

        return productoDAO.importarCSVProducto(ruta);
    }

    @DeleteMapping("/{num_ref}")
    public void eliminarProducto(@PathVariable int num_ref) {
        productoDAO.eliminarProducto(num_ref);
    }

    @PutMapping("/{num_ref}")
    public Producto actualizarProducto(@PathVariable int num_ref, @RequestBody Producto producto) {
        return productoDAO.actualizarProducto(num_ref ,producto);
    }

    @PostMapping("/ventaNew")
    public Map<String, Object> procesarVenta(@RequestBody List<Map<String, Object>> productos) {

        VentaDAO ventaDAO = new VentaDAO();

        int idVenta = ventaDAO.crearCabecera();

        for (Map<String, Object> datos : productos) {

            int numRef_prod = Integer.parseInt(datos.get("numRef_prod").toString());
            int cantidad_prod = Integer.parseInt(datos.get("cantidad_prod").toString());

            Producto producto = productoDAO.obtenerDatosdeProductoparaVentas(numRef_prod);

            int stockFinal = ventaDAO.insertarVenta(idVenta, producto, cantidad_prod);

            productoDAO.restarStock(numRef_prod, stockFinal);

        }

        double total = ventaDAO.calcularTotal(idVenta);
        ventaDAO.actualizarTotal(idVenta, total);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("idVenta", idVenta);
        respuesta.put("total", total);

        return respuesta;

    }
}
