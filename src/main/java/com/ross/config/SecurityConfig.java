package com.ross.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final List<String> EXCLUDED_URLS = List.of(
        "/api-docs/**",
        "/swagger-ui/**", 
        "/swagger-ui.html", 
        "/swagger-resources/**", 
        "/webjars/**", 
        "/ping/**", 
        "/roles/RWMS"
    );

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF for stateless JWT-based authentication
            .csrf(AbstractHttpConfigurer::disable)
            
            // Configure session management to be stateless
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Configure authorization
            .authorizeHttpRequests(authz -> authz
                // Permit all excluded URLs
                .requestMatchers(EXCLUDED_URLS.toArray(new String[0])).permitAll()
                
                // Require authentication for all other requests
                .anyRequest().authenticated()
            )
            
            // Add JWT authentication filter if needed
            // .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            ;

        return http.build();
    }
}
