package com.login.gatologin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http
    ) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .logout(logout -> logout.disable())

            .authorizeHttpRequests(auth -> auth

                    .requestMatchers(
                            "/",
                            "/login",
                            "/img/**"
                    )

                    .permitAll()

                    .anyRequest()
                    .authenticated()
            )

            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(
                            (request, response, authException) -> {

                                response.sendRedirect("/");
                            }
                    )
            )

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}