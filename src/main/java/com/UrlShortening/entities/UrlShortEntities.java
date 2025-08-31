package com.UrlShortening.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class UrlShortEntities {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String longUrl;
    @Column(unique = true)
    private String charCode;

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public String getLongUrl() {
        return longUrl;
    }
    public void setLongUrl(String longUrl) {
        this.longUrl = longUrl;
    }

    public String getCharCode() {
        return charCode;
    }

    public void setCharCode(String charCode) {
        this.charCode = charCode;
    }


}
