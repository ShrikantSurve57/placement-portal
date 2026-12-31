package com.app.dto.response;

//Never return the User entity: it contains the password hash
public record LoginResponse(String token, String role) {

}
