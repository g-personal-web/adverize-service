package com.example.advertize.controller;

import com.example.advertize.service.AmazonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3002")
public class AmazonController {

    private final AmazonService amazonService;

    public AmazonController(AmazonService amazonService) {
        this.amazonService = amazonService;
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> search(@RequestParam(name = "q") String q) {
        Map<String,Object> resp = amazonService.searchItems(q);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/product/{asin}")
    public ResponseEntity<Map<String, Object>> product(@PathVariable String asin) {
        Map<String,Object> resp = amazonService.getItem(asin);
        return ResponseEntity.ok(resp);
    }
}
