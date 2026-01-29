package org.example.semestrovka.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.Map;

@Data
public class ExchangeRateResponse {
    @JsonProperty("base_code")
    private String baseCode;
    
    @JsonProperty("conversion_rates")
    private Map<String, Double> conversionRates;
} 