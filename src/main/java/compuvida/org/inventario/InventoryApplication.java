package compuvida.org.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * PROYECTO: Sistema de Gestión de Inventario Compuvida
 * VERSIÓN: Java 21 (Latest)
 * ESTRUCTURA: compuvida.org.inventario
 * TECNOLOGÍAS: Spring Boot 3.4+, JPA, Hibernate, PostgreSQL (Neon)
 */

@SpringBootApplication
public class InventoryApplication {
    public static void main(String[] args) {
        SpringApplication.run(InventoryApplication.class, args);
    }
}