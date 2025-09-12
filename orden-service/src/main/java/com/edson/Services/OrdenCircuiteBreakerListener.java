package com.edson.Services;

import com.edson.Repositories.OrdenRepository;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.circuitbreaker.event.CircuitBreakerOnStateTransitionEvent;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrdenCircuiteBreakerListener {
    private final CircuitBreakerRegistry circuitBreakerRegistry;

    private final OrdenRecoveryService ordenRecoveryService;

    public OrdenCircuiteBreakerListener(CircuitBreakerRegistry circuitBreakerRegistry,
                                        OrdenRecoveryService ordenRecoveryService) {
        this.circuitBreakerRegistry = circuitBreakerRegistry;
        this.ordenRecoveryService = ordenRecoveryService;
    }

    @PostConstruct
    public void registerCircuiteBreakerEventListener(){
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("productServiceCB");
        circuitBreaker.getEventPublisher().onStateTransition(this::manejoDeEstadoTransmicion);
    }

    private void manejoDeEstadoTransmicion(CircuitBreakerOnStateTransitionEvent event){
        System.out.println("El estado del circuite breaker a cambiado" + event.getStateTransition());
        if (event.getStateTransition().getToState() == CircuitBreaker.State.CLOSED){
            System.out.println("Circuit Breaker is CLOSEDD !!! Ejecutando recuperacion de ordenes");
            ordenRecoveryService.recuperacionOrdenesPendientes();
        }
    }
}
