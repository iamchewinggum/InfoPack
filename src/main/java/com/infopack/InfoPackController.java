package com.infopack;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
//API layer
@RestController
public class InfoPackController {

    @GetMapping("/api/health")
    public String health() {
        return "OK";
    }
}
