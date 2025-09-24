package com.zodiac.zodiac.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Zodiac {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String beritaBaik;
    private String beritaBuruk;

    // Getter & Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBeritaBaik() {
        return beritaBaik;
    }

    public void setBeritaBaik(String beritaBaik) {
        this.beritaBaik = beritaBaik;
    }

    public String getBeritaBuruk() {
        return beritaBuruk;
    }

    public void setBeritaBuruk(String beritaBuruk) {
        this.beritaBuruk = beritaBuruk;
    }
}