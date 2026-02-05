package com.devsenior.andresh.infraestructure.adapters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.devsenior.andresh.domain.model.TelemetryData;
import com.devsenior.andresh.domain.ports.ProcessingPort;

public class ConsoleStorageAdapter implements ProcessingPort {
    
    private static final Logger logger = LoggerFactory.getLogger(ConsoleStorageAdapter.class);

    @Override
    public void save(TelemetryData data) {
        // En un escenario real, aquí iría el código de JDBC, Mongo o AWS SDK
        logger.info("[PERSISTENCIA] Dato guardado en el clúster de Big Tech: {}", data.getSensorId());
    }

}
