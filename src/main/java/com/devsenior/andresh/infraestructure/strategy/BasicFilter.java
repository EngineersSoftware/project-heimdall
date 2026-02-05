package com.devsenior.andresh.infraestructure.strategy;

import com.devsenior.andresh.domain.model.TelemetryData;

/**
 * Filtro básico: Solo descarta valores negativos.
 */
public class BasicFilter implements FilteringStrategy {

    @Override
    public boolean isValid(TelemetryData data) {
        return data.getValue() >= 0;
    }

}
