package com.heimdall.infraestructure;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.devsenior.andresh.domain.model.PowerRecord;
import com.devsenior.andresh.domain.model.ThermalRecord;
import com.devsenior.andresh.infraestructure.strategy.AggresiveFilter;
import com.devsenior.andresh.infraestructure.strategy.BasicFilter;
import com.devsenior.andresh.infraestructure.strategy.FilteringStrategy;

class FilteringStrategyTest {

    private final FilteringStrategy aggressiveFilter = new AggresiveFilter();
    private final FilteringStrategy basicFilter = new BasicFilter();

    @Test
    @DisplayName("AggressiveFilter: Debería rechazar valores fuera de rango (0-1000)")
    void aggressiveFilterRangeTest() {
        ThermalRecord extremeHeat = new ThermalRecord("H-01", 1500.0, System.currentTimeMillis());
        ThermalRecord negativeHeat = new ThermalRecord("H-02", -5.0, System.currentTimeMillis());
        
        assertAll(
            () -> assertFalse(aggressiveFilter.isValid(extremeHeat), "Debería rechazar valores > 1000"),
            () -> assertFalse(aggressiveFilter.isValid(negativeHeat), "Debería rechazar valores negativos")
        );
    }

    @Test
    @DisplayName("BasicFilter: Solo debería validar que el valor sea positivo")
    void basicFilterPositiveTest() {
        PowerRecord powerData = new PowerRecord("P-01", 10.0, System.currentTimeMillis());
        PowerRecord negativePower = new PowerRecord("P-02", -1.0, System.currentTimeMillis());

        assertTrue(basicFilter.isValid(powerData));
        assertFalse(basicFilter.isValid(negativePower));
    }
    
}
