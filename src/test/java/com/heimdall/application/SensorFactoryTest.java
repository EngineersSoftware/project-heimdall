package com.heimdall.application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.devsenior.andresh.application.factory.SensorFactory;
import com.devsenior.andresh.domain.model.TelemetryData;
import com.devsenior.andresh.infraestructure.exceptions.DataCorruptionException;

class SensorFactoryTest {

    @Test
    @DisplayName("Debería crear correctamente un ThermalRecord")
    void shouldCreateThermalRecord() {
        TelemetryData data = SensorFactory.createSensorData("THERMAL", "TEST-01", 20.0);
        assertEquals("THERMAL", data.getType());
        assertEquals("TEST-01", data.getSensorId());
    }

    @Test
    @DisplayName("Debería lanzar DataCorruptionException para tipos desconocidos")
    void shouldThrowExceptionForInvalidType() {
        assertThrows(DataCorruptionException.class, () -> {
            SensorFactory.createSensorData("SATELLITE", "SAT-1", 500.0);
        });
    }
    
}
