package com.cinebook.common;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public String healthCheck(){
        return "Cinebook backend is running";
    }

}
