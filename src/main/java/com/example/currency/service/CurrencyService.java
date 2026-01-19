package com.example.currency.service;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.currency.model.Conversion;
import com.example.currency.repository.ConversionRepository;

@Service
public class CurrencyService {

    private static final String API_URL =
            "https://api.exchangerate-api.com/v4/latest/";

    @Autowired
    private ConversionRepository conversionRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    public Conversion convert(String from, String to, double amount) {

        // 1️⃣ Call external API
        String url = API_URL + from;
        Map response = restTemplate.getForObject(url, Map.class);

        // 2️⃣ Extract rates
        Map<String, Double> rates =
                (Map<String, Double>) response.get("rates");

        double rate = rates.get(to);

        // 3️⃣ Calculate converted amount
        double convertedAmount = amount * rate;

        // 4️⃣ Save conversion in DB
        Conversion conversion = new Conversion();
        conversion.setFromCurrency(from);
        conversion.setToCurrency(to);
        conversion.setAmount(amount);
        conversion.setConvertedAmount(convertedAmount);
        conversion.setTimestamp(LocalDateTime.now());

        return conversionRepository.save(conversion);
    }


public java.util.List<Conversion> getAllConversions() {
    return conversionRepository.findAll();
}
}

