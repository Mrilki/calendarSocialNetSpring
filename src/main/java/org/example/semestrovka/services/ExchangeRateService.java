package org.example.semestrovka.services;

import org.example.semestrovka.dto.ExchangeRateResponse;

public interface ExchangeRateService {
    ExchangeRateResponse getExchangeRate(String currency);
}
