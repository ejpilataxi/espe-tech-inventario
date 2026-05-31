package com.espe_plus.domain.service;

import com.espe_plus.persistence.HardwareEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.DoubleSummaryStatistics;

@Service
public class HardwareService {

    // ==========================
    // PARADIGMA IMPERATIVO
    // ==========================

    public Map<String, Object> procesarImperativo(List<HardwareEntity> equipos) {

        LocalDate limite = LocalDate.now().minusYears(5);

        Map<String, List<HardwareEntity>> agrupados = new HashMap<>();

        for (HardwareEntity equipo : equipos) {

            if ("ACTIVO".equals(equipo.getEstado())
                    && equipo.getFechaCompra().isAfter(limite)) {

                agrupados
                        .computeIfAbsent(
                                equipo.getCategoria(),
                                k -> new ArrayList<>())
                        .add(equipo);
            }
        }

        Map<String, Object> resultado = new HashMap<>();

        for (String categoria : agrupados.keySet()) {

            List<HardwareEntity> lista = agrupados.get(categoria);

            BigDecimal total = BigDecimal.ZERO;

            HardwareEntity masCaro = lista.get(0);

            for (HardwareEntity equipo : lista) {

                total = total.add(equipo.getPrecio());

                if (equipo.getPrecio()
                        .compareTo(masCaro.getPrecio()) > 0) {

                    masCaro = equipo;
                }
            }

            BigDecimal promedio =
                    total.divide(
                            BigDecimal.valueOf(lista.size()));

            Map<String, Object> datos = new HashMap<>();

            datos.put("valorTotal", total);
            datos.put("promedio", promedio);
            datos.put("equipoMasCaro", masCaro.getModelo());

            resultado.put(categoria, datos);
        }

        return resultado;
    }

    // ==========================
    // PARADIGMA FUNCIONAL
    // ==========================

    public Map<String, DoubleSummaryStatistics> procesarFuncional(
            List<HardwareEntity> equipos) {

        LocalDate limite = LocalDate.now().minusYears(5);

        return equipos.stream()

                .filter(e ->
                        "ACTIVO".equals(
                                e.getEstado()))

                .filter(e ->
                        e.getFechaCompra()
                                .isAfter(limite))

                .collect(
                        Collectors.groupingBy(
                                HardwareEntity::getCategoria,

                                Collectors.summarizingDouble(
                                        e -> e.getPrecio()
                                                .doubleValue()
                                )
                        )
                );
    }
}