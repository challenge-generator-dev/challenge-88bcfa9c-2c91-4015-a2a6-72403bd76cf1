package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/*
 * Arquitectura en capas estándar:
 *   domain          -> entidades y excepciones de negocio (sin persistencia ni transporte)
 *   application     -> servicios de caso de uso que orquestan el dominio
 *   infrastructure  -> adaptadores: persistencia (JPA) y web (REST)
 *
 * Los componentes viven fuera del paquete de esta clase, así que declaramos
 * explícitamente los paquetes a escanear, las entidades JPA y los repositorios.
 */
@SpringBootApplication(scanBasePackages = {"domain", "application", "infrastructure"})
@EntityScan(basePackages = "domain")
@EnableJpaRepositories(basePackages = "infrastructure.persistence")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}