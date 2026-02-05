package com.devsenior.andresh.infraestructure.config;

public class SystemConfig {

    private static SystemConfig instance;
    private final String environment = "PRODUCTION_CLOUD";

    private SystemConfig() {}

    public static synchronized SystemConfig getInstance() {
        if (instance == null) instance = new SystemConfig();
        return instance;
    }

    public String getEnvironment() {
        return environment; 
    }

}
