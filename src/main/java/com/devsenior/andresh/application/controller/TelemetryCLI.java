package com.devsenior.andresh.application.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.devsenior.andresh.application.factory.SensorFactory;
import com.devsenior.andresh.domain.model.TelemetryData;
import com.devsenior.andresh.domain.ports.IngressPort;
import com.devsenior.andresh.domain.service.TelemetryProcessor;
import com.devsenior.andresh.infraestructure.strategy.AggresiveFilter;

public class TelemetryCLI {
    
    private static final Logger logger = LoggerFactory.getLogger(TelemetryCLI.class);

    public static void run() {
        logger.info("=== HEIMDALL GATEWAY: INICIANDO TRANSMISIÓN ===");

        // Inyección de dependencias manual:
        // El controlador conoce el puerto (IngressPort), pero usa la implementación (TelemetryProcessor)
        IngressPort ingress = new TelemetryProcessor(new AggresiveFilter());

        try {
            TelemetryData heat = SensorFactory.createSensorData("THERMAL", "CORE-X", 42.0);
            
            // Llamada a través del puerto
            ingress.handleTelemetry(heat);

        } catch (Exception e) {
            logger.error("Fallo en la comunicación con el puerto de entrada: {}", e.getMessage());
        }
    }

}
