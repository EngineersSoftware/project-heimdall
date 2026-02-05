package com.devsenior.andresh.infraestructure.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.devsenior.andresh.domain.model.TelemetryData;

public class AggresiveFilter implements  FilteringStrategy {

    private static final Logger logger = LoggerFactory.getLogger(AggresiveFilter.class);

    @Override
    public boolean isValid(TelemetryData data) {
        // Ejemplo: Solo acepta valores positivos y menores a 1000
        boolean valid = data.getValue() > 0 && data.getValue() < 1000;
        if (!valid)
        logger.warn("Dato rechazado por AggresiveFilter: {}", data.getValue());
        return valid;
    }
    
}
