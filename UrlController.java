package com.chandushree.distributed_url_shortener.controller;

import com.chandushree.distributed_url_shortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService service;

    @PostMapping("/shorten")
    public ResponseEntity<?> shorten(@RequestBody Map<String, String> request) {

        String longUrl = request.get("url");
        String shortCode = service.shortenUrl(longUrl);

        return ResponseEntity.ok(Map.of(
                "shortUrl", "http://localhost:8080/" + shortCode
        ));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode) {

        String longUrl = service.getLongUrl(shortCode);

        return ResponseEntity
                .status(302)
                .location(URI.create(longUrl))
                .build();
    }
}