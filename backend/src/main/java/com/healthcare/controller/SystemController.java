package com.healthcare.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/system")
public class SystemController {
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("db", "Connected");
        status.put("kafka", "Active");
        return status;
    }
}
