package com.project.test.circuit.breaker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ExternalController {

    private final ExternalService externalService;

    public ExternalController(ExternalService externalService) {
        this.externalService = externalService;
    }

    @GetMapping("/test")
    public String exposeApi() throws Exception {
        if (true) {
            throw new Exception("Error");
        }
        return "hello not world";
    }

    @GetMapping("/call")
    public void callToExternalApi() {
        externalService.callToExternal();
    }
}
