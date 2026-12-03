
package com.sena.skyheart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SkyheartApplication {

    public static void main(String[] args) {

        SpringApplication.run(SkyheartApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("       SKY HEART INICIADO");
        System.out.println("========================================");
        System.out.println(" Swagger UI:");
        System.out.println(" http://localhost:8080/swagger-ui/index.html");
        System.out.println("----------------------------------------");
        System.out.println(" Documentación JSON:");
        System.out.println(" http://localhost:8080/v3/api-docs");
        System.out.println("========================================\n");
    }

}
