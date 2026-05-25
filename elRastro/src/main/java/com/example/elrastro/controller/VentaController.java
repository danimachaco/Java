package com.example.elrastro.controller;


import com.example.elrastro.model.Producto;
import com.example.elrastro.model.VentaCabecera;
import com.example.elrastro.repository.VentaDAO;
import com.example.elrastro.model.Venta;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venta")
public class VentaController {

    private final VentaDAO ventaDAO;

    public VentaController(VentaDAO ventaDAO) {
        this.ventaDAO = ventaDAO;
    }

    @GetMapping
    public List<VentaCabecera> listarVentasCabecera() {
        return ventaDAO.listarVentasCabecera();
    }

    @GetMapping("/{idVenta}")
    public List<Venta> obtenerDetalleVenta(@PathVariable int idVenta) {
        return ventaDAO.listarVentasPorId(idVenta);
    }


}
