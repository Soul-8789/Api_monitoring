//package com.synthetic.monitoring.runner;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.http.client.reactive.ReactorClientHttpConnector;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientResponseException;
//import reactor.netty.http.client.HttpClient;
//import reactor.netty.resources.ConnectionProvider;
//
//import java.time.Duration;
//import java.util.Map;
//
//@Component
//public class HttpClientExecutor {
//
//    private final WebClient webClient;
//
//    public HttpClientExecutor(WebClient.Builder builder) {
//
//        // Configure a connection pool for production-grade parallel execution
//        ConnectionProvider provider = ConnectionProvider.builder("synthetic-pool")
//                .maxConnections(50)
//                .pendingAcquireMaxCount(100)
//                .build();
//
//        HttpClient httpClient = HttpClient.create(provider)
//                .responseTimeout(Duration.ofSeconds(30));
//
//
//        this.webClient = builder
//                .clientConnector(new ReactorClientHttpConnector(httpClient))
//                .build();
//
//    }
//
//    public HttpRunnerResponse execute(
//            String method,
//            String url,
//            Map<String, String> headers,
//            Map<String, String> queryParams,
//            String body,
//            AuthConfig authConfig) {
//
//        long startTime = System.currentTimeMillis();
//
//        try {
//
//            WebClient.RequestBodySpec spec = webClient
//                    .method(HttpMethod.valueOf(method))
//                    .uri(uriBuilder -> {
//                        uriBuilder.path(url);
//                        queryParams.forEach(uriBuilder::queryParam);
//                        return uriBuilder.build();
//                    })
//                    .headers(httpHeaders -> {
//                        headers.forEach(httpHeaders::add);
//                        authConfig.apply(httpHeaders);
//                    })
//                    .contentType(MediaType.APPLICATION_JSON);
//
//            String responseBody = body != null
//                    ? spec.bodyValue(body).retrieve().bodyToMono(String.class).block()
//                    : spec.retrieve().bodyToMono(String.class).block();
//
//            int statusCode = spec.retrieve()
//                    .toBodilessEntity()
//                    .map(response -> response.getStatusCode().value())
//                    .blockOptional()
//                    .orElse(200);
//
//            long latency = System.currentTimeMillis() - startTime;
//
//            return new HttpRunnerResponse(statusCode, responseBody, latency);
//
//        } catch (WebClientResponseException ex) {
//            long latency = System.currentTimeMillis() - startTime;
//            // Capture HTTP error status codes
//            return new HttpRunnerResponse(ex.getStatusCode().value(), ex.getResponseBodyAsString(), latency);
//
//        } catch (Exception ex) {
//            long latency = System.currentTimeMillis() - startTime;
//            // Treat network / unknown errors as 0 status
//            return new HttpRunnerResponse(0, ex.getMessage(), latency);
//        }
//    }
//
//}


//
//package com.synthetic.monitoring.runner;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.*;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.HttpStatusCodeException;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Map;
//
//@Component
//public class HttpClientExecutor {
//
//    private static final Logger log = LoggerFactory.getLogger(HttpClientExecutor.class);
//
//    private final RestTemplate restTemplate;
//
//    public HttpClientExecutor(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    public ResponseEntity<String> execute(
//            String url,
//            HttpMethod method,
//            Map<String, String> headers,
//            String body
//    ) {
//
//        HttpHeaders httpHeaders = new HttpHeaders();
//        if (headers != null) {
//            headers.forEach(httpHeaders::add);
//        }
//
//        HttpEntity<String> entity = new HttpEntity<>(body, httpHeaders);
//
//        try {
//            return restTemplate.exchange(url, method, entity, String.class);
//        } catch (HttpStatusCodeException ex) {
//            log.error("HTTP call failed url={} status={}", url, ex.getStatusCode());
//            return ResponseEntity
//                    .status(ex.getStatusCode())
//                    .body(ex.getResponseBodyAsString());
//        }
//    }
//}



package com.synthetic.monitoring.runner;


import com.synthetic.monitoring.runner.AuthConfig;
import com.synthetic.monitoring.runner.HttpRunnerResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class HttpClientExecutor {

    private final RestTemplate restTemplate;

    public HttpClientExecutor(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public HttpRunnerResponse execute(
            String method,
            String url,
            Map<String, String> headers,
            Map<String, String> queryParams,
            String body,
            AuthConfig authConfig
    ) {
        HttpMethod httpMethod = HttpMethod.valueOf(method.toUpperCase());

        HttpHeaders httpHeaders = new HttpHeaders();
        if (headers != null) {
            headers.forEach(httpHeaders::add);
        }
        if (authConfig != null) {
            authConfig.apply(httpHeaders);
        }

        HttpEntity<String> entity = new HttpEntity<>(body, httpHeaders);

        long start = System.currentTimeMillis();
        try {
            ResponseEntity<String> response =
                    restTemplate.exchange(url, httpMethod, entity, String.class);

            long latency = System.currentTimeMillis() - start;
            return new HttpRunnerResponse(
                    response.getStatusCode().value(),
                    response.getBody(),
                    latency
            );
        } catch (Exception ex) {
            long latency = System.currentTimeMillis() - start;
            return new HttpRunnerResponse(500, ex.getMessage(), latency);
        }
    }
}
