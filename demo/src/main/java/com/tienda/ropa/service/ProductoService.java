package com.tienda.ropa.service;

import com.tienda.ropa.model.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private List<Producto> productos = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Producto> listar() {
        return productos;
    }

    public void guardar(Producto producto) {
        producto.setId(contadorId++);
        productos.add(producto);
    }

    public Producto buscar(Long id) {
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void eliminar(Long id) {
        productos.removeIf(p -> p.getId().equals(id));
    }
}