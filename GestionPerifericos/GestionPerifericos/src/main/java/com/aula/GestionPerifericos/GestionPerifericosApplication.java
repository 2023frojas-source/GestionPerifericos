package com.aula.GestionPerifericos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "com.aula.GestionPerifericos",
    "controlador",
    "mode1",
    "repositorio"
})
@EntityScan(basePackages = "mode1")
@EnableJpaRepositories(basePackages = "repositorio")
public class GestionPerifericosApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionPerifericosApplication.class, args);
    }
}
