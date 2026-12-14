package com.sanchezpharma.ms_inventario.controller;

import com.sanchezpharma.ms_inventario.model.Producto;
import com.sanchezpharma.ms_inventario.service.InventarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventario")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final InventarioService inventarioService;

    public ProductoController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        return ResponseEntity.ok(inventarioService.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        return ResponseEntity.ok(inventarioService.registrarProducto(producto));
    }

    @GetMapping("/critico")
    public ResponseEntity<List<Producto>> listarStockCritico() {
        return ResponseEntity.ok(inventarioService.obtenerStockCritico());
    }

    @PostMapping("/{id}/descontar")
    public ResponseEntity<Producto> descontarStock(@PathVariable Long id, @RequestParam int cantidad) {
        return ResponseEntity.ok(inventarioService.descontarStock(id, cantidad));
    }
}
