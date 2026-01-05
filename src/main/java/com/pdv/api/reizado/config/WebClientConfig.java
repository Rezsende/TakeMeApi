package com.pdv.api.reizado.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${abacatepay.token}")
    private String token;

    @Bean
    public WebClient abacatePayClient() {
        return WebClient.builder()
                .baseUrl("https://api.abacatepay.com/v1")
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .build();

    }
}
