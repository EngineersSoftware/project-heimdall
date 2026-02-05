package com.devsenior.andresh.infraestructure.strategy;

import com.devsenior.andresh.domain.model.TelemetryData;

public interface FilteringStrategy {

    boolean isValid(TelemetryData data);

}
