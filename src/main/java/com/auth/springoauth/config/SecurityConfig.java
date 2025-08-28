package com.auth.springoauth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity https) throws Exception {
            https.csrf(csrf->csrf.ignoringRequestMatchers("/api/**"))
                    .headers(
                            headers->headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                    )
                    .authorizeHttpRequests(auth -> auth.requestMatchers("/api/public").permitAll()
                            .anyRequest().authenticated()
                    )
                    .oauth2Login(Customizer.withDefaults()); // it means we are telling spring to authenticate the those urls using the oauth2 authentication

            return https.build();
    }
}
