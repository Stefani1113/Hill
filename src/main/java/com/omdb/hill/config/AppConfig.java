package com.omdb.hill.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuración global: define beans reutilizables en todo el proyecto.
 */
@Configuration
public class AppConfig {

    /**
     * Bean de RestTemplate para hacer peticiones HTTP a OMDb.
     * Spring lo inyecta automáticamente donde se declare como dependencia.
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
