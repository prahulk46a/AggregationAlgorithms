package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.serviceImpl.ChartService;

@RestController
@RequestMapping("/api")
public class ChartController {

    private final ChartService service;

    public ChartController(ChartService service) {
        this.service = service;
    }


    @GetMapping("/chart")
    public ResponseEntity<?> chart(@RequestParam String range) {
        return ResponseEntity.ok(service.getChartData(range));
    }

    
    @GetMapping("/chart/raw")
    public ResponseEntity<?> raw(@RequestParam String range) {
        return ResponseEntity.ok(service.getRawData(range));
    }
}
