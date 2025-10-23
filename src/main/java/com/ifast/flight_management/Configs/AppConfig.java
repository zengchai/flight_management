package com.ifast.flight_management.Configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ifast.flight_management.Service.Flight.FlightService;
import com.ifast.flight_management.Service.Flight.FlightServiceImpl;

@Configuration
public class AppConfig {

    @Bean
    public FlightService flightService() {
        return new FlightServiceImpl();
    }
}

