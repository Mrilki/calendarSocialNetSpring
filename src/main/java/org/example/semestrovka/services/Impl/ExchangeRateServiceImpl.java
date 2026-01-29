package org.example.semestrovka.services.Impl;

import org.example.semestrovka.dto.ExchangeRateResponse;
import org.example.semestrovka.services.ExchangeRateService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExchangeRateServiceImpl implements ExchangeRateService {

    @Value("${exchange.rate.url}")
    private String exchangeUrl;

    @Value("${exchange.rate.api_key}")
    private String exchangeApiKey;

    private final RestTemplate restTemplate;

    public ExchangeRateServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public ExchangeRateResponse getExchangeRate(String currency) {
        String url = exchangeUrl + exchangeApiKey + "/latest/" + currency;
        return restTemplate.getForObject(url, ExchangeRateResponse.class);
    }
}