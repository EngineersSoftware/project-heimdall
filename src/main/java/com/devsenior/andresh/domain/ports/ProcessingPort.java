package com.devsenior.andresh.domain.ports;

import com.devsenior.andresh.domain.model.TelemetryData;

/**
 * Puerto de salida: Define cómo se debe procesar o persistir la telemetría.
 */
public interface ProcessingPort {

    void save(TelemetryData data);

}
