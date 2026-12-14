package com.sanchezpharma.ms_inventario.service;

import com.sanchezpharma.ms_inventario.model.Producto;
import com.sanchezpharma.ms_inventario.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class InventarioService {

    private final ProductoRepository productoRepository;
    private static final int UMBRAL_STOCK_CRITICO = 5;

    public InventarioService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto registrarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> obtenerStockCritico() {
        return productoRepository.findByStockLessThan(UMBRAL_STOCK_CRITICO);
    }

    @Transactional
    public Producto descontarStock(Long idProducto, int cantidad) {
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Medicamento no encontrado con ID: " + idProducto));

        if (producto.getStock() < cantidad) {
            throw new IllegalStateException("Stock insuficiente para despachar: " + producto.getNombre());
        }

        producto.setStock(producto.getStock() - cantidad);
        return productoRepository.save(producto);
    }
}
