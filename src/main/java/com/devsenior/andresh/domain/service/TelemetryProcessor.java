package com.devsenior.andresh.domain.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.devsenior.andresh.domain.model.TelemetryData;
import com.devsenior.andresh.domain.ports.IngressPort;
import com.devsenior.andresh.infraestructure.strategy.FilteringStrategy;

/**
 * El TelemetryProcessor actúa como la implementación del puerto de entrada.
 * Esto desacopla totalmente la aplicación del dominio.
 */
public class TelemetryProcessor implements IngressPort {

    private static final Logger logger = LoggerFactory.getLogger(TelemetryProcessor.class);
    private final FilteringStrategy strategy;

    public TelemetryProcessor(FilteringStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void handleTelemetry(TelemetryData data) {
        logger.info(">>> Puerto de entrada recibiendo datos del sensor: {}", data.getSensorId());
        process(data);
    }

    private void process(TelemetryData data) {
        if (strategy.isValid(data)) {
            logger.info("[DOMINIO] Dato procesado y validado: {} | Valor: {}", 
                        data.getSensorId(), data.getValue());
            // Aquí se podría llamar a un ProcessingPort para guardar en DB
        } else {
            logger.warn("[DOMINIO] Dato rechazado por políticas de seguridad: {}", data.getSensorId());
        }
    }
}
