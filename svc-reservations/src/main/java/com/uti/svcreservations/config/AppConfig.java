package com.uti.svcreservations.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

/**
 * Configuracion de los dos clientes HTTP usados para comunicarse con svc-rooms.
 *
 * - RestTemplate: cliente SINCRONO y BLOQUEANTE. El hilo espera hasta recibir la respuesta.
 *   Es el cliente clasico de Spring, simple de usar.
 * - WebClient: cliente REACTIVO y NO BLOQUEANTE (Spring WebFlux). Trabaja con Mono/Flux
 *   y permite manejar muchas peticiones concurrentes con pocos hilos. Aqui se usa .block()
 *   porque el servicio es Spring MVC, pero sigue siendo el cliente recomendado a futuro.
 */
@Configuration
public class AppConfig {

    @Value("${rooms.service.url}")
    private String roomsServiceUrl;

    /** Bean de RestTemplate con timeouts para no quedarse esperando si svc-rooms no responde. */
    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(2));
        factory.setReadTimeout(Duration.ofSeconds(3));
        return new RestTemplate(factory);
    }

    /** Bean de WebClient con la URL base de svc-rooms. */
    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(roomsServiceUrl)
                .build();
    }
}
