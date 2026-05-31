package com.truck.drivers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Основное приложение системы управления грузоперевозками.
 * Запускает Spring Boot контекст и инициализирует все компоненты.
 * 
 * @author Иван Шулепов
 * @version 1.0
 */
@SpringBootApplication
public class TruckDriversApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(TruckDriversApplication.class, args);
    }
}