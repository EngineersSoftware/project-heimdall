package com.heimdall.domain;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.devsenior.andresh.domain.model.TelemetryData;
import com.devsenior.andresh.domain.model.ThermalRecord;
import com.devsenior.andresh.domain.ports.IngressPort;
import com.devsenior.andresh.domain.service.TelemetryProcessor;
import com.devsenior.andresh.infraestructure.strategy.AggresiveFilter;
import com.devsenior.andresh.infraestructure.strategy.FilteringStrategy;

import static org.junit.jupiter.api.Assertions.*;

class TelemetryProcessorTest {

    private IngressPort ingressPort;
    private FilteringStrategy strategy;

    @BeforeEach
    void setUp() {
        // Configuramos la estrategia y el puerto antes de cada test
        strategy = new AggresiveFilter();
        ingressPort = new TelemetryProcessor(strategy);
    }

    @Test
    @DisplayName("Debería procesar datos válidos a través del IngressPort")
    void shouldHandleValidTelemetry() {
        // Arrange
        TelemetryData validData = new ThermalRecord("SENSOR-OK", 25.0, System.currentTimeMillis());

        // Act & Assert
        // Verificamos que no lance excepciones al manejar el puerto
        assertDoesNotThrow(() -> ingressPort.handleTelemetry(validData), 
            "El IngressPort debería procesar datos válidos sin errores.");
    }

    @Test
    @DisplayName("Debería gestionar datos inválidos sin interrumpir el flujo del sistema")
    void shouldHandleInvalidTelemetryGracefully() {
        // Arrange
        // Un valor de 1500 es inválido para el AggressiveFilter (max 1000)
        TelemetryData invalidData = new ThermalRecord("SENSOR-HIGH", 1500.0, System.currentTimeMillis());

        // Act & Assert
        // El sistema no debe "tronar", debe loguear el rechazo y continuar
        assertDoesNotThrow(() -> ingressPort.handleTelemetry(invalidData),
            "El procesador debe ser resiliente y no lanzar excepciones ante datos que no pasan el filtro.");
    }
}