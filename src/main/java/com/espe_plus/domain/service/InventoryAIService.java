package com.espe_plus.domain.service;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface InventoryAIService {

    @UserMessage("""
            Genera un resumen ejecutivo del inventario tecnológico.

            Total equipos: {{cantidad}}

            Categorías: {{categorias}}

            Usa menos de 120 caracteres.
            """)
    String generarResumen(
            @V("cantidad") Integer cantidad,
            @V("categorias") String categorias
    );
}