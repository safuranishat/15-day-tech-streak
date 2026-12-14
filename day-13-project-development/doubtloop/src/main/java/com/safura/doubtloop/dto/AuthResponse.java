package com.safura.doubtloop.dto;

public class AuthResponse {

    private Long id;
    private String name;
    private String email;
    private String message;
    private String role;

    public AuthResponse() {
    }

    public AuthResponse(Long id, String name, String email, String message) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.message = message;
    }

    public AuthResponse(Long id, String name, String email, String message, String role) {
        this(id, name, email, message);
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() { return role; }

    public String getMessage() {
        return message;
    }
}
