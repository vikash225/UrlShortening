package com.UrlShortening.services;

import com.UrlShortening.entities.UrlShortEntities;

public interface UrlShortService {
    UrlShortEntities Create(UrlShortEntities url);
    UrlShortEntities getUrlById(String charCode);
}
