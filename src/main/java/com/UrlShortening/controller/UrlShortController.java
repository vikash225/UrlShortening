package com.UrlShortening.controller;

import com.UrlShortening.entities.UrlShortEntities;
import com.UrlShortening.services.UrlShortService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController()
@RequestMapping("/short")
public class UrlShortController {
    private UrlShortService urlShortService;

    public UrlShortController(UrlShortService urlShortService) {
        this.urlShortService = urlShortService;
    }

    @PostMapping
    public UrlShortEntities create(@RequestBody UrlShortEntities urlShortEntities) {
        UrlShortEntities res = this.urlShortService.Create(urlShortEntities);
        return this.urlShortService.Create(urlShortEntities);
    }

    @GetMapping("/{charCode}")
    public ResponseEntity<Void> getOriginalUrl(@PathVariable String charCode , HttpServletResponse response) {
        UrlShortEntities res = this.urlShortService.getUrlById(charCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(res.getLongUrl()))
                .build();
    }
}
//have to implement below feature
//(Optional) Expiry time or analytics for shortened URLs