package com.tonnom.cinema.integration;




import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@Configuration
@ConditionalOnProperty(name = "tmdb.enabled", havingValue = "true")
@EnableConfigurationProperties(TmdbProperties.class)
public class TmdbConfig {
    

    @Bean
    RestClient tmdbRestClient(RestClient.Builder builder, TmdbProperties props){
        return builder
                    .baseUrl(props.baseUrl())
                    .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer "+ props.apiKey())
                    .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                    .build();
    }
}
