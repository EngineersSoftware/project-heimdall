package com.devsenior.andresh.domain.ports;

import com.devsenior.andresh.domain.model.TelemetryData;

/**
 * Puerto de Entrada (Driving Port): 
 * Define el contrato para que actores externos envíen telemetría al dominio.
 */
public interface IngressPort {

    void handleTelemetry(TelemetryData data);

}
