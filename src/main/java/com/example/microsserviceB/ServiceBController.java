package com.example.microsserviceB;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/service-b")
public class ServiceBController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/data")
    @CircuitBreaker(name = "serviceC", fallbackMethod = "fallbackServiceC")
    public String getDataFromC() {
        return restTemplate.getForObject("http://localhost:8083/service-c/info", String.class);
    }

    public String fallbackServiceC(Throwable t) {
        return "Serviço C indisponível (fallback)";
    }

}
