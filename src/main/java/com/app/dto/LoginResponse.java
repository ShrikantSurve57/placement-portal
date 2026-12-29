package com.app.dto;

//Never return the User entity: it contains the password hash
public record LoginResponse(String token, String role) {

}
