package com.tienda.ropa.controller;

import com.tienda.ropa.model.Producto;
import com.tienda.ropa.service.CarritoService;
import com.tienda.ropa.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TiendaController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CarritoService carritoService;

    // Página principal
    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("productos", productoService.listar());
        model.addAttribute("carrito", carritoService.listar());
        model.addAttribute("total", carritoService.total());
        model.addAttribute("producto", new Producto());
        return "index";
    }

    // Guardar producto
    @PostMapping("/producto")
    public String guardarProducto(@ModelAttribute Producto producto) {
        productoService.guardar(producto);
        return "redirect:/";
    }

    // Agregar al carrito
    @GetMapping("/agregar/{id}")
    public String agregarCarrito(@PathVariable Long id) {
        Producto producto = productoService.buscar(id);
        if (producto != null) {
            carritoService.agregar(producto);
        }
        return "redirect:/";
    }

    // Ver factura
    @GetMapping("/factura")
    public String verFactura(Model model) {
        model.addAttribute("productos", carritoService.listar());
        model.addAttribute("total", carritoService.total());
        return "factura";
    }

    // Limpiar carrito
    @GetMapping("/limpiar")
    public String limpiarCarrito() {
        carritoService.limpiar();
        return "redirect:/";
    }
}