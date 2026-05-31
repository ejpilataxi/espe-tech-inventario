package com.espe_plus.web.controller;

import com.espe_plus.domain.service.HardwareService;
import com.espe_plus.domain.service.InventoryAIService;
import com.espe_plus.persistence.HardwareEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
public class HardwareController {

    private final HardwareService hardwareService;
    private final InventoryAIService inventoryAIService;

    public HardwareController(
            HardwareService hardwareService,
            InventoryAIService inventoryAIService) {

        this.hardwareService = hardwareService;
        this.inventoryAIService = inventoryAIService;
    }

    private List<HardwareEntity> generarDatos() {

        List<HardwareEntity> equipos = new ArrayList<>();

        HardwareEntity h1 = new HardwareEntity();
        h1.setModelo("Dell XPS");
        h1.setCategoria("Laptop");
        h1.setPrecio(new BigDecimal("2500"));
        h1.setFechaCompra(LocalDate.of(2023, 5, 10));
        h1.setEstado("ACTIVO");

        HardwareEntity h2 = new HardwareEntity();
        h2.setModelo("HP ProDesk");
        h2.setCategoria("PC");
        h2.setPrecio(new BigDecimal("1800"));
        h2.setFechaCompra(LocalDate.of(2022, 3, 15));
        h2.setEstado("ACTIVO");

        HardwareEntity h3 = new HardwareEntity();
        h3.setModelo("IBM Power");
        h3.setCategoria("Servidor");
        h3.setPrecio(new BigDecimal("8000"));
        h3.setFechaCompra(LocalDate.of(2024, 1, 20));
        h3.setEstado("ACTIVO");

        equipos.add(h1);
        equipos.add(h2);
        equipos.add(h3);

        return equipos;
    }

    @GetMapping("/api/hardware/imperativo")
    public Object imperativo() {

        return hardwareService.procesarImperativo(
                generarDatos()
        );
    }

    @GetMapping("/api/hardware/funcional")
    public Object funcional() {

        return hardwareService.procesarFuncional(
                generarDatos()
        );
    }

    @GetMapping("/api/hardware/resumen")
    public String resumen() {

        return inventoryAIService.generarResumen(
                10000,
                "Laptop, PC, Servidor"
        );
    }
}