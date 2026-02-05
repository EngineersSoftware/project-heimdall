package com.devsenior.andresh.application.factory;

import com.devsenior.andresh.domain.model.PowerRecord;
import com.devsenior.andresh.domain.model.TelemetryData;
import com.devsenior.andresh.domain.model.ThermalRecord;
import com.devsenior.andresh.infraestructure.exceptions.DataCorruptionException;

public class SensorFactory {

    public static TelemetryData createSensorData(String type, String id, double value) {
        return switch (type.toUpperCase()) {
            case "THERMAL" -> new ThermalRecord(id, value, System.currentTimeMillis());
            case "POWER" -> new PowerRecord(id, value, System.currentTimeMillis()); 
            default -> throw new DataCorruptionException("Tipo de sensor desconocido: " + type);
        };
    }

}
