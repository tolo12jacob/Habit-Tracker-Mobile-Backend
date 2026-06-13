package com.jacob.habittracker.dto;

public class LoginResponse {

    public String message;
    public String token;
    public String email;

    public LoginResponse(String message, String token, String email) {
        this.message = message;
        this.token = token;
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }

    public String getEmail() {
        return email;
    }
}
