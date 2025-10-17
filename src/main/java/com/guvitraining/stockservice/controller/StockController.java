package com.guvitraining.stockservice.controller;

import java.util.Random;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @GetMapping("/generate")
    public ResponseEntity<Integer> generateStock() {
    	
        int generatedQty = new Random().nextInt(10) + 1; // Generates 1 to 10
        System.out.println(" Generated Number form feignclient: "+generatedQty);
        return ResponseEntity.ok(generatedQty);
    }


}
