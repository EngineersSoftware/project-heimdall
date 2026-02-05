package com.devsenior.andresh.domain.model;

public record PowerRecord(String sensorId, double value, long timestamp) implements TelemetryData {
    
    @Override 
    public String getType() { 
        return "POWER"; 
    }
    
    @Override 
    public String getSensorId() { 
        return sensorId; 
    }
    
    @Override 
    public double getValue() { 
        return value; 
    }
    
    @Override 
    public long getTimestamp() { 
        return timestamp; 
    }

}
