package com.example.demo.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import javax.annotation.processing.Generated;

@Entity
public class shortentable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String short_code;
    private String long_url;

    public shortentable()
    {}

    public shortentable(String short_code,String long_url)
    {
        this.short_code=short_code;
        this.long_url=long_url;
    }

    public String getLong_url() {
        return long_url;
    }

    public String getShort_code() {
        return short_code;
    }
}
