package com.sanchezpharma.ms_ventas.service;

import com.sanchezpharma.ms_ventas.model.Venta;
import com.sanchezpharma.ms_ventas.repository.VentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    public Venta registrarVenta(Venta venta) {
        // COMUNICACIÓN SÍNCRONA HTTP REST HACIA ms-inventario (Puerto 8081)
        String urlInventario = "http://localhost:8081/api/inventario/"
                + venta.getIdProducto() + "/descontar?cantidad=" + venta.getCantidad();

        restTemplate.postForObject(urlInventario, null, String.class);

        // Si ms-inventario descontó el stock con éxito, persistimos la venta en db_ventas
        return ventaRepository.save(venta);
    }
}