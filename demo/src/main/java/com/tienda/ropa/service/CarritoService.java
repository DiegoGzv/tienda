package com.tienda.ropa.service;

import com.tienda.ropa.model.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    private List<Producto> carrito = new ArrayList<>();

    public void agregar(Producto producto) {
        carrito.add(producto);
    }

    public List<Producto> listar() {
        return carrito;
    }

    public double total() {
        return carrito.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public void limpiar() {
        carrito.clear();
    }
}