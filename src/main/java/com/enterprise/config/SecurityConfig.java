package com.enterprise.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF for stateless API (consider enabling for web applications)
            .csrf(AbstractHttpConfigurer::disable)
            
            // Stateless session management
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Enhanced authorization rules
            .authorizeHttpRequests(authz -> authz
                // Permit access to public endpoints
                .requestMatchers(
                    AntPathRequestMatcher.antMatcher("/public/**"),
                    AntPathRequestMatcher.antMatcher("/actuator/**"),
                    AntPathRequestMatcher.antMatcher("/swagger-ui/**"),
                    AntPathRequestMatcher.antMatcher("/v3/api-docs/**")
                ).permitAll()
                
                // Require authentication for other endpoints
                .anyRequest().authenticated()
            )
            
            // Optional: Add custom filters if needed
            // .addFilterBefore(customAuthFilter, UsernamePasswordAuthenticationFilter.class)
        ;

        return http.build();
    }
}
