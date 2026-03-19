package com.chandushree.distributed_url_shortener.service;

import com.chandushree.distributed_url_shortener.model.Url;
import com.chandushree.distributed_url_shortener.repository.UrlRepository;
import com.chandushree.distributed_url_shortener.util.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository repository;

    public String shortenUrl(String longUrl) {

        Url url = Url.builder()
                .longUrl(longUrl)
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(url);

        String shortCode = Base62Encoder.encode(url.getId());

        url.setShortCode(shortCode);
        repository.save(url);

        return shortCode;
    }

    public String getLongUrl(String shortCode) {
        return repository.findByShortCode(shortCode)
                .map(Url::getLongUrl)
                .orElseThrow(() -> new RuntimeException("URL not found"));
    }
}