package com.example.demo.model;

public class User {
    private Long id;
    private String name;

    // Constructor mặc định
    public User() {}

    // Constructor đầy đủ tham số
    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter
    public Long getId() {
        return id;
    }

    // Setter
    public void setId(Long id) {
        this.id = id;
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }
}