package com.RESTAPI.restAPI;

import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

public class User {

    @Id
    private Long id;
    private String name;
    private LocalDate birthDate;

    public User(){}

    public User(Long id, String name, LocalDate birthDate){
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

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

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}
