package com.aasil.springssecurity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class securityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
        throws Exception{

        http.authorizeHttpRequests(auth -> auth

                .requestMatchers("/health").permitAll()

                .requestMatchers("/status").permitAll()

                .requestMatchers("/user/product").permitAll()

                .anyRequest().authenticated()
        );
        return http.build();
    }

}
