package com.project.test.circuit.breaker;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ExternalRestClient {

    private final RestClient restClient;

    public ExternalRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String callSomething() {
        return restClient.get().uri("/test").retrieve().body(String.class);
    }

}
