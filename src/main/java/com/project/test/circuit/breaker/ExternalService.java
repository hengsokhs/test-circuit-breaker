package com.project.test.circuit.breaker;

import org.springframework.stereotype.Service;

@Service
public class ExternalService {

    private final ExternalRestClient client;

    public ExternalService(ExternalRestClient client) {
        this.client = client;
    }

    public void callToExternal() {
        String res = client.callSomething();
        System.out.println("External API Response: " + res);
    }

}
