package com.educonnect.api_gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Slf4j
@Configuration
public class RequestLoggingFilter {

    @Bean
    public GlobalFilter logFilter() {
        return (exchange, chain) -> {
            var req = exchange.getRequest();
            log.info("[GW] {} {}", req.getMethod(), req.getURI());
            return chain.filter(exchange)
                    .then(Mono.fromRunnable(() ->
                            log.info("[GW] Response status: {}", exchange.getResponse().getStatusCode())));
        };
    }
}
