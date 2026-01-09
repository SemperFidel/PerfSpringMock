package org.example.newmockproject.service;

import org.example.newmockproject.model.Currency;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class BalanceService {
    public BigDecimal calculateMaxLimit(UUID clientId){
        char firstChar = clientId.toString().charAt(0);
        return switch (firstChar){
            case '8' -> BigDecimal.valueOf(2000);
            case '9' -> BigDecimal.valueOf(1000);
            default -> BigDecimal.valueOf(10000);
        };
    }

    public BigDecimal generateRandomBalance(){
        return BigDecimal.valueOf(100 + ThreadLocalRandom.current().nextInt(901));
    }

    public Currency getRandomCurrency() {
        Currency[] currencies = Currency.values();
        return currencies[ThreadLocalRandom.current().nextInt(currencies.length)];
    }
}
