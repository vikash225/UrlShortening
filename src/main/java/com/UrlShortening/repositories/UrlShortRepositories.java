package com.UrlShortening.repositories;

import com.UrlShortening.entities.UrlShortEntities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface UrlShortRepositories extends JpaRepository<UrlShortEntities, UUID> , JpaSpecificationExecutor<UrlShortEntities> {
}
