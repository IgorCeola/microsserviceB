package com.example.microsserviceB;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.circuitbreaker.event.CircuitBreakerOnStateTransitionEvent;
import jakarta.annotation.PostConstruct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class MicrosserviceBApplication {

    private final CircuitBreakerRegistry circuitBreakerRegistry;
    private static final Logger log = LoggerFactory.getLogger(MicrosserviceBApplication.class);

    public MicrosserviceBApplication(CircuitBreakerRegistry registry) {
        this.circuitBreakerRegistry = registry;
        System.out.println("Registry carregado: " + registry);
    }

    public static void main(String[] args) {
        SpringApplication.run(MicrosserviceBApplication.class, args);
    }

    @PostConstruct
    public void registerEventListeners() {
        circuitBreakerRegistry.circuitBreaker("serviceC")
            .getEventPublisher()
            .onStateTransition(this::logStateTransition);
    }

    private void logStateTransition(CircuitBreakerOnStateTransitionEvent event) {
    log.info("CircuitBreaker mudou de estado: {}", event.getStateTransition());
}
}
