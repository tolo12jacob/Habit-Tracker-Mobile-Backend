package com.jacob.habittracker.config;

import com.jacob.habittracker.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;


@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;


    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getServletPath();

        if(path.startsWith("/api/auth")){
            filterChain.doFilter(request,response);
            return ;
        }

        String authHeader = request.getHeader("Authorization");

        if(authHeader == null || !authHeader.startsWith("Bearer")){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            response.getWriter().write("Missing Authorisation header");

            return;
        }

        String token = authHeader.substring(7);

        if(!jwtService.isTokenValid(token)){
            response.getWriter().write("Invalid token");

            return;
        }

        String email = jwtService.exctractEmail(token);

        UsernamePasswordAuthenticationToken authentication = new
                UsernamePasswordAuthenticationToken(email,null, List.of());

        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request,response);


    }
}
