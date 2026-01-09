package org.example.newmockproject.controller;

import jakarta.validation.Valid;
import org.example.newmockproject.model.Currency;
import org.example.newmockproject.model.RequestDTO;
import org.example.newmockproject.model.ResponseDTO;
import org.example.newmockproject.service.BalanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class MainController {
    private final ObjectMapper mapper;
    private final BalanceService service;
    private static final Logger log = LoggerFactory.getLogger(
            MainController.class
    );

    public MainController(ObjectMapper mapper, BalanceService service){
        this.mapper = mapper;
        this.service = service;
    }

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<ResponseDTO> postBalances(@Valid @RequestBody RequestDTO request) {
        int delayMs = ThreadLocalRandom.current().nextInt(1000, 2001);
        try {
            Thread.sleep(delayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        BigDecimal maxLimit = service.calculateMaxLimit(request.clientId());
        BigDecimal balance = service.generateRandomBalance();
        Currency currency = service.getRandomCurrency();

        ResponseDTO response = new ResponseDTO(
                request.rqUid(),
                request.clientId(),
                request.account(),
                currency,
                balance,
                maxLimit
        );

        try {
            log.info("Запрос/RequestDTO:\n{}",
                    mapper.writerWithDefaultPrettyPrinter().writeValueAsString(request));
            log.info("Ответ/ResponseDTO:\n{}",
                    mapper.writerWithDefaultPrettyPrinter().writeValueAsString(response));
        } catch (Exception e) {
            log.warn("Не удалось сериализовать JSON", e);
        }

        return ResponseEntity.ok(response);
    }
}
