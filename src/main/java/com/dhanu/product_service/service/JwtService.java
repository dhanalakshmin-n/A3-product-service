package com.dhanu.product_service.service;

public interface JwtService {

    String extractUsername(String token);

    String extractUserRole(String token);

    boolean isTokenValid(
            String token,
            String username);
}