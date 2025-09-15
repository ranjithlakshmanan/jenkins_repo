package com.google.raven.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/details")
public class DetailsController {

    @GetMapping("/getDetails")
    private ResponseEntity<String> getDetails() {

        return ResponseEntity.ok("Return Details");
    }
}
