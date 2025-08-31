package com.UrlShortening.services.imp;

import com.UrlShortening.entities.UrlShortEntities;
import com.UrlShortening.repositories.UrlShortRepositories;
import com.UrlShortening.services.UrlShortService;
import com.UrlShortening.specifications.UrlShortSpecifications;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class UrlShortServiceImp implements UrlShortService {
    private UrlShortRepositories urlShortRepositories;
    private final RedisTemplate<String, Object> redisTemplate;
    private final String CACHE_PREFIX = "shortUrl:";

    public UrlShortServiceImp(UrlShortRepositories urlShortRepositories, RedisTemplate<String, Object> redisTemplate) {
        this.urlShortRepositories = urlShortRepositories;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public UrlShortEntities Create(UrlShortEntities url) {
        UrlShortEntities saved = this.urlShortRepositories.save(url);
//        String cacheKey = CACHE_PREFIX + saved.getId();
//        redisTemplate.opsForValue().set(cacheKey, saved, 1, TimeUnit.HOURS);
        return saved;
    }

    @Override
    public UrlShortEntities getUrlById(String charCode) {
//        String cachKey = CACHE_PREFIX + id;
//        UrlShortEntities cached = (UrlShortEntities) redisTemplate.opsForValue().get(cachKey);
//        if (cached != null) {
//            System.out.println("i am runing this");
//            return cached;
//        }

        UrlShortEntities fromDb = this.urlShortRepositories
                .findOne(UrlShortSpecifications.hashCharCode(charCode))
                .orElse(null);
//        if (fromDb != null) {
//            redisTemplate.opsForValue().set(cachKey, fromDb, 1, TimeUnit.HOURS);  // optional TTL
//        }
        return fromDb;
    }
}
