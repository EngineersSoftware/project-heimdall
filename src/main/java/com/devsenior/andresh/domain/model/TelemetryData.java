package com.devsenior.andresh.domain.model;

public interface TelemetryData {

    String getSensorId();
    double getValue();
    long getTimestamp();
    String getType();

}
