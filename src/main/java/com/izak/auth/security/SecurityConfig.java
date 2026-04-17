package com.izak.auth.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;

import lombok.AllArgsConstructor;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {

    @Bean
    public DefaultSecurityFilterChain securityChainFilter(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .formLogin(formLogin -> formLogin
                        .loginPage("/login")
                        .loginProcessingUrl("/perform_login")
                        .permitAll()
                        
                    )
                .authorizeHttpRequests(requests -> {
                    requests.requestMatchers("/", "/login", "/register", "/logout", "/authenticate", "/css/**", "/js/**").permitAll();
                    requests.anyRequest().authenticated();
                })
                .build();

    }
}
