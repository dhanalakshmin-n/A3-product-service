package com.dhanu.product_service.security;

import com.dhanu.product_service.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(
            JwtService jwtService) {

        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException,
            IOException {

        String authHeader =
                request.getHeader(
                        "Authorization");

        if(authHeader == null
                || !authHeader.startsWith(
                "Bearer ")) {

            filterChain.doFilter(
                    request,
                    response);

            return;
        }

        String token =
                authHeader.substring(7);

        String username =
                jwtService.extractUsername(
                        token);

        String role =
                jwtService.extractUserRole(
                        token);

        String authority =
                role.startsWith("ROLE_")
                        ? role
                        : "ROLE_" + role;

        List<GrantedAuthority> authorities =
                List.of(
                        new SimpleGrantedAuthority(
                                authority));

        UsernamePasswordAuthenticationToken
                authentication =
                new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        authorities);

        SecurityContextHolder
                .getContext()
                .setAuthentication(
                        authentication);

        filterChain.doFilter(
                request,
                response);

    }
}