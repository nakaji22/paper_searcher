package com.papersearcher.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient nlpWebClient(WebClient.Builder builder) {
        return builder
                .baseUrl("http://localhost:8000")
                .build();
    }
}
