package com.pdv.api.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.Customizer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JWTAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JWTAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers("/api/payment-methods/**").hasRole("ADMIN")
                        .requestMatchers("/api/sales/**").hasAnyRole("MASTER", "ADMIN","USER")
                        .requestMatchers("/api/products/**").hasAnyRole("USER", "MASTER", "ADMIN")
                        .requestMatchers("/api/products/search/{id}").hasAnyRole("USER", "MASTER", "ADMIN")
                        .requestMatchers("/api/company/{id}").hasAnyRole("USER", "MASTER", "ADMIN")
                        .requestMatchers("/api/company/me").hasAnyRole("USER", "MASTER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/company/create").hasRole("MASTER")
                        // .requestMatchers(HttpMethod.POST, "/api/sales").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/vendas").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/pix/criar").permitAll()
                        .requestMatchers(HttpMethod.POST, "/webhook/pix").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vendas/finalizar/{pixId}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/informacoes-venda").permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
